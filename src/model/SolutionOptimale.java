package model;



public class SolutionOptimale {

    private int id;
    private int idProbleme;
    private Double valeurObjectif;
    private String statut;

    public SolutionOptimale() {
    }

    public SolutionOptimale(int idProbleme, Double valeurObjectif, String statut) {
        this.idProbleme = idProbleme;
        this.valeurObjectif = valeurObjectif;
        this.statut = statut;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdProbleme() {
        return idProbleme;
    }

    public void setIdProbleme(int idProbleme) {
        this.idProbleme = idProbleme;
    }

    public Double getValeurObjectif() {
        return valeurObjectif;
    }

    public void setValeurObjectif(Double valeurObjectif) {
        this.valeurObjectif = valeurObjectif;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }
}