package view;
import javax.swing.JFrame;

public class TableauFenetre extends JFrame{
    public TableauFenetre(int idProbleme) throws Exception {
        setTitle("Résultats");
        setSize(800, 400);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        Tableau a = new Tableau(idProbleme);
        add(a);

        setLocationRelativeTo(null);
        setVisible(true);
    }
}
