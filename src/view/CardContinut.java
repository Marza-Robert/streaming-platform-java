package view;

import model.Continut;

import javax.swing.*;
import java.awt.*;
import java.io.File;

public class CardContinut extends JPanel {
    private static final int LATIME = 150;
    private static final int INALTIME = 220;

    private Continut continut;

    public CardContinut(Continut continut) {
        this.continut = continut;

        setLayout(new BorderLayout(0, 5));
        setCursor(new Cursor(Cursor.HAND_CURSOR));
        add(creeazaPoster(), BorderLayout.CENTER);
        add(creeazaText(), BorderLayout.SOUTH);
        seteazaSelectat(false);
    }

    private JLabel creeazaPoster() {
        JLabel lblPoster = new JLabel("Fara poster", SwingConstants.CENTER);
        lblPoster.setPreferredSize(new Dimension(LATIME, INALTIME));
        lblPoster.setOpaque(true);
        lblPoster.setBackground(Color.DARK_GRAY);

        if (new File(continut.getPoster()).exists()) {
            ImageIcon original = new ImageIcon(continut.getPoster());
            Image mica = original.getImage().getScaledInstance(LATIME, INALTIME, Image.SCALE_SMOOTH);
            lblPoster.setText("");
            lblPoster.setIcon(new ImageIcon(mica));
        }
        return lblPoster;
    }

    private JPanel creeazaText() {
        String nota = "fara note";
        if (continut.getNotaMedie() > 0) {
            nota = String.format("%.1f", continut.getNotaMedie());
        }

        JLabel lblTitlu = new JLabel(continut.getTitlu());
        lblTitlu.setFont(lblTitlu.getFont().deriveFont(Font.BOLD));
        lblTitlu.setPreferredSize(new Dimension(LATIME, 20));   // titlurile lungi se taie cu ...
        JLabel lblDetalii = new JLabel(continut.getTip() + " | " + nota);
        lblDetalii.setForeground(Color.GRAY);

        JPanel panou = new JPanel(new GridLayout(2, 1));
        panou.setOpaque(false);
        panou.add(lblTitlu);
        panou.add(lblDetalii);
        return panou;
    }

    // cardul ales are chenar albastru
    public void seteazaSelectat(boolean selectat) {
        Color culoare = getBackground();
        if (selectat) {
            culoare = new Color(55, 138, 221);
        }
        setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(culoare, 2),
                BorderFactory.createEmptyBorder(5, 5, 5, 5)));
    }

    public Continut getContinut() {
        return continut;
    }
}