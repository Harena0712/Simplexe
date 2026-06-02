package service;

import java.util.*;

import model.*;

public class Simplexe2emePhaseService {

    private ProblemeService problemeService = new ProblemeService();
    private PhaseService phaseService = new PhaseService();
    private TableauSimplexeService tableauSimplexeService = new TableauSimplexeService();
    private CelluleTableauService celluleTableauService = new CelluleTableauService();
    private FonctionObjectifService fonctionObjectifService = new FonctionObjectifService();
    private FonctionService fonctionService = new FonctionService();
    private SimplexeSimpleService simplexeSimpleService = new SimplexeSimpleService();
    private SolutionVariableService solutionVariableService = new SolutionVariableService();
    private SolutionOptimaleService solutionOptimaleService = new SolutionOptimaleService();

    public void simplexe2Phase2eme(int idProbleme, int idTableauSaved, List<String> colonnesPhase2) throws Exception {

        List<FonctionObjectif> fonctions = fonctionObjectifService.findByIdProbleme(idProbleme);

        Probleme probleme = problemeService.findById(idProbleme);
        if (probleme.getTypeOptimisation().equals("Min")) {
            for (FonctionObjectif f : fonctions) {
                f.setCoefficient(-f.getCoefficient());
            }
        }

        int nbVariables = probleme.getNbVariables();
        int nbContraintes = probleme.getNbContraintes();

        // =========================
        // PHASE
        // =========================
        Phase phase = new Phase(idProbleme, 2);
        phaseService.save(phase);

        int idPhase = phaseService.findAll().get(phaseService.findAll().size() - 1).getId();

        // =========================
        // TABLEAU SIMPLEXE
        // =========================
        TableauSimplexe tableau = new TableauSimplexe(idPhase, 0, null, null, null, 0.0);
        tableauSimplexeService.save(tableau);

        int idTableauLastSaved = tableauSimplexeService.findAll().get(tableauSimplexeService.findAll().size() - 1)
                .getId();

        List<CelluleTableau> cellulesPhase2 = celluleTableauService.findByIdTableauSimplexeWithoutA(idTableauSaved);

        List<String> variableBase = celluleTableauService.findVariableBaseByIdTableau(idTableauSaved);
        int nbLignes = variableBase.size();
        int nbColonnes = colonnesPhase2.size();

        // =======================
        // CELLULES DE LA LIGNE Z
        // =======================

        List<Double> newLigneZ = new ArrayList<>();

        for (int colonne = 0; colonne < nbColonnes; colonne++) {

            if (colonne == nbColonnes - 1) {

                double valeurZ = 0;
                for (int ligne = 0; ligne < nbLignes; ligne++) {

                    String variableDeBase = variableBase.get(ligne);
                    double coefficientDeBase = 0;

                    if (variableDeBase.startsWith("x")) {
                        int indiceVariableBase = Integer.parseInt(variableDeBase.substring(1));
                        for (FonctionObjectif fonction : fonctions) {
                            if (fonction.getIndiceVariable() == indiceVariableBase) {
                                coefficientDeBase = fonction.getCoefficient();
                                break;
                            }
                        }
                    }

                    int indexB = ligne * nbColonnes + (nbColonnes - 1);
                    if (indexB < cellulesPhase2.size()) {
                        valeurZ += coefficientDeBase * cellulesPhase2.get(indexB).getValeur();
                    }
                }

                newLigneZ.add(valeurZ);

            } else {

                // cj
                double coefficientColonne = 0;
                for (FonctionObjectif fonction : fonctions) {
                    if (fonction.getIndiceVariable() == colonne + 1) {
                        coefficientColonne = fonction.getCoefficient();
                        break;
                    }
                }

                // zj = somme(cb x valeur colonne)
                double sommeValeurs = 0;
                for (int ligne = 0; ligne < nbLignes; ligne++) {

                    int indexCellule = ligne * nbColonnes + colonne;
                    if (indexCellule >= cellulesPhase2.size()) {
                        continue;
                    }

                    String variableDeBase = variableBase.get(ligne);
                    double coefficientDeBase = 0;

                    if (variableDeBase.startsWith("x")) {
                        int indiceVariableBase = Integer.parseInt(variableDeBase.substring(1));
                        for (FonctionObjectif fonction : fonctions) {
                            if (fonction.getIndiceVariable() == indiceVariableBase) {
                                coefficientDeBase = fonction.getCoefficient();
                                break;
                            }
                        }
                    }

                    sommeValeurs += coefficientDeBase * cellulesPhase2.get(indexCellule).getValeur();
                }

                // cj - zj
                newLigneZ.add(coefficientColonne - sommeValeurs);
            }
        }

        // Mise a jour de cellulesPhase2 de la ligne Z
        int indexLigneZ = 0;

        for(CelluleTableau cellule : cellulesPhase2) {
            if (cellule.getVariableBase().equals("Z")) {
                cellule.setValeur(newLigneZ.get(indexLigneZ));
                indexLigneZ++;
            }
        }
    

        // ==========================
        // INSERTION DES CELLULES
        // ==========================

        for (CelluleTableau cellule : cellulesPhase2) {
            CelluleTableau nouvelleCellule = new CelluleTableau(idTableauLastSaved,
                    cellule.getLigne(),
                    cellule.getColonne(),
                    cellule.getVariableBase(),
                    cellule.getNomVariable(),
                    cellule.getValeur());
            celluleTableauService.save(nouvelleCellule);
        }


        double maxLigneZ = 0;
        int maxColonneZ = 0;
        List<CelluleTableau> cellules = celluleTableauService.findByLigneZ(idTableauLastSaved);

        for (CelluleTableau c : cellules) {
            if (c.getValeur() > maxLigneZ) {
                maxLigneZ = c.getValeur();
                maxColonneZ = c.getColonne();
            }
        }

        // ====================
        // RECHERCHE DU PIVOT
        // ====================
        List<CelluleTableau> pseudoPivot = celluleTableauService.findByLigneNonZ(idTableauLastSaved, maxColonneZ);
        List<Double> secondMembres = celluleTableauService.findSecondMembre(idTableauLastSaved);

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
            fonctionService.nonBorne(idProbleme, colonnesPhase2.toArray(new String[0]), fonctions, nbVariables, nbContraintes);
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

            TableauSimplexe tableauUpdate = tableauSimplexeService.findById(idTableauLastSaved);
            tableauUpdate.setVariableEntrante(pivot.getNomVariable());
            tableauUpdate.setVariableSortante(pivot.getVariableBase());
            tableauUpdate.setPivot(pivot.getValeur());
            tableauUpdate.setValeurZ(cellules.getLast().getValeur());

            tableauSimplexeService.update(tableauUpdate);

        }

        List<String> ligneDesBase = celluleTableauService.findVariableBaseByIdTableau(idTableauLastSaved);

        newLigneZ = newLigneZ.subList(0, newLigneZ.size() - 1);
        if (newLigneZ.stream().anyMatch(val -> val > 0)) {
            simplexeSimpleService.suiteTableauSimplexe(idProbleme, idTableauLastSaved, nbContraintes, pivot, nbLignes, nbColonnes, idPhase,
                    colonnesPhase2.toArray(new String[0]), nbVariables, fonctions, newLigneZ, ligneDesBase.toArray(new String[0]), true);
        }

        int idTableau = tableauSimplexeService.findAll().get(tableauSimplexeService.findAll().size() - 1).getId();

        Map<String, Double> solution = celluleTableauService.findNomVariableValeurByIdTableau(idTableau);

        String Etat = "OPTIMAL";

        String[] colonnes = colonnesPhase2.toArray(new String[0]);
        for (int i = 0; i < colonnes.length - 1; i++) {
            String variable = colonnes[i];
            double valeurZ = solution.get(variable);
            boolean isNonBase = !ligneDesBase.contains(variable);
            boolean isZero = Math.abs(valeurZ) < 1e-9;

            if (isNonBase && isZero) {
                Etat = "MULTIPLE";
                break;
            }
        }


        Map<String, Double> solutionVariableBase = celluleTableauService.findValeurbByVariableBase(idTableau);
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
}
