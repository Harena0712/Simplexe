package model;

public class FonctionObjectif {

    private int id;
    private int idProbleme;
    private int indiceVariable;
    private Double coefficient;

    public FonctionObjectif() {
    }

    public FonctionObjectif(int idProbleme, int indiceVariable, Double coefficient) {
        this.idProbleme = idProbleme;
        this.indiceVariable = indiceVariable;
        this.coefficient = coefficient;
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

    public int getIndiceVariable() {
        return indiceVariable;
    }

    public void setIndiceVariable(int indiceVariable) {
        this.indiceVariable = indiceVariable;
    }

    public Double getCoefficient() {
        return coefficient;
    }

    public void setCoefficient(Double coefficient) {
        this.coefficient = coefficient;
    }
}