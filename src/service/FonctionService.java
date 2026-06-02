package service;

import java.util.ArrayList;
import java.util.List;

import model.*;
import view.ResultatFenetre;

public class FonctionService {
    private SolutionVariableService solutionVariableService = new SolutionVariableService();
    private SolutionOptimaleService solutionOptimaleService = new SolutionOptimaleService();
    private CelluleTableauService celluleTableauService = new CelluleTableauService();

    private java.util.Map<String, Double> construireValeurBParVariableBase(int idTableau) throws Exception {
        java.util.Map<String, Double> valeurBParBase = new java.util.HashMap<>();
        List<CelluleTableau> cellules = celluleTableauService.findByIdTableauSimplexe(idTableau);

        for (CelluleTableau cellule : cellules) {
            if ("b".equals(cellule.getNomVariable()) && cellule.getVariableBase() != null) {
                valeurBParBase.put(cellule.getVariableBase(), cellule.getValeur());
            }
        }

        return valeurBParBase;
    }

    public void nonBorne(int idProbleme, String[] colonnes, List<FonctionObjectif> fonctions, int nbVariables, int nbContraintes) throws Exception {

        for (int i = 0; i < colonnes.length - 1; i++) {
            // les x variables
            if (i < nbVariables) {
                solutionVariableService.save(new SolutionVariable(idProbleme, colonnes[i], 0.0));
            } else if (i < nbVariables + nbContraintes) {
                // les s variables
                FonctionObjectif f = fonctions.get(i);
                solutionVariableService.save(new SolutionVariable(idProbleme, colonnes[i], f.getCoefficient()));
            }
        }

        solutionOptimaleService.save(new SolutionOptimale(idProbleme, 0.0, "NON BORNE"));
        
        new ResultatFenetre();
    }

    public List<Double> calculLignePivot(List<Double> valeur, double pivot) {
        List<Double> resultat = new ArrayList<>();

        for(double valeurLigne : valeur) {
            if (pivot != 0) {
                resultat.add(valeurLigne / pivot);
            } else {
                resultat.add(Double.MAX_VALUE); // ou une autre valeur pour indiquer l'infini
            }
        }
        return resultat;
    }

    public List<Double> calculAutreLigne(List<Double> lignePivot, List<Double> autreLigne, double colonnePivot) {
        List<Double> resultat = new ArrayList<>();

        for (int i = 0; i < lignePivot.size(); i++) {
            double nouvelleLigne = autreLigne.get(i) - (colonnePivot * lignePivot.get(i));
            resultat.add(nouvelleLigne);
        }
        return resultat;
    }

    public void irrealisable(int idProbleme, int idTableau, String[] colonnes, List<FonctionObjectif> fonctions, int nbVariables, int nbContraintes) throws Exception {

        java.util.Map<String, Double> valeurBParBase = construireValeurBParVariableBase(idTableau);

        for (int i = 0; i < colonnes.length - 1; i++) {
            double valeur = valeurBParBase.getOrDefault(colonnes[i], 0.0);
            solutionVariableService.save(new SolutionVariable(idProbleme, colonnes[i], valeur));
        }

        solutionOptimaleService.save(new SolutionOptimale(idProbleme, 0.0, "IRREALISABLE_SOLUTION_IMPOSSIBLE"));
        
        new ResultatFenetre();
    }


    public void irrealisableFinPhase1(int idProbleme, int idTableau, String[] colonnes, List<FonctionObjectif> fonctions, int nbVariables, int nbContraintes) throws Exception {

        java.util.Map<String, Double> valeurBParBase = construireValeurBParVariableBase(idTableau);

        for (int i = 0; i < colonnes.length - 1; i++) {
            double valeur = valeurBParBase.getOrDefault(colonnes[i], 0.0);
            solutionVariableService.save(new SolutionVariable(idProbleme, colonnes[i], valeur));
        }

        solutionOptimaleService.save(new SolutionOptimale(idProbleme, 0.0, "IRREALISABLE_AUCUNE_SOLUTION"));
        
        new ResultatFenetre();
    }

}
