package view;
import javax.swing.JFrame;

public class ResultatFenetre extends JFrame{
    public ResultatFenetre() throws Exception {
        setTitle("Résultats");
        setSize(660, 400);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        Resultat a = new Resultat();
        add(a);

        setLocationRelativeTo(null);
        setVisible(true);
    }
}
