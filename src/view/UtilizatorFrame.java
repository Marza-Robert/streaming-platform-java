package view;

import controller.CatalogController;
import controller.UtilizatorController;
import exception.ContinutIndisponibilException;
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

    public UtilizatorFrame(Utilizator utilizator, UtilizatorController utilizatorController, CatalogController catalogController) {
        this.utilizator = utilizator;
        this.utilizatorController = utilizatorController;
        this.catalogController = catalogController;
        setTitle("StreamHub - " + utilizator.getUsername());
        setSize(1100, 700);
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
        add(taburi, BorderLayout.CENTER);
        JPanel jos = new JPanel(new FlowLayout());
        jos.add(btnVizioneaza);
        jos.add(btnRecenzie);
        jos.add(btnWatchlist);
        add(jos, BorderLayout.SOUTH);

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
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Nota trebuie sa fie un numar.", "Eroare",
                    JOptionPane.ERROR_MESSAGE);
        } catch (NotaInvalidaException e) {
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
}