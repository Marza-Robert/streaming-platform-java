import com.formdev.flatlaf.FlatDarkLaf;
import model.Platforma;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        FlatDarkLaf.setup();   // tema dark, inainte de orice fereastra

        Platforma platforma = new Platforma();

        // fereastra de test, o inlocuim mai tarziu cu LoginFrame
        JFrame frame = new JFrame("StreamHub");
        frame.setSize(800, 500);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(new JLabel("StreamHub - in lucru", SwingConstants.CENTER));
        frame.setVisible(true);
    }
}