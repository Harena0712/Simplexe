package model;

public class Phase {

    private int id;
    private int idProbleme;
    private int numeroPhase;

    public Phase() {
    }

    public Phase(int idProbleme, int numeroPhase) {
        this.idProbleme = idProbleme;
        this.numeroPhase = numeroPhase;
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

    public int getNumeroPhase() {
        return numeroPhase;
    }

    public void setNumeroPhase(int numeroPhase) {
        this.numeroPhase = numeroPhase;
    }
}