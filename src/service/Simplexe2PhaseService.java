package service;

import java.util.*;

import model.*;

public class Simplexe2PhaseService {

    private ProblemeService problemeService = new ProblemeService();
    private ContrainteService contrainteService = new ContrainteService();
    private PhaseService phaseService = new PhaseService();
    private TableauSimplexeService tableauSimplexeService = new TableauSimplexeService();
    private CoefficientContrainteService coefficientContrainteService = new CoefficientContrainteService();
    private CelluleTableauService celluleTableauService = new CelluleTableauService();
    private FonctionService fonctionService = new FonctionService();
    private FonctionObjectifService fonctionObjectifService = new FonctionObjectifService();
    private SimplexeSimpleService simplexeSimpleService = new SimplexeSimpleService();
    private Simplexe2emePhaseService simplexe2emePhaseService = new Simplexe2emePhaseService();

    public void simplexe2Phase1er(int idProbleme) throws Exception {
        Probleme probleme = problemeService.findById(idProbleme);
        List<Contrainte> contraintes = contrainteService.findByidProbleme(idProbleme);
        contrainteService.changeSigneContrainte(contraintes);

        List<FonctionObjectif> fonctions = fonctionObjectifService.findByIdProbleme(idProbleme);

        List<String> ligneBase = new ArrayList<>();

        int nbVariables = probleme.getNbVariables();
        int nbContraintes = probleme.getNbContraintes();

        // =====================
        // Ligne de base a et Z
        // =====================
        for (int i = 0; i < nbContraintes; i++) {
            ligneBase.add("a" + (i + 1));
        }
        ligneBase.add("Z");

        // =====================
        // Colonne x, S, a et b
        // =====================
        List<String> colonnes = new ArrayList<>();
        Map<Integer, Integer> indexVariableEcartParContrainte = new HashMap<>();
        Map<Integer, Integer> indexVariableArtificielleParContrainte = new HashMap<>();
        int nbVariablesEcart = 0;

        for (int i = 0; i < nbVariables; i++) {
            colonnes.add("x" + (i + 1));
        }

        for (int i = 0; i < nbContraintes; i++) {
            Contrainte c = contraintes.get(i);
            if (c.getTypeContrainte().equals(">=") || c.getTypeContrainte().equals("<=")) {
                indexVariableEcartParContrainte.put(i, nbVariables + nbVariablesEcart);
                nbVariablesEcart++;
                colonnes.add("S" + nbVariablesEcart);
            }
        }

        int nbArtificielles = 0;

        for (int i = 0; i < nbContraintes; i++) {
            Contrainte c = contraintes.get(i);
            if (c.getTypeContrainte().equals(">=") || c.getTypeContrainte().equals("=")) {
                indexVariableArtificielleParContrainte.put(i, nbVariables + nbVariablesEcart);
                colonnes.add("a" + (i + 1));
                nbArtificielles++;
            }
        }

        colonnes.add("b");

        // =========
        // PHASE
        // =========
        Phase phase = new Phase(idProbleme, 1);
        phaseService.save(phase);

        int idPhase = phaseService.findAll().get(phaseService.findAll().size() - 1).getId();

        // =================
        // TABLEAU SIMPLEXE
        // =================
        TableauSimplexe tableau = new TableauSimplexe(idPhase, 0, null, null, null, 0.0);
        tableauSimplexeService.save(tableau);

        int idTableau = tableauSimplexeService.findAll().get(tableauSimplexeService.findAll().size() - 1).getId();

        // =================
        // TABLEAU CELLULES
        // =================

        int nbLignes = ligneBase.size();
        int nbColonnes = colonnes.size();

        for (int ligne = 0; ligne < nbLignes; ligne++) {
            for (int colonne = 0; colonne < nbColonnes; colonne++) {
                double valeur = 0.0;

                // =============================
                // Ligne auxiliairee
                // =============================

                if (ligne < nbContraintes) {
                    Contrainte c = contraintes.get(ligne);

                    // variables x
                    if (colonne < nbVariables) {
                        List<CoefficientContrainte> coeffs = coefficientContrainteService.findByIdContrainte(c.getId());
                        valeur = coeffs.get(colonne).getCoefficient();
                    }

                    // variables S
                    else if (colonne >= nbVariables && colonne < nbVariables + nbVariablesEcart) {
                        Integer colonneEcart = indexVariableEcartParContrainte.get(ligne);
                        if (colonneEcart != null && colonne == colonneEcart) {
                            if (c.getTypeContrainte().equals(">=")) {
                                valeur = -1.0;
                            } else if (c.getTypeContrainte().equals("<=")) {
                                valeur = 1.0;
                            }
                        }
                    }

                    // variables a ← utiliser nbArtificielles et non nbContraintes
                    else if (colonne >= nbVariables + nbVariablesEcart
                            && colonne < nbVariables + nbVariablesEcart + nbArtificielles) {
                        if (colonne - nbVariables - nbVariablesEcart == ligne) {
                            valeur = 1.0;
                        } else {
                            valeur = 0.0;
                        }
                    }
                    // second membre
                    else if (colonne == nbColonnes - 1) {
                        valeur = c.getSecondMembre();
                    }
                }

                // =========
                // Ligne Z
                // =========
                else {
                    // Récupérer les cb : coefficients des variables de base dans -W
                    // cb = -1 si variable artificielle, 0 sinon
                    List<Double> cb = new ArrayList<>();
                    for (int i = 0; i < contraintes.size(); i++) {
                        Contrainte c = contraintes.get(i);
                        if (c.getTypeContrainte().equals(">=") || c.getTypeContrainte().equals("=")) {
                            cb.add(-1.0); // artificielle en base au départ
                        } else {
                            cb.add(0.0); // variable d'écart en base au départ
                        }
                    }

                    // variables x
                    if (colonne < nbVariables) {
                        // cj = 0 (x1, x2 ne sont pas dans -W)
                        double cj = 0.0;
                        // zj = somme(cb_i * a_i) pour chaque ligne i
                        double sommeA = 0.0;
                        for (int i = 0; i < contraintes.size(); i++) {
                            Contrainte c = contraintes.get(i);
                            List<CoefficientContrainte> coeffs = coefficientContrainteService
                                    .findByIdContrainte(c.getId());
                            double a_i = coeffs.get(colonne).getCoefficient();
                            sommeA += cb.get(i) * a_i;
                        }
                        valeur = cj - sommeA; // cj - zj
                    }
                    // variables S
                    else if (colonne >= nbVariables && colonne < nbVariables + nbVariablesEcart) {
                        // cj = 0 (s1, s2 ne sont pas dans -W)
                        double cj = 0.0;
                        // zj = somme(cb_i * a_i)
                        double sommeA = 0.0;
                        for (int i = 0; i < contraintes.size(); i++) {
                            Contrainte c = contraintes.get(i);
                            if (c.getTypeContrainte().equals(">=")) {
                                Integer colonneEcart = indexVariableEcartParContrainte.get(i);
                                if (colonneEcart != null && colonne == colonneEcart) {
                                    double a_i = -1.0; // coefficient de s dans la contrainte >=
                                    sommeA += cb.get(i) * a_i;
                                } else {
                                    double a_i = 0.0;
                                    sommeA += cb.get(i) * a_i;
                                }
                            } else {
                                double a_i = 0.0;
                                sommeA += cb.get(i) * a_i;
                            }
                        }
                        valeur = cj - sommeA; // cj - zj
                    }
                    // variables a
                    else if (colonne >= nbVariables + nbVariablesEcart
                            && colonne < nbVariables + nbVariablesEcart + nbArtificielles) {
                        // cj = -1 (artificielle dans -W)
                        double cj = -1.0;
                        // zj = somme(cb_i * a_i)
                        // a_i = 1 si c'est la colonne de cette artificielle, 0 sinon
                        double sommeA = 0.0;
                        int indexArt = colonne - (nbVariables + nbVariablesEcart);
                        for (int i = 0; i < contraintes.size(); i++) {
                            double a_i = (i == indexArt) ? 1.0 : 0.0;
                            sommeA += cb.get(i) * a_i;
                        }
                        valeur = cj - sommeA; // cj - zj
                    }
                    // second membre b
                    else if (colonne == nbColonnes - 1) {
                        // b = -W = somme(cb_i * b_i)
                        double sommeA = 0.0;
                        for (int i = 0; i < contraintes.size(); i++) {
                            Contrainte c = contraintes.get(i);
                            double a_i = c.getSecondMembre();
                            sommeA += cb.get(i) * a_i;
                        }
                        valeur = sommeA; // -W directement
                    }
                }
                // =========================
                // INSERT CELLULE
                // =========================
                CelluleTableau cellule = new CelluleTableau(idTableau, ligne, colonne, ligneBase.get(ligne),
                        colonnes.get(colonne), valeur);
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
            fonctionService.irrealisable(idProbleme, idTableau, colonnes.toArray(new String[0]), fonctions, nbVariables,
                    nbContraintes);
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

            List<CelluleTableau> celluleLigneZ = celluleTableauService.findByLigneZ(idTableau);
            List<Double> ligneZ = new ArrayList<>();

            for (CelluleTableau c : celluleLigneZ) {

                // on ignore le second membre (b)
                if (!c.getNomVariable().equals("b")) {
                    ligneZ.add(c.getValeur());
                }
            }

            simplexeSimpleService.suiteTableauSimplexe(idProbleme, idTableau, nbContraintes, pivot, nbLignes,
                    nbColonnes, idPhase, colonnes.toArray(new String[0]), nbVariables, fonctions, ligneZ,
                    ligneBase.toArray(new String[0]), false);

            int idTableauSaved = tableauSimplexeService.findAll().get(tableauSimplexeService.findAll().size() - 1)
                    .getId();
            List<String> variableBase = celluleTableauService.findVariableBaseByIdTableau(idTableauSaved);

            for (String varBase : variableBase) {
                if (varBase.startsWith("a")) {
                    fonctionService.irrealisableFinPhase1(idProbleme, idTableauSaved, colonnes.toArray(new String[0]), fonctions,
                            nbVariables,
                            nbContraintes);
                    break;
                }
            }
        }

        // =========================
        // Phase 2
        // =========================

        int idTableauLastSaved = tableauSimplexeService.findAll().get(tableauSimplexeService.findAll().size() - 1)
                .getId();

        List<String> colonnesPhase2 = new ArrayList<>();
        for (String col : colonnes) {
            if (!col.startsWith("a")) {
                colonnesPhase2.add(col);
            }
        }
        simplexe2emePhaseService.simplexe2Phase2eme(idProbleme, idTableauLastSaved, colonnesPhase2);

    }

}
