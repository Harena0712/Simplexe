package model;



public class Contrainte {

    private int id;
    private int idProbleme;
    private String typeContrainte;
    private Double secondMembre;

    public Contrainte() {
    }

    public Contrainte(int idProbleme, String typeContrainte, Double secondMembre) {
        this.idProbleme = idProbleme;
        this.typeContrainte = typeContrainte;
        this.secondMembre = secondMembre;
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

    public String getTypeContrainte() {
        return typeContrainte;
    }

    public void setTypeContrainte(String typeContrainte) {
        this.typeContrainte = typeContrainte;
    }

    public Double getSecondMembre() {
        return secondMembre;
    }

    public void setSecondMembre(Double secondMembre) {
        this.secondMembre = secondMembre;
    }
}