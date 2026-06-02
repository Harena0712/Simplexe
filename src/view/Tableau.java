package view;

import java.awt.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import javax.swing.*;

import model.*;
import service.*;

public class Tableau extends JPanel {

    private static final Color BG = new Color(250, 252, 255);

    private PhaseService phaseService = new PhaseService();
    private TableauSimplexeService tableauSimplexeService = new TableauSimplexeService();
    private CelluleTableauService celluleTableauService = new CelluleTableauService();

    private JPanel panelTableau;

    public Tableau(int idProbleme) throws Exception {
        setLayout(null);
        setBackground(BG);

        JLabel titre = new JLabel("Tableau du simplexe");
        titre.setFont(new Font("Arial", Font.PLAIN, 25));
        titre.setBounds(270, 10, 400, 30);
        add(titre);

        JLabel text = new JLabel("Choix du tableau : ");
        text.setFont(new Font("Arial", Font.PLAIN, 16));
        text.setBounds(230, -10, 170, 150);
        add(text);

        List<Phase> lesPhases = phaseService.findByIdProbleme(idProbleme);

        List<TableauSimplexe> lesTableaux = new ArrayList<>();

        for (Phase p : lesPhases) {
            lesTableaux.addAll(tableauSimplexeService.findByIdPhase(p.getId()));
        }

        JComboBox<String> tableaux = new JComboBox<>();
        if (lesPhases.size() == 1) {
            for (TableauSimplexe t : lesTableaux) {
                int numero = t.getNumeroIteration() + 1;
                tableaux.addItem("Tableau " + numero);
            }
        } else {
            for (Phase p : lesPhases) {
                for (TableauSimplexe t : lesTableaux) {
                    if (t.getIdPhase() == p.getId()) {
                        int numero = t.getNumeroIteration() + 1;
                        tableaux.addItem("Phase " + p.getNumeroPhase() + " - Tableau " + numero);

                    }
                }
            }
        }
        tableaux.setBounds(400, 50, 200, 30);
        add(tableaux);

        panelTableau = new JPanel();
        panelTableau.setLayout(null);
        panelTableau.setBounds(0, 70, 800, 300);
        panelTableau.setBackground(BG);

        add(panelTableau);

        tableaux.addActionListener(e -> {
            String index = tableaux.getSelectedItem().toString();

            if (lesPhases.size() == 1) {
                int numeroTableau = getNumeroTableau(index);
                try {
                    TableauSimplexe tableauSimplexe = tableauSimplexeService.findByIdPhaseNumeroiteraion(lesPhases.get(0).getId(), numeroTableau - 1);
                    List<CelluleTableau> cellules = celluleTableauService.findByIdTableauSimplexe(tableauSimplexe.getId());

                    panelTableau.removeAll();
                    afficherTableau(cellules);

                    panelTableau.revalidate();
                    panelTableau.repaint();

                } catch (Exception ex) {
                    throw new RuntimeException(ex);
                }
            }
            else {
                int[] phaseEtNumero = getPhaseEtNumero(index);
                int numPhase = phaseEtNumero[0];
                int numeroTableau = phaseEtNumero[1];

                try {
                    Phase phase = null;
                    for (Phase p : lesPhases) {
                        if (p.getNumeroPhase() == numPhase) {
                            phase = p;
                            break;
                        }
                    }
                    TableauSimplexe tableauSimplexe = tableauSimplexeService.findByIdPhaseNumeroiteraion(phase.getId(), numeroTableau - 1);
                    List<CelluleTableau> cellules = celluleTableauService.findByIdTableauSimplexe(tableauSimplexe.getId());

                    panelTableau.removeAll();
                    afficherTableau(cellules);

                    panelTableau.revalidate();
                    panelTableau.repaint();

                } catch (Exception ex) {
                    throw new RuntimeException(ex);
                }
            }

        });
    }

    public void afficherTableau(List<CelluleTableau> cellules) {

        // =========================
        // REGROUPER PAR LIGNE
        // =========================
        Map<Integer, List<CelluleTableau>> lignesMap = new TreeMap<>();

        for (CelluleTableau c : cellules) {
            lignesMap.computeIfAbsent(c.getLigne(), k -> new ArrayList<>()).add(c);
        }

        // =========================
        // TRIER LES COLONNES
        // =========================
        List<Integer> colonnes = cellules.stream().map(CelluleTableau::getColonne).distinct().sorted().toList();
        int nbColonnes = colonnes.size();

        // =========================
        // HEADER
        // =========================
        String[] header = new String[nbColonnes + 1];
        header[0] = "Base";

        for (int i = 0; i < nbColonnes; i++) {
            final int index = i;
            header[i + 1] = cellules.stream()
                    .filter(c -> c.getColonne() == colonnes.get(index))
                    .findFirst()
                    .map(CelluleTableau::getNomVariable)
                    .orElse("?");
        }

        // =========================
        // DATA
        // =========================
        String[][] data = new String[lignesMap.size()][nbColonnes + 1];

        int row = 0;

        for (Map.Entry<Integer, List<CelluleTableau>> entry : lignesMap.entrySet()) {
            List<CelluleTableau> ligne = entry.getValue();

            // trier la ligne par colonne
            ligne.sort(Comparator.comparingInt(CelluleTableau::getColonne));
            data[row][0] = ligne.get(0).getVariableBase();

            for (int i = 0; i < ligne.size(); i++) {
                data[row][i + 1] = String.format("%.2f", ligne.get(i).getValeur());
            }

            row++;
        }

        // =========================
        // TABLE JTABLE
        // =========================
        JTable table = new JTable(data, header);

        table.setEnabled(false);
        table.setRowHeight(25);
        table.setFont(new Font("Arial", Font.PLAIN, 14));

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(50, 30, 700, 200);

        panelTableau.removeAll();
        panelTableau.add(scrollPane);
        panelTableau.revalidate();
        panelTableau.repaint();
    }

    public int getNumeroTableau(String texte) {
        String[] parties = texte.split("Tableau ");
        return Integer.parseInt(parties[1].trim());
    }

    public int[] getPhaseEtNumero(String texte) {
        String[] parties = texte.split(" - ");

        String phaseTexte = parties[0];
        String tableauTexte = parties[1];

        int phase = Integer.parseInt(phaseTexte.replace("Phase", "").trim());
        int numero = Integer.parseInt(tableauTexte.replace("Tableau", "").trim());

        return new int[] { phase, numero };
    }
}
