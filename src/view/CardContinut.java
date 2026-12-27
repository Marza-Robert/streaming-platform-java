package view;

import model.Continut;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

public class CardContinut extends JPanel {
    private static final int LATIME = 150;
    private static final int INALTIME = 220;

    // posterele deja micsorate, ca sa nu le incarcam de mai multe ori
    private static Map<String, ImageIcon> postereIncarcate = new HashMap<>();

    private Continut continut;
    private boolean selectat = false;

    public CardContinut(Continut continut) {
        this.continut = continut;

        setLayout(new BorderLayout(0, 5));
        setCursor(new Cursor(Cursor.HAND_CURSOR));
        add(creeazaPoster(), BorderLayout.CENTER);
        add(creeazaText(), BorderLayout.SOUTH);
        puneChenar(getBackground());

        // chenar alb cand treci cu mouse-ul peste card
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                if (!selectat) {
                    puneChenar(Color.WHITE);
                }
            }

            @Override
            public void mouseExited(MouseEvent e) {
                if (!selectat) {
                    puneChenar(getBackground());
                }
            }
        });
    }

    private JLabel creeazaPoster() {
        JLabel lblPoster = new JLabel("Fara poster", SwingConstants.CENTER);
        lblPoster.setPreferredSize(new Dimension(LATIME, INALTIME));
        lblPoster.setOpaque(true);
        lblPoster.setBackground(Color.DARK_GRAY);

        if (new File(continut.getPoster()).exists()) {
            lblPoster.setText("");
            lblPoster.setIcon(incarcaPoster(continut.getPoster()));
        }

        // eticheta din coltul din dreapta sus
        if (continut.isDoarPremium()) {
            JLabel lblPremium = new JLabel("PREMIUM");
            lblPremium.setFont(lblPremium.getFont().deriveFont(Font.BOLD, 10f));
            lblPremium.setForeground(Color.WHITE);
            lblPremium.setOpaque(true);
            lblPremium.setBackground(Tema.ACCENT);
            lblPremium.setBorder(BorderFactory.createEmptyBorder(3, 6, 3, 6));
            lblPoster.setLayout(new FlowLayout(FlowLayout.RIGHT, 0, 0));
            lblPoster.add(lblPremium);
        }
        return lblPoster;
    }

    private ImageIcon incarcaPoster(String cale) {
        if (!postereIncarcate.containsKey(cale)) {
            Image original = new ImageIcon(cale).getImage();
            Image mica = original.getScaledInstance(LATIME, INALTIME, Image.SCALE_SMOOTH);

            // pastram doar imaginea mica, nu si originalul
            BufferedImage copie = new BufferedImage(LATIME, INALTIME, BufferedImage.TYPE_INT_RGB);
            Graphics g = copie.getGraphics();
            g.drawImage(new ImageIcon(mica).getImage(), 0, 0, null);
            g.dispose();
            postereIncarcate.put(cale, new ImageIcon(copie));
        }
        return postereIncarcate.get(cale);
    }

    private JPanel creeazaText() {
        JLabel lblTitlu = new JLabel(continut.getTitlu());
        lblTitlu.setFont(lblTitlu.getFont().deriveFont(Font.BOLD));
        lblTitlu.setPreferredSize(new Dimension(LATIME, 20));   // titlurile lungi se taie cu ...

        JLabel lblTip = new JLabel(continut.getTip() + ", " + continut.getAn());
        lblTip.setForeground(Tema.TEXT_GRI);

        JLabel lblNota = new JLabel();
        lblNota.setForeground(Tema.GALBEN);
        if (continut.getNotaMedie() > 0) {
            lblNota.setText("\u2605 " + String.format("%.1f", continut.getNotaMedie()));   // stea
        }

        JPanel detalii = new JPanel(new BorderLayout());
        detalii.setOpaque(false);
        detalii.add(lblTip, BorderLayout.WEST);
        detalii.add(lblNota, BorderLayout.EAST);

        JPanel panou = new JPanel(new GridLayout(2, 1));
        panou.setOpaque(false);
        panou.add(lblTitlu);
        panou.add(detalii);
        return panou;
    }

    // cardul ales are chenar rosu
    public void seteazaSelectat(boolean selectat) {
        this.selectat = selectat;
        if (selectat) {
            puneChenar(Tema.ACCENT);
        } else {
            puneChenar(getBackground());
        }
    }

    private void puneChenar(Color culoare) {
        setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(culoare, 2),
                BorderFactory.createEmptyBorder(5, 5, 5, 5)));
    }

    public Continut getContinut() {
        return continut;
    }
}