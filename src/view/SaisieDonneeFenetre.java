package view;
import javax.swing.JFrame;

public class SaisieDonneeFenetre  extends JFrame{
    public SaisieDonneeFenetre(int idProbleme) throws Exception {
        setTitle("Saisie des données");
        setSize(500, 400);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        SaisieDonnee a = new SaisieDonnee(idProbleme);
        add(a);

        setLocationRelativeTo(null);
        setVisible(true);
    }
}
