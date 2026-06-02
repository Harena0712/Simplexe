package view;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

import javax.swing.*;

import DTO.ContraintePanel;
import service.*;
import model.*;

public class SaisieDonnee extends JPanel {

    private static final Color BG = new Color(250, 252, 255);

    private ProblemeService problemeService = new ProblemeService();
    private FonctionObjectifService fonctionObjectifService = new FonctionObjectifService();
    private ContrainteService contrainteService = new ContrainteService();
    private CoefficientContrainteService coefficientContrainteService = new CoefficientContrainteService();
    private SimplexeSimpleService simplexeSimpleService = new SimplexeSimpleService();
    private Simplexe2PhaseService simplexe2PhaseService = new Simplexe2PhaseService();

    private int nbVariable;
    private int nbContrainte;

    private List<JTextField> lesVariables = new ArrayList<>();
    private List<ContraintePanel> lesContraintes = new ArrayList<>();

    public SaisieDonnee(int idProblemeSaved) throws Exception {
        setLayout(null);
        setBackground(BG);

        this.nbVariable = problemeService.findById(idProblemeSaved).getNbVariables();
        this.nbContrainte = problemeService.findById(idProblemeSaved).getNbContraintes();

        JLabel titre1 = new JLabel("Saisie des données");
        titre1.setFont(new Font("Arial", Font.PLAIN, 25));
        titre1.setBounds(120, 10, 400, 30);
        add(titre1);

        // ======================================
        // Coefficient de la fonction objectif
        // ======================================

        JLabel titre2 = new JLabel("Coefficient de la fonction objectif");
        titre2.setFont(new Font("Arial", Font.PLAIN, 18));
        titre2.setBounds(100, 50, 300, 25);
        add(titre2);

        JLabel typeOptimLabel = new JLabel("1. Type d'optimisation");
        typeOptimLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        typeOptimLabel.setBounds(50, 100, 200, 25);
        add(typeOptimLabel);

        JComboBox<String> typeOptim = new JComboBox<>();
        typeOptim.addItem("Min");
        typeOptim.addItem("Max");
        typeOptim.setBounds(100, 135, 70, 25);
        add(typeOptim);

        for (int i = 0; i < nbVariable; i++) {
            JTextField C = new JTextField();
            C.setBounds(190 + (i * 60), 135, 40, 25);
            add(C);

            lesVariables.add(C);
        }

        // ===============================================================
        // Champs de l'egalité, liste des contrainte et les second membre
        // ===============================================================

        JLabel titre3 = new JLabel("2. Champs de l'egalité, liste des contrainte et les second membre");
        titre3.setFont(new Font("Arial", Font.PLAIN, 14));
        titre3.setBounds(50, 180, 500, 30);
        add(titre3);

        for (int i = 0; i < nbContrainte; i++) {
            List<JTextField> coefficients = new ArrayList<>();
            JComboBox<String> signe = new JComboBox<>(new String[] { "=", "<", ">", "<=", ">=" });
            JTextField secondMembre = new JTextField();

            ContraintePanel contrainte = new ContraintePanel(coefficients, signe, secondMembre);
            lesContraintes.add(contrainte);

            for (int j = 0; j < nbVariable; j++) {
                JTextField coefficient = new JTextField();
                coefficient.setBounds(100 + (j * 60), 220 + (i * 40), 40, 25);
                add(coefficient);
                coefficients.add(coefficient);
            }

            int xSigne = 100 + (nbVariable * 60);
            signe.setBounds(xSigne, 220 + (i * 40), 60, 25);
            add(signe);

            secondMembre.setBounds(xSigne + 80, 220 + (i * 40), 40, 25);
            add(secondMembre);
        }

        JButton valider = new JButton("Valider");
        valider.setFont(new Font("Arial", Font.PLAIN, 18));
        valider.setBounds(150, 300, 200, 30);
        add(valider);

        valider.addActionListener(e -> {
            // mise a jour du type d'optimisation du probleme

            String typeOptimisation = typeOptim.getSelectedItem().toString();
            try {
                Probleme probleme = problemeService.findById(idProblemeSaved);
                probleme.setTypeOptimisation(typeOptimisation);

                problemeService.update(probleme);
            } catch (Exception e1) {
                e1.printStackTrace();
            }

            // Insertion du fonction objectif

            for (int i = 0; i < lesVariables.size(); i++) {
                double coefficient = Double.parseDouble(lesVariables.get(i).getText());
                FonctionObjectif fo = new FonctionObjectif(idProblemeSaved, i + 1, coefficient);
                try {
                    fonctionObjectifService.save(fo);
                } catch (Exception e1) {
                    e1.printStackTrace();
                }
            }

            // insertion des contraintes

            for (ContraintePanel cp : lesContraintes) {
                String signe = cp.getSigne().getSelectedItem().toString();
                double secondMembre = Double.parseDouble(cp.getSecondMembre().getText());
                Contrainte contrainte = new Contrainte(idProblemeSaved, signe, secondMembre);

                // insertion des signes et secondMembres

                int idContrainteSaved = 0;
                try {
                    contrainteService.save(contrainte);
                    idContrainteSaved = contrainteService.findAll().get(contrainteService.findAll().size() - 1).getId();
                } catch (Exception e1) {
                    e1.printStackTrace();
                }

                // insertion des valeurs des contraintes

                for (int i = 0; i < cp.getCoefficients().size(); i++) {
                    double coefficient = Double.parseDouble(cp.getCoefficients().get(i).getText());
                    CoefficientContrainte cc = new CoefficientContrainte(idContrainteSaved, i + 1, coefficient);

                    try {
                        coefficientContrainteService.save(cc);
                    } catch (Exception e1) {
                        e1.printStackTrace();
                    }
                }
            }

            try {
                boolean is2Phase = contrainteService.is2Phase(idProblemeSaved);
                if (is2Phase) {
                    simplexe2PhaseService.simplexe2Phase1er(idProblemeSaved);
                } else {
                    simplexeSimpleService.tableauSimplexe1er(idProblemeSaved);
                }

                new ResultatFenetre();
            } catch (Exception e1) {
                e1.printStackTrace();
            }

        });
    }
}
