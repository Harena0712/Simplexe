package view;

import java.awt.*;
import javax.swing.*;

import model.Probleme;
import service.ProblemeService;

public class DefProbleme extends JPanel {

    private static final Color BG = new Color(250, 252, 255);

    private ProblemeService problemeService = new ProblemeService();
    
    public DefProbleme() {
        setLayout(null);
        setBackground(BG);

        JLabel titre = new JLabel("Definition du probleme");
        titre.setFont(new Font("Arial", Font.PLAIN, 25));
        titre.setBounds(70, 10, 400, 30);
        add(titre);


        JLabel nbVariableLabel = new JLabel("Nombre de variable");
        nbVariableLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        nbVariableLabel.setBounds(100, 70, 200, 25);
        add(nbVariableLabel);

        JTextField nbVariable = new JTextField();
        nbVariable.setBounds(100, 95, 200, 25);
        add(nbVariable);


        JLabel nbContrainteLabel = new JLabel("Nombre de contraintes");
        nbContrainteLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        nbContrainteLabel.setBounds(100, 125, 200, 25);
        add(nbContrainteLabel);

        JTextField nbContrainte = new JTextField();
        nbContrainte.setBounds(100, 150, 200, 25);
        add(nbContrainte);


        JButton valider = new JButton("Valider");
        valider.setFont(new Font("Arial", Font.BOLD, 16));
        valider.setBounds(100, 190, 200, 40);
        add(valider);

        JButton voirResultat = new JButton("Voir les resultats");
        voirResultat.setFont(new Font("Arial", Font.BOLD, 16));
        voirResultat.setBounds(100, 250, 200, 40);
        add(voirResultat);

        valider.addActionListener(e -> {

            if (nbVariable.getText().isEmpty() || nbContrainte.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Veuillez entrer des valeurs valides pour le nombre de variables et de contraintes.", "Erreur", JOptionPane.ERROR_MESSAGE);
                return;
            }
            int nbVariableInt = Integer.parseInt(nbVariable.getText());
            int nbContrainteInt = Integer.parseInt(nbContrainte.getText());

            Probleme probleme = new Probleme("NUL" ,nbVariableInt, nbContrainteInt);

            int idProblemeSaved;
            try {
                problemeService.save(probleme);

                idProblemeSaved = problemeService.findAll().get(problemeService.findAll().size() - 1).getId(); // Récupère le dernier problème ajouté
                new SaisieDonneeFenetre(idProblemeSaved);
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Erreur lors de l'enregistrement du problème.", "Erreur", JOptionPane.ERROR_MESSAGE);
                return;
            }
        });

        voirResultat.addActionListener(e -> {
            try {
                new ResultatFenetre();
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Erreur lors de l'ouverture de la fenêtre des résultats.", "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        }); 
    }
}
