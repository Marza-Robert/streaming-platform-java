import com.formdev.flatlaf.FlatDarkLaf;
import exception.DateInvalideException;
import model.*;

import javax.swing.*;

public class Main {
    public static void main(String[] args) throws DateInvalideException {
        FlatDarkLaf.setup();   // tema dark, inainte de orice fereastra

        Platforma platforma = new Platforma();

        // film de test
        Gen sf = new Gen("SF");
        Regizor nolan = new Regizor("Christopher Nolan", 1970);
        Film f = new Film(1, "Inception", 2010, sf, "Un hot care fura idei din vise.",
                "postere/inception.jpg", false, 148, nolan);
        f.adaugaActor(new Actor("Leonardo DiCaprio", 1974));
        platforma.adaugaContinut(f);

        // serial de test
        Gen drama = new Gen("Drama");
        Serial bb = new Serial(2, "Breaking Bad", 2008, drama,
                "Un profesor de chimie devine traficant.", "postere/breaking_bad.jpg", true);
        Sezon s1 = new Sezon(1);
        s1.adaugaEpisod(new Episod(1, "Pilot", 58));
        s1.adaugaEpisod(new Episod(2, "Cat's in the Bag", 48));
        bb.adaugaSezon(s1);
        platforma.adaugaContinut(bb);

        // polimorfism: filmul si serialul parcurse ca Continut
        for (Continut c : platforma.getCatalog()) {
            System.out.println(c.getTip() + ": " + c);
        }

        // ===== AICI PUI TESTELE =====
        try {
            platforma.modificaContinut(1, "Inception 2", 2020, sf, true);
            System.out.println("Dupa modificare: " + platforma.gasesteDupaId(1));

            platforma.stergeContinut(2);
            System.out.println("Titluri ramase: " + platforma.getCatalog().size());

            platforma.stergeContinut(99);
        } catch (DateInvalideException e) {
            System.out.println("Eroare: " + e.getMessage());
        }
        // ===== PANA AICI =====

        // fereastra de test, o inlocuim mai tarziu cu LoginFrame
        JFrame frame = new JFrame("StreamHub");
        frame.setSize(800, 500);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(new JLabel("StreamHub - in lucru", SwingConstants.CENTER));
        frame.setVisible(true);
    }
}