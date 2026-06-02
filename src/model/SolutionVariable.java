package model;

public class SolutionVariable {

    private int id;
    private int idProbleme;
    private String nomVariable;
    private Double valeur;

    public SolutionVariable() {
    }

    public SolutionVariable(int idProbleme, String nomVariable, Double valeur) {
        this.idProbleme = idProbleme;
        this.nomVariable = nomVariable;
        this.valeur = valeur;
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

    public String getNomVariable() {
        return nomVariable;
    }

    public void setNomVariable(String nomVariable) {
        this.nomVariable = nomVariable;
    }

    public Double getValeur() {
        return valeur;
    }

    public void setValeur(Double valeur) {
        this.valeur = valeur;
    }
}