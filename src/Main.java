import com.formdev.flatlaf.FlatDarkLaf;
import model.Platforma;
import model.*;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        FlatDarkLaf.setup();   // tema dark, inainte de orice fereastra

        Platforma platforma = new Platforma();
        Gen sf = new Gen("SF");
        Regizor nolan = new Regizor("Christopher Nolan", 1970);
        Film f = new Film(1, "Inception", 2010, sf, "Un hot care fura idei din vise.",
                "postere/inception.jpg", false, 148, nolan);
        f.adaugaActor(new Actor("Leonardo DiCaprio", 1974));

        platforma.adaugaContinut(f);
        System.out.println(f.descriere());
        System.out.println(f.reda());
        System.out.println(f);

        // fereastra de test, o inlocuim mai tarziu cu LoginFrame
        JFrame frame = new JFrame("StreamHub");
        frame.setSize(800, 500);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(new JLabel("StreamHub - in lucru", SwingConstants.CENTER));
        frame.setVisible(true);
    }
}