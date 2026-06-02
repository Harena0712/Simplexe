package DTO;

import java.util.List;

import javax.swing.*;

public class ContraintePanel {
    private List<JTextField> coefficients;
    private JComboBox<String> signe;
    private JTextField secondMembre;

    public ContraintePanel(List<JTextField> coefficients, JComboBox<String> signe, JTextField secondMembre) {
        this.coefficients = coefficients;
        this.signe = signe;
        this.secondMembre = secondMembre;
    }

    public List<JTextField> getCoefficients() {
        return coefficients;
    }

    public JComboBox<String> getSigne() { 
        return signe; 
    }

    public JTextField getSecondMembre() { 
        return secondMembre; 
    }
}