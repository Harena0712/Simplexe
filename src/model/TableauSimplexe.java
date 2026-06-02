package model;

public class TableauSimplexe {

    private int id;
    private int idPhase;
    private int numeroIteration;
    private String variableEntrante;
    private String variableSortante;
    private Double pivot;
    private Double valeurZ;

    public TableauSimplexe() {
    }

    public TableauSimplexe(int idPhase, int numeroIteration, String variableEntrante, String variableSortante, Double pivot, Double valeurZ) {
        this.idPhase = idPhase;
        this.numeroIteration = numeroIteration;
        this.variableEntrante = variableEntrante;
        this.variableSortante = variableSortante;
        this.pivot = pivot;
        this.valeurZ = valeurZ;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdPhase() {
        return idPhase;
    }

    public void setIdPhase(int idPhase) {
        this.idPhase = idPhase;
    }

    public int getNumeroIteration() {
        return numeroIteration;
    }

    public void setNumeroIteration(int numeroIteration) {
        this.numeroIteration = numeroIteration;
    }

    public String getVariableEntrante() {
        return variableEntrante;
    }

    public void setVariableEntrante(String variableEntrante) {
        this.variableEntrante = variableEntrante;
    }

    public String getVariableSortante() {
        return variableSortante;
    }

    public void setVariableSortante(String variableSortante) {
        this.variableSortante = variableSortante;
    }

    public Double getPivot() {
        return pivot;
    }

    public void setPivot(Double pivot) {
        this.pivot = pivot;
    }

    public Double getValeurZ() {
        return valeurZ;
    }

    public void setValeurZ(Double valeurZ) {
        this.valeurZ = valeurZ;
    }
}