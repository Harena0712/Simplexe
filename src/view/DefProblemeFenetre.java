package view;
import javax.swing.JFrame;

public class DefProblemeFenetre  extends JFrame{
    public DefProblemeFenetre() {
        setTitle("Definition du probleme");   
        setSize(400, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        DefProbleme a = new DefProbleme();
        add(a);

        setLocationRelativeTo(null);
        setVisible(true);
    }
}
