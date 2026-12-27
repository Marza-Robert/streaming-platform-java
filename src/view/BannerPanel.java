package view;

import model.Continut;
import model.Film;
import model.Serial;

import javax.swing.*;
import java.awt.*;
import java.io.File;

// partea mare de sus: titlul in stanga, imaginea in dreapta
public class BannerPanel extends JPanel {
    private Image fundal;      // imaginea mare din spate
    private Image poster;      // se deseneaza doar daca nu avem imagine speciala de banner

    private JLabel lblTip = new JLabel();
    private JLabel lblTitlu = new JLabel();
    private JLabel lblDetalii = new JLabel();
    private JTextArea txtDescriere = new JTextArea();
    private JButton btnVizioneaza = new JButton("\u25B6  Vizioneaza");
    private JButton btnWatchlist = new JButton("+  Watchlist");
    private JButton btnRecenzie = new JButton("\u2605  Recenzie");

    public BannerPanel() {
        setPreferredSize(new Dimension(900, 340));
        setLayout(new BorderLayout());
        add(creeazaText(), BorderLayout.WEST);
    }

    private JPanel creeazaText() {
        lblTip.setForeground(Tema.ACCENT);
        lblTip.setFont(lblTip.getFont().deriveFont(Font.BOLD, 13f));
        lblTitlu.setForeground(Color.WHITE);
        lblTitlu.setFont(lblTitlu.getFont().deriveFont(Font.BOLD, 40f));
        lblDetalii.setForeground(Tema.GALBEN);

        txtDescriere.setEditable(false);
        txtDescriere.setFocusable(false);
        txtDescriere.setOpaque(false);
        txtDescriere.setLineWrap(true);        // trece singur pe randul urmator
        txtDescriere.setWrapStyleWord(true);
        txtDescriere.setBorder(null);
        txtDescriere.setFont(lblTip.getFont().deriveFont(Font.PLAIN, 15f));
        txtDescriere.setMaximumSize(new Dimension(420, 70));

        btnVizioneaza.setBackground(Tema.ACCENT);
        btnVizioneaza.setForeground(Color.WHITE);

        JPanel butoane = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        butoane.setOpaque(false);
        butoane.add(btnVizioneaza);
        butoane.add(Box.createHorizontalStrut(10));
        butoane.add(btnWatchlist);
        butoane.add(Box.createHorizontalStrut(10));
        butoane.add(btnRecenzie);

        JPanel panou = new JPanel();
        panou.setOpaque(false);
        panou.setLayout(new BoxLayout(panou, BoxLayout.Y_AXIS));   // unul sub altul
        panou.setBorder(BorderFactory.createEmptyBorder(45, 25, 25, 0));
        JComponent[] randuri = {lblTip, lblTitlu, lblDetalii, txtDescriere, butoane};
        for (JComponent rand : randuri) {
            rand.setAlignmentX(LEFT_ALIGNMENT);
            panou.add(rand);
            panou.add(Box.createVerticalStrut(10));
        }
        return panou;
    }

    public void afiseaza(Continut c) {
        lblTip.setText(c.getTip().toUpperCase());
        lblTitlu.setText(c.getTitlu());
        txtDescriere.setText(c.getDescriereScurta());

        String detalii = c.getAn() + "   " + c.getGen();
        if (c.getNotaMedie() > 0) {
            detalii = "\u2605 " + String.format("%.1f", c.getNotaMedie()) + "   " + detalii;
        }
        if (c instanceof Film) {
            detalii = detalii + "   " + ((Film) c).getDurata() + " min";
        } else {
            detalii = detalii + "   " + ((Serial) c).getNumarTotalEpisoade() + " episoade";
        }
        lblDetalii.setText(detalii);

        incarcaImagini(c);
        repaint();
    }

    // cauta intai in folderul "bannere" o imagine lata cu acelasi nume ca posterul
    private void incarcaImagini(Continut c) {
        fundal = null;
        poster = null;
        File filePoster = new File(c.getPoster());
        File fileBanner = new File("bannere", filePoster.getName());
        if (fileBanner.isFile()) {
            fundal = new ImageIcon(fileBanner.getPath()).getImage();
        } else if (filePoster.isFile()) {
            poster = new ImageIcon(filePoster.getPath()).getImage();
            fundal = poster;
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (fundal == null) {
            return;
        }
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);

        int w = getWidth();
        int h = getHeight();
        int start = w / 3;            // imaginea ocupa doua treimi, in dreapta
        int latime = w - start;

        // marim imaginea cat sa acopere toata zona
        double scara = Math.max((double) latime / fundal.getWidth(null), (double) h / fundal.getHeight(null));
        int latimeNoua = (int) (fundal.getWidth(null) * scara);
        int inaltimeNoua = (int) (fundal.getHeight(null) * scara);
        g2.drawImage(fundal, w - latimeNoua, (h - inaltimeNoua) / 3, latimeNoua, inaltimeNoua, null);

        Color negru = getBackground();
        Color transparent = new Color(negru.getRed(), negru.getGreen(), negru.getBlue(), 0);

        // fara imagine speciala: intunecam fundalul si punem posterul clar deasupra
        if (poster != null) {
            g2.setColor(new Color(negru.getRed(), negru.getGreen(), negru.getBlue(), 170));
            g2.fillRect(0, 0, w, h);
            int inaltimePoster = h - 50;
            int latimePoster = inaltimePoster * poster.getWidth(null) / poster.getHeight(null);
            g2.drawImage(poster, w - latimePoster - 60, 25, latimePoster, inaltimePoster, null);
        }

        // imaginea se pierde in negru spre stanga si spre jos
        g2.setPaint(new GradientPaint(start, 0, negru, start + latime / 2f, 0, transparent));
        g2.fillRect(0, 0, w, h);
        g2.setPaint(new GradientPaint(0, h - 80, transparent, 0, h, negru));
        g2.fillRect(0, h - 80, w, 80);
        g2.dispose();
    }

    public JButton getBtnVizioneaza() {
        return btnVizioneaza;
    }

    public JButton getBtnWatchlist() {
        return btnWatchlist;
    }

    public JButton getBtnRecenzie() {
        return btnRecenzie;
    }
}