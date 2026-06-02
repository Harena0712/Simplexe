package DTO;

import java.util.List;

public class Autreligne {
    private int ligne;
    private List<Double> valeurs;
    private double pseudoPivot;

    public Autreligne(int ligne, List<Double> valeurs, double pseudoPivot) {
        this.ligne = ligne;
        this.valeurs = valeurs;
        this.pseudoPivot = pseudoPivot;
    }

    public int getLigne() {
        return ligne;
    }
    public void setLigne(int ligne) {
        this.ligne = ligne;
    }

    public List<Double> getValeurs() {
        return valeurs;
    }
    public void setValeurs(List<Double> valeurs) {
        this.valeurs = valeurs;
    }

    public double getPseudoPivot() {
        return pseudoPivot;
    }
    public void setPseudoPivot(double pseudoPivot) {
        this.pseudoPivot = pseudoPivot;
    }
}
