package view;

import java.awt.*;
import java.util.List;
import javax.swing.*;

import model.*;
import service.*;

public class Resultat extends JPanel {

    private static final Color BG = new Color(250, 252, 255);

    private ProblemeService problemeService = new ProblemeService();
    private SolutionVariableService solutionVariableService = new SolutionVariableService();
    private SolutionOptimaleService solutionOptimaleService = new SolutionOptimaleService();

    private int idProbleme;

    private JPanel panelResultats;

    public Resultat() throws Exception {
        setLayout(null);
        setBackground(BG);

        JLabel titre = new JLabel("Resultats des problemes");
        titre.setFont(new Font("Arial", Font.PLAIN, 25));
        titre.setBounds(180, 10, 400, 30);
        add(titre);

        List<Probleme> lesProblemes = problemeService.findAll();

        JLabel text = new JLabel("Choix du probleme : ");
        text.setFont(new Font("Arial", Font.PLAIN, 16));
        text.setBounds(230, -10, 170, 150);
        add(text);

        JComboBox<Integer> problemes = new JComboBox<>();
        for (Probleme p : lesProblemes) {
            problemes.addItem(p.getId());
        }
        problemes.setBounds(390, 57, 50, 20);
        add(problemes);

        panelResultats = new JPanel();
        panelResultats.setLayout(null);
        panelResultats.setBounds(0, 30, 800, 300);
        panelResultats.setBackground(BG);

        add(panelResultats);

        problemes.addActionListener(e -> {

            idProbleme = (Integer) problemes.getSelectedItem();

            try {
                List<SolutionVariable> solutionVariables = solutionVariableService.findByIdProbleme(idProbleme);
                SolutionOptimale solutionOptimale = solutionOptimaleService.findByIdProbleme(idProbleme);

                panelResultats.removeAll();
                afficherResultats(solutionVariables, solutionOptimale);

                panelResultats.revalidate();
                panelResultats.repaint();

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });
    }

    public void afficherResultats(List<SolutionVariable> solutionVariables, SolutionOptimale solutionOptimale) {
        JLabel resultat = new JLabel();
        resultat.setFont(new Font("Arial", Font.PLAIN, 20));
        resultat.setBounds(50, 30, 700, 150);
        panelResultats.add(resultat);

        if (solutionOptimale.getStatut().equals("OPTIMAL")) {
            resultat.setForeground(new Color(0, 128, 0));
            resultat.setBounds(120, 30, 700, 150);
            resultat.setText("Solution optimale trouvée, valeur optimale: Z = " + solutionOptimale.getValeurObjectif());
        } else if (solutionOptimale.getStatut().equals("NON_BORNE")) {
            resultat.setForeground(new Color(255, 0, 0));
            resultat.setText("Le problème est non borné. Solution enregistrée.");
        } else if (solutionOptimale.getStatut().equals("IRREALISABLE_AUCUNE_SOLUTION")) {
            resultat.setForeground(new Color(255, 0, 0));
            resultat.setBounds(100, 30, 700, 150);
            resultat.setText("Le problème est irréalisable. Aucune solution n'existe.");
        } else if (solutionOptimale.getStatut().equals("IRREALISABLE_SOLUTION_IMPOSSIBLE")) {
            resultat.setForeground(new Color(255, 0, 0));
            resultat.setText("Le problème est irréalisable. Impossible de trouver une solution.");
        } else if (solutionOptimale.getStatut().equals("MULTIPLE")) {
            resultat.setForeground(new Color(255, 165, 0));
            resultat.setText("Il existe plusieurs solutions optimales. Valeur optimale: Z = " + solutionOptimale.getValeurObjectif());
        } else {
            resultat.setText("Statut de la solution inconnue.");
        }

        for (int i = 0; i < solutionVariables.size(); i++) {
            JLabel variables = new JLabel();
            variables.setFont(new Font("Arial", Font.PLAIN, 20));
            variables.setBounds(230 + i * 100, 70, 90, 150);
            panelResultats.add(variables);

            if (solutionVariables.get(i).getNomVariable().startsWith("x")) {
                variables.setText(
                        solutionVariables.get(i).getNomVariable() + " = " + solutionVariables.get(i).getValeur());
            }
        }

        JButton voirTable = new JButton("Voir les tableaux");
        voirTable.setBounds(220, 210, 200, 40);
        voirTable.setFont(new Font("Arial", Font.PLAIN, 18));
        panelResultats.add(voirTable);

        voirTable.addActionListener(e -> {
            try {
                new TableauFenetre(idProbleme);
            } catch (Exception e1) {
                e1.printStackTrace();
            }
        });
    }
}
