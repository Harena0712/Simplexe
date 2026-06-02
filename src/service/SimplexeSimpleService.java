package service;

import java.util.*;

import model.*;
import DTO.*;

public class SimplexeSimpleService {

    private ProblemeService problemeService = new ProblemeService();
    private TableauSimplexeService tableauSimplexeService = new TableauSimplexeService();
    private PhaseService phaseService = new PhaseService();
    private CelluleTableauService celluleTableauService = new CelluleTableauService();
    private ContrainteService contrainteService = new ContrainteService();
    private CoefficientContrainteService coefficientService = new CoefficientContrainteService();
    private FonctionObjectifService fonctionObjectifService = new FonctionObjectifService();
    private FonctionService fonctionService = new FonctionService();
    private SolutionVariableService solutionVariableService = new SolutionVariableService();
    private SolutionOptimaleService solutionOptimaleService = new SolutionOptimaleService();

    private String[] lignesBase;

    public void tableauSimplexe1er(int idProbleme) throws Exception {

        // =========================
        // PROBLEME + DONNEES
        // =========================
        Probleme probleme = problemeService.findById(idProbleme);

        List<Contrainte> contraintes = contrainteService.findByidProbleme(idProbleme);
        contrainteService.changeSigneContrainte(contraintes);

        List<FonctionObjectif> fonctions = fonctionObjectifService.findByIdProbleme(idProbleme);
        if (probleme.getTypeOptimisation().equals("Min")) {
            for (FonctionObjectif f : fonctions) {
                f.setCoefficient(-f.getCoefficient());
            }
        }

        int nbVariables = probleme.getNbVariables();
        int nbContraintes = probleme.getNbContraintes();

        // =========================
        // COLONNES : x + s + b
        // =========================
        String[] colonnes = new String[nbVariables + nbContraintes + 1];

        for (int i = 0; i < nbVariables; i++) {
            colonnes[i] = "x" + (i + 1);
        }

        for (int i = 0; i < nbContraintes; i++) {
            colonnes[nbVariables + i] = "s" + (i + 1);
        }

        colonnes[colonnes.length - 1] = "b";

        // =========================
        // LIGNES : contraintes + Z
        // =========================
        lignesBase = new String[nbContraintes + 1];

        for (int i = 0; i < nbContraintes; i++) {
            lignesBase[i] = "S" + (i + 1);
        }

        lignesBase[nbContraintes] = "Z";

        // =========================
        // PHASE
        // =========================
        Phase phase = new Phase(idProbleme, 1);
        phaseService.save(phase);

        int idPhase = phaseService.findAll().get(phaseService.findAll().size() - 1).getId();

        // =========================
        // TABLEAU SIMPLEXE
        // =========================
        TableauSimplexe tableau = new TableauSimplexe(idPhase, 0, null, null, null, 0.0);
        tableauSimplexeService.save(tableau);

        int idTableau = tableauSimplexeService.findAll().get(tableauSimplexeService.findAll().size() - 1).getId();

        // =========================
        // TABLEAU CELLULES
        // =========================
        int nbLignes = nbContraintes + 1; // +1 pour la ligne Z
        int nbColonnes = nbVariables + nbContraintes + 1; // + 1 pour le second membre

        for (int ligne = 0; ligne < nbLignes; ligne++) {
            for (int colonne = 0; colonne < nbColonnes; colonne++) {
                double valeur = 0;

                // =========================
                // CONTRAINTES
                // =========================
                if (ligne < nbContraintes) {
                    Contrainte c = contraintes.get(ligne);

                    // variables x
                    if (colonne < nbVariables) {
                        List<CoefficientContrainte> coeffs = coefficientService.findByIdContrainte(c.getId());
                        valeur = coeffs.get(colonne).getCoefficient();
                    }

                    // variables s
                    else if (colonne < nbVariables + nbContraintes) {
                        if (colonne - nbVariables == ligne) {
                            valeur = 1;
                        } else {
                            valeur = 0;
                        }
                    }

                    // b
                    else {
                        valeur = c.getSecondMembre();
                    }
                }

                // =========================
                // LIGNE Z
                // =========================
                else {

                    // x variables (objectif)
                    if (colonne < nbVariables) {
                        valeur = fonctions.get(colonne).getCoefficient();
                    }

                    // s variables
                    else if (colonne < nbVariables + nbContraintes) {
                        valeur = 0;
                    }

                    // b
                    else {
                        valeur = 0;
                    }
                }

                // =========================
                // INSERT CELLULE
                // =========================
                CelluleTableau cellule = new CelluleTableau(idTableau, ligne, colonne, lignesBase[ligne],
                        colonnes[colonne], valeur);
                celluleTableauService.save(cellule);
            }
        }

        // =========================
        // RECHERCHE PIVOT
        // =========================

        double maxLigneZ = 0;
        int maxColonneZ = 0;
        List<CelluleTableau> cellules = celluleTableauService.findByLigneZ(idTableau);

        for (CelluleTableau c : cellules) {
            if (c.getValeur() > maxLigneZ) {
                maxLigneZ = c.getValeur();
                maxColonneZ = c.getColonne();
            }
        }

        List<CelluleTableau> pseudoPivot = celluleTableauService.findByLigneNonZ(idTableau, maxColonneZ);
        List<Double> secondMembres = celluleTableauService.findSecondMembre(idTableau);

        CelluleTableau pivot = null;
        double minRatio = Double.MAX_VALUE;

        // Verification si non borné
        boolean nonBorne = true;
        for (CelluleTableau c : pseudoPivot) {
            if (c.getValeur() > 0) {
                nonBorne = false;
                break;
            }
        }

        if (nonBorne) {
            fonctionService.nonBorne(idProbleme, colonnes, fonctions, nbVariables, nbContraintes);
        } else {

            for (int i = 0; i < pseudoPivot.size(); i++) {
                CelluleTableau c = pseudoPivot.get(i);

                if (c.getValeur() > 0) {
                    double ratio = secondMembres.get(i) / c.getValeur();

                    if (ratio < minRatio) {
                        minRatio = ratio;
                        pivot = c;
                    }
                }
            }

            // Mise à jour du tableau avec les infos du pivot trouvé

            TableauSimplexe tableauUpdate = tableauSimplexeService.findById(idTableau);
            tableauUpdate.setVariableEntrante(pivot.getNomVariable());
            tableauUpdate.setVariableSortante(pivot.getVariableBase());
            tableauUpdate.setPivot(pivot.getValeur());
            tableauUpdate.setValeurZ(cellules.getLast().getValeur());

            tableauSimplexeService.update(tableauUpdate);

        }

        List<CelluleTableau> celluleLigneZ = celluleTableauService.findByLigneZ(idTableau);
        List<Double> ligneZ = new ArrayList<>();

        for (CelluleTableau c : celluleLigneZ) {

            // on ignore le second membre (b)
            if (!c.getNomVariable().equals("b")) {
                ligneZ.add(c.getValeur());
            }
        }

        String[] ligneDesBase = lignesBase;

        suiteTableauSimplexe(idProbleme, idTableau, nbContraintes, pivot, nbLignes, nbColonnes, idPhase, colonnes, nbVariables, fonctions, ligneZ, ligneDesBase, true);

        int idTableauSaved = tableauSimplexeService.findAll().get(tableauSimplexeService.findAll().size() - 1).getId();

        Map<String, Double> solution = celluleTableauService.findNomVariableValeurByIdTableau(idTableauSaved);

        String Etat = "OPTIMAL";
        List<String> variablesBaseList = Arrays.asList(lignesBase);

        for (int i = 0; i < colonnes.length - 1; i++) {
            String variable = colonnes[i];
            double valeurZ = solution.get(variable);
            boolean isNonBase = !variablesBaseList.contains(variable);
            boolean isZero = Math.abs(valeurZ) < 1e-9;

            if (isNonBase && isZero) {
                Etat = "MULTIPLE";
                break;
            }
        }


        Map<String, Double> solutionVariableBase = celluleTableauService.findValeurbByVariableBase(idTableauSaved);
        for (int i = 0; i < colonnes.length - 1; i++) {
            String variable = colonnes[i];
            double valeur = 0.0;
            if (solutionVariableBase.containsKey(variable)) {
                valeur = solutionVariableBase.get(variable);
                solutionVariableService.save(new SolutionVariable(idProbleme, variable, valeur));
            } else {
                solutionVariableService.save(new SolutionVariable(idProbleme, variable, 0.0));
            }
        }

        // Probleme probleme = problemeService.findById(idProbleme);
        if (probleme.getTypeOptimisation().equals("Min")) {
            for (FonctionObjectif f : fonctions) {
                f.setCoefficient(-f.getCoefficient());
            }
        }

        double valeurObjectif = 0.0;
        for (int i = 0; i < nbVariables; i++) {
            String variable = "x" + (i + 1);
            double valeurVariable = 0.0;

            if (solutionVariableBase.containsKey(variable)) {
                valeurVariable = solutionVariableBase.get(variable);
            }

            valeurObjectif += valeurVariable * fonctions.get(i).getCoefficient();
        }

        solutionOptimaleService.save(new SolutionOptimale(idProbleme, valeurObjectif, Etat));

    }

    public void suiteTableauSimplexe(int idProbleme, int idTableau, int nbContraintes, CelluleTableau pivot,
            int nbLignes, int nbColonnes, int idPhase, String[] colonnes, int nbVariables,
            List<FonctionObjectif> fonctions,
            List<Double> ligneZ, String[] lignesDesBase, boolean isSimple) throws Exception {

        int idTableauSaved = idTableau;

        int numIteration = 1;

        while (ligneZ.stream().anyMatch(val -> val > 0)) {

            idTableau = idTableauSaved;

            // Recuperation de teoutes les lignes du tableau simplexe
            List<CelluleTableau> cellules = celluleTableauService.findByIdTableauSimplexe(idTableauSaved);

            // Calcul de la ligne pivot

            int lignePivot = pivot.getLigne();
            List<Double> ligneAncienPivot = new ArrayList<>();
            for (CelluleTableau c : cellules) {
                if (c.getLigne() == pivot.getLigne() && c.getIdTableauSimplexe() == idTableauSaved) {
                    ligneAncienPivot.add(c.getValeur());
                }
            }

            List<Double> nouvelleLignePivot = fonctionService.calculLignePivot(ligneAncienPivot, pivot.getValeur());

            // Calcul des autres lignes

            List<Autreligne> autresLignes = new ArrayList<>();

            for (int ligne = 0; ligne < nbLignes; ligne++) {
                if (ligne != lignePivot) {
                    List<Double> valeurs = new ArrayList<>();
                    double pseudoPivot = 0.0;

                    for (CelluleTableau c : cellules) {
                        if (c.getLigne() == ligne) {
                            valeurs.add(c.getValeur());

                            if (c.getColonne() == pivot.getColonne()) {
                                pseudoPivot = c.getValeur();
                            }
                        }
                    }

                    autresLignes.add(new Autreligne(ligne, valeurs, pseudoPivot));
                }
            }

            for (Autreligne al : autresLignes) {
                List<Double> nouvelleAutreLigne = fonctionService.calculAutreLigne(nouvelleLignePivot, al.getValeurs(),
                        al.getPseudoPivot());
                al.setValeurs(nouvelleAutreLigne);
            }

            List<Autreligne> nouvellesLignes = new ArrayList<>();
            // ligne pivot
            nouvellesLignes.add(new Autreligne(lignePivot, nouvelleLignePivot, 0.0));

            // autres lignes
            for (Autreligne al : autresLignes) {
                nouvellesLignes.add(new Autreligne(al.getLigne(), al.getValeurs(), al.getPseudoPivot()));
            }

            // tri ascendant des lignes
            nouvellesLignes.sort(Comparator.comparingInt(Autreligne::getLigne));
            ligneZ = new ArrayList<>(nouvellesLignes.get(nouvellesLignes.size() - 1).getValeurs());

            if (!ligneZ.isEmpty()) {
                ligneZ.remove(ligneZ.size() - 1);
            }
            // =================================
            // Mise a jour des variables de base
            // =================================

            String variableEntrante = pivot.getNomVariable();
            String variableSortante = pivot.getVariableBase();
            for (int i = 0; i < lignesDesBase.length; i++) {
                if (lignesDesBase[i].equals(variableSortante)) {
                    lignesDesBase[i] = variableEntrante;
                    break;
                }
            }

            // =========================
            // TABLEAU SIMPLEXE
            // =========================
            TableauSimplexe tableau = new TableauSimplexe(idPhase, numIteration, null, null, null, 0.0);
            tableauSimplexeService.save(tableau);
            numIteration++;

            idTableauSaved = tableauSimplexeService.findAll().get(tableauSimplexeService.findAll().size() - 1).getId();

            // =========================
            // TABLEAU CELLULES
            // =========================

            for (Autreligne al : nouvellesLignes) {
                int ligne = al.getLigne();
                List<Double> valeurs = al.getValeurs();

                for (int colonne = 0; colonne < valeurs.size(); colonne++) {
                    double valeur = valeurs.get(colonne);
                    CelluleTableau cellule = new CelluleTableau(idTableauSaved, ligne, colonne, lignesDesBase[ligne],
                            colonnes[colonne], valeur);
                    celluleTableauService.save(cellule);
                }
            }

            // =========================
            // RECHERCHE PIVOT
            // =========================

            double maxLigneZ = 0;
            int maxColonneZ = 0;
            List<CelluleTableau> cellulesSaved = celluleTableauService.findByLigneZ(idTableauSaved);

            for (CelluleTableau c : cellulesSaved) {
                if (c.getValeur() > maxLigneZ) {
                    maxLigneZ = c.getValeur();
                    maxColonneZ = c.getColonne();
                }
            }

            List<CelluleTableau> pseudoPivot = celluleTableauService.findByLigneNonZ(idTableauSaved, maxColonneZ);
            List<Double> secondMembres = celluleTableauService.findSecondMembre(idTableauSaved);

            double minRatio = Double.MAX_VALUE;

            // Verification si non borné
            boolean nonBorne = true;
            for (CelluleTableau c : pseudoPivot) {
                if (c.getValeur() > 0) {
                    nonBorne = false;
                    break;
                }
            }

            if (nonBorne) {
                if (isSimple) {
                    fonctionService.nonBorne(idProbleme, colonnes, fonctions, nbVariables, nbContraintes);
                }
                else{
                    fonctionService.irrealisable(idProbleme, idTableauSaved, colonnes, fonctions, nbVariables, nbContraintes);
                }
            } else {

                for (int i = 0; i < pseudoPivot.size(); i++) {
                    CelluleTableau c = pseudoPivot.get(i);

                    if (c.getValeur() > 0) {
                        double ratio = secondMembres.get(i) / c.getValeur();

                        if (ratio < minRatio) {
                            minRatio = ratio;
                            pivot = c;
                        }
                    }
                }

                // Mise à jour du tableau avec les infos du pivot trouvé

                TableauSimplexe tableauUpdate = tableauSimplexeService.findById(idTableauSaved);
                tableauUpdate.setVariableEntrante(pivot.getNomVariable());
                tableauUpdate.setVariableSortante(pivot.getVariableBase());
                tableauUpdate.setPivot(pivot.getValeur());
                tableauUpdate.setValeurZ(cellules.getLast().getValeur());

                tableauSimplexeService.update(tableauUpdate);

                // Affichage debug : tableau réellement inséré en base + pivot sélectionné
                List<CelluleTableau> cellulesPersistes = new ArrayList<>();
                for (CelluleTableau cellule : celluleTableauService.findAll()) {
                    if (cellule.getIdTableauSimplexe() == idTableauSaved) {
                        cellulesPersistes.add(cellule);
                    }
                }

            }
        }

        // Map<String, Double> solution = celluleTableauService.findNomVariableValeurByIdTableau(idTableauSaved);

        // String Etat = "OPTIMAL";
        // List<String> variablesBaseList = Arrays.asList(lignesBase);

        // for (int i = 0; i < colonnes.length - 1; i++) {
        //     String variable = colonnes[i];
        //     double valeurZ = solution.get(variable);
        //     boolean isNonBase = !variablesBaseList.contains(variable);
        //     boolean isZero = Math.abs(valeurZ) < 1e-9;

        //     if (isNonBase && isZero) {
        //         Etat = "MULTIPLE";
        //         break;
        //     }
        // }

        // Map<String, Double> solutionVariableBase = celluleTableauService.findValeurbByVariableBase(idTableauSaved);

        // for (int i = 0; i < colonnes.length - 1; i++) {
        //     String variable = colonnes[i];
        //     double valeur = 0.0;
        //     if (solutionVariableBase.containsKey(variable)) {
        //         valeur = solutionVariableBase.get(variable);
        //         solutionVariableService.save(new SolutionVariable(idProbleme, variable, valeur));
        //     } else {
        //         solutionVariableService.save(new SolutionVariable(idProbleme, variable, 0.0));
        //     }
        // }

        // Probleme probleme = problemeService.findById(idProbleme);
        // if (probleme.getTypeOptimisation().equals("Min")) {
        //     for (FonctionObjectif f : fonctions) {
        //         f.setCoefficient(-f.getCoefficient());
        //     }
        // }

        // double valeurObjectif = 0.0;
        // for (int i = 0; i < nbVariables; i++) {
        //     String variable = "x" + (i + 1);
        //     double valeurVariable = 0.0;

        //     if (solutionVariableBase.containsKey(variable)) {
        //         valeurVariable = solutionVariableBase.get(variable);
        //     }

        //     valeurObjectif += valeurVariable * fonctions.get(i).getCoefficient();
        // }


        // solutionOptimaleService.save(new SolutionOptimale(idProbleme, valeurObjectif, Etat));
    }
} 