package model;



public class CelluleTableau {

    private int id;
    private int idTableauSimplexe;
    private int ligne;
    private int colonne;
    private String variableBase;
    private String nomVariable;
    private Double valeur;

    public CelluleTableau() {
    }

    public CelluleTableau(int idTableauSimplexe, int ligne, int colonne, String variableBase, String nomVariable, Double valeur) {
        this.idTableauSimplexe = idTableauSimplexe;
        this.ligne = ligne;
        this.colonne = colonne;
        this.variableBase = variableBase;
        this.nomVariable = nomVariable;
        this.valeur = valeur;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdTableauSimplexe() {
        return idTableauSimplexe;
    }

    public void setIdTableauSimplexe(int idTableauSimplexe) {
        this.idTableauSimplexe = idTableauSimplexe;
    }

    public int getLigne() {
        return ligne;
    }

    public void setLigne(int ligne) {
        this.ligne = ligne;
    }

    public int getColonne() {
        return colonne;
    }

    public void setColonne(int colonne) {
        this.colonne = colonne;
    }

    public String getVariableBase() {
        return variableBase;
    }

    public void setVariableBase(String variableBase) {
        this.variableBase = variableBase;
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