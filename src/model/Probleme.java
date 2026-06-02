package model;

import java.time.LocalDateTime;

public class Probleme {

    private int id;
    private String typeOptimisation;
    private int nbVariables;
    private int nbContraintes;
    private LocalDateTime dateCreation;

    public Probleme() {
    }

    public Probleme(String typeOptimisation, int nbVariables, int nbContraintes) {
        this.typeOptimisation = typeOptimisation;
        this.nbVariables = nbVariables;
        this.nbContraintes = nbContraintes;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTypeOptimisation() {
        return typeOptimisation;
    }

    public void setTypeOptimisation(String typeOptimisation) {
        this.typeOptimisation = typeOptimisation;
    }

    public int getNbVariables() {
        return nbVariables;
    }

    public void setNbVariables(int nbVariables) {
        this.nbVariables = nbVariables;
    }

    public int getNbContraintes() {
        return nbContraintes;
    }

    public void setNbContraintes(int nbContraintes) {
        this.nbContraintes = nbContraintes;
    }

    public LocalDateTime getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(LocalDateTime dateCreation) {
        this.dateCreation = dateCreation;
    }
}