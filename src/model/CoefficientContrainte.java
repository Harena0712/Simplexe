package model;

public class CoefficientContrainte {

    private int id;
    private int idContrainte;
    private int indiceVariable;
    private double coefficient;

    public CoefficientContrainte() {
    }

    public CoefficientContrainte(int idContrainte, int indiceVariable, double coefficient) {
        this.idContrainte = idContrainte;
        this.indiceVariable = indiceVariable;
        this.coefficient = coefficient;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdContrainte() {
        return idContrainte;
    }

    public void setIdContrainte(int idContrainte) {
        this.idContrainte = idContrainte;
    }

    public int getIndiceVariable() {
        return indiceVariable;
    }

    public void setIndiceVariable(int indiceVariable) {
        this.indiceVariable = indiceVariable;
    }

    public double getCoefficient() {
        return coefficient;
    }

    public void setCoefficient(double coefficient) {
        this.coefficient = coefficient;
    }
}