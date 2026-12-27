package view;

import controller.CatalogController;
import controller.UtilizatorController;
import exception.ContinutIndisponibilException;
import exception.DateInvalideException;
import exception.NotaInvalidaException;
import model.*;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class UtilizatorFrame extends JFrame{
    private Utilizator utilizator;
    private UtilizatorController utilizatorController;
    private CatalogController catalogController;
    private JTabbedPane taburi = new JTabbedPane();
    private CatalogPanel catalogPanel;
    private JButton btnVizioneaza = new JButton("Vizioneaza");
    private JButton btnRecenzie = new JButton("Scrie recenzie");
    private JButton btnWatchlist = new JButton("Adauga in watchlist");
    private DefaultListModel<Continut> modelWatchlist = new DefaultListModel<>();
    private JList<Continut> listaWatchlist = new JList<>(modelWatchlist);
    private JButton btnScoate = new JButton("Scoate din watchlist");
    private DefaultListModel<Continut> modelRecomandari = new DefaultListModel<>();
    private JList<Continut> listaRecomandari = new JList<>(modelRecomandari);
    private DefaultListModel<String> modelIstoric = new DefaultListModel<>();
    private JList<String> listaIstoric = new JList<>(modelIstoric);
    private JTextArea txtDetalii = new JTextArea();
    private StatisticiPanel statisticiPanel;
    private JButton btnIesire = new JButton("Iesire din cont");

    public UtilizatorFrame(Utilizator utilizator, UtilizatorController utilizatorController, CatalogController catalogController) {
        this.utilizator = utilizator;
        this.utilizatorController = utilizatorController;
        this.catalogController = catalogController;
        setTitle("StreamHub - " + utilizator.getUsername());
        setSize(1200, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        catalogPanel = new CatalogPanel(catalogController);
        taburi.addTab("Catalog", catalogPanel);
        JPanel tabWatchlist = new JPanel(new BorderLayout());
        tabWatchlist.add(new JScrollPane(listaWatchlist), BorderLayout.CENTER);
        tabWatchlist.add(btnScoate, BorderLayout.SOUTH);
        taburi.addTab("Watchlist", tabWatchlist);
        taburi.addTab("Recomandari", new JScrollPane(listaRecomandari));
        taburi.addTab("Istoric", new JScrollPane(listaIstoric));
        statisticiPanel = new StatisticiPanel(utilizatorController, utilizator);
        taburi.addTab("Statistici", statisticiPanel);
        add(taburi, BorderLayout.CENTER);
        JPanel jos = new JPanel(new FlowLayout());
        jos.add(btnVizioneaza);
        jos.add(btnRecenzie);
        jos.add(btnWatchlist);
        jos.add(btnIesire);
        btnIesire.addActionListener(e -> iesire());
        add(jos, BorderLayout.SOUTH);
        txtDetalii.setEditable(false);
        txtDetalii.setLineWrap(true);
        txtDetalii.setWrapStyleWord(true);
        JScrollPane dreapta = new JScrollPane(txtDetalii);
        dreapta.setPreferredSize(new Dimension(280, 0));
        dreapta.setBorder(BorderFactory.createTitledBorder("Detalii"));
        add(dreapta, BorderLayout.EAST);

        catalogPanel.setLaSelectare(() -> afiseazaDetalii(catalogPanel.getSelectat()));
        afiseazaDetalii(null);

        btnWatchlist.addActionListener(e -> adaugaInWatchlist());
        btnVizioneaza.addActionListener(e -> vizioneaza());
        btnRecenzie.addActionListener(e -> scrieRecenzie());
        btnScoate.addActionListener(e -> scoateDinWatchlist());
        reincarca();
    }

    private void adaugaInWatchlist() {
        Continut c = catalogPanel.getSelectat();
        if (c == null) {
            JOptionPane.showMessageDialog(this, "Alege un titlu din catalog.");
            return;
        }
        utilizatorController.adaugaInWatchlist(utilizator, c);
        reincarca();
        JOptionPane.showMessageDialog(this, c.getTitlu() + " este in watchlist.");
    }

    private Vizionabil alegeCeSeReda(Continut c) {
        if (c instanceof Film) {
            return (Film) c;
        }

        Serial s = (Serial) c;
        List<Episod> episoade = new ArrayList<>();
        for (Sezon sezon : s.getSezoane()) {
            episoade.addAll(sezon.getEpisoade());
        }
        if (episoade.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Serialul nu are episoade.");
            return null;
        }
        return (Episod) JOptionPane.showInputDialog(this, "Alege episodul:", s.getTitlu(),
                JOptionPane.PLAIN_MESSAGE, null, episoade.toArray(), episoade.get(0));
    }

    private void vizioneaza() {
        Continut c = catalogPanel.getSelectat();
        if (c == null) {
            JOptionPane.showMessageDialog(this, "Alege un titlu din catalog.");
            return;
        }
        Vizionabil v = alegeCeSeReda(c);
        if (v == null) {
            return;
        }
        try {
            utilizatorController.vizioneaza(utilizator, c, v);
            reincarca();
            JOptionPane.showMessageDialog(this, v.reda());
        } catch (ContinutIndisponibilException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Eroare", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void scrieRecenzie() {
        Continut c = catalogPanel.getSelectat();
        if (c == null) {
            JOptionPane.showMessageDialog(this, "Alege un titlu din catalog.");
            return;
        }

        JTextField txtNota = new JTextField();
        JTextField txtComentariu = new JTextField();
        Object[] campuri = {"Nota (1-10):", txtNota, "Comentariu:", txtComentariu};
        int raspuns = JOptionPane.showConfirmDialog(this, campuri, c.getTitlu(),
                JOptionPane.OK_CANCEL_OPTION);
        if (raspuns != JOptionPane.OK_OPTION) {
            return;
        }

        try {
            int nota = Integer.parseInt(txtNota.getText().trim());
            utilizatorController.scrieRecenzie(utilizator, c, nota, txtComentariu.getText());
            reincarca();
            JOptionPane.showMessageDialog(this, "Recenzia a fost salvata.");
            catalogPanel.cauta();
            afiseazaDetalii(c);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Nota trebuie sa fie un numar.", "Eroare",
                    JOptionPane.ERROR_MESSAGE);
        }catch (NotaInvalidaException | DateInvalideException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Eroare", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void reincarca() {
        modelWatchlist.clear();
        for (Continut c : utilizator.getWatchlist()) {
            modelWatchlist.addElement(c);
        }

        modelRecomandari.clear();
        for (Continut c : utilizatorController.getRecomandari(utilizator)) {
            modelRecomandari.addElement(c);
        }

        modelIstoric.clear();
        for (Vizionare v : utilizator.getIstoric()) {
            String rand = v.getData() + " - " + v.getContinut().getTitlu();
            if (v.getRedat() instanceof Episod) {
                rand = rand + ", " + v.getRedat();
            }
            modelIstoric.addElement(rand);
        }

        statisticiPanel.reincarca();
    }

    private void scoateDinWatchlist() {
        Continut c = listaWatchlist.getSelectedValue();
        if (c == null) {
            JOptionPane.showMessageDialog(this, "Alege un titlu din lista.");
            return;
        }
        utilizatorController.scoateDinWatchlist(utilizator, c);
        reincarca();
    }
    private void afiseazaDetalii(Continut c) {
        if (c == null) {
            txtDetalii.setText("Alege un titlu din catalog.");
            return;
        }

        String text = c.descriere() + "\n\n" + c.getDescriereScurta();
        if (c.isDoarPremium()) {
            text = text + "\n\nDoar pentru abonamentul Premium.";
        }

        if (c.getRecenzii().isEmpty()) {
            text = text + "\n\nNu are recenzii inca.";
        } else {
            text = text + "\n\nNota medie: " + String.format("%.1f", c.getNotaMedie()) + "\n\nRecenzii:";
            for (Recenzie r : c.getRecenzii()) {
                text = text + "\n\n" + r.getUtilizator() + " - " + r.getNota() + "/10\n" + r.getComentariu();
            }
        }

        txtDetalii.setText(text);
        txtDetalii.setCaretPosition(0);
    }
    private void iesire() {
        LoginFrame login = new LoginFrame(utilizatorController, catalogController);
        login.setVisible(true);
        dispose();
    }
}