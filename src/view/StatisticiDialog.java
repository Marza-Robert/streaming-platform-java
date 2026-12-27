package view;

import controller.CatalogController;
import model.Continut;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.Map;

public class StatisticiDialog extends JDialog {
    private CatalogController controller;

    public StatisticiDialog(JFrame parinte, CatalogController controller) {
        super(parinte, true);
        this.controller = controller;

        setTitle("Statistici");
        setLayout(new GridLayout(1, 3, 10, 10));   // trei tabele, unul langa altul
        add(creeazaTop());
        add(creeazaVizionate());
        add(creeazaGenuri());

        setSize(1100, 400);
        setLocationRelativeTo(parinte);
    }

    private JPanel creeazaTop() {
        String[] coloane = {"Loc", "Titlu", "Nota", "Recenzii"};
        DefaultTableModel model = new DefaultTableModel(coloane, 0);
        int loc = 1;
        for (Continut c : controller.topDupaNota()) {
            String nota = String.format("%.1f", c.getNotaMedie());
            model.addRow(new Object[]{loc, c.getTitlu(), nota, c.getRecenzii().size()});
            loc++;
        }
        return creeazaPanou("Top dupa nota", model);
    }

    private JPanel creeazaVizionate() {
        String[] coloane = {"Loc", "Titlu", "Vizionari"};
        DefaultTableModel model = new DefaultTableModel(coloane, 0);
        int loc = 1;
        for (Continut c : controller.celeMaiVizionate()) {
            model.addRow(new Object[]{loc, c.getTitlu(), controller.numarVizionari(c)});
            loc++;
        }
        return creeazaPanou("Cele mai vizionate", model);
    }

    private JPanel creeazaGenuri() {
        String[] coloane = {"Gen", "Numar titluri"};
        DefaultTableModel model = new DefaultTableModel(coloane, 0);
        Map<String, Integer> genuri = controller.titluriPeGen();
        for (String gen : genuri.keySet()) {
            model.addRow(new Object[]{gen, genuri.get(gen)});
        }
        return creeazaPanou("Titluri pe gen", model);
    }

    // un tabel cu titlu deasupra
    private JPanel creeazaPanou(String titlu, DefaultTableModel model) {
        JTable tabel = new JTable(model);
        tabel.setRowHeight(28);
        tabel.setEnabled(false);   // doar se citeste

        JPanel panou = new JPanel(new BorderLayout());
        panou.setBorder(BorderFactory.createTitledBorder(titlu));
        panou.add(new JScrollPane(tabel), BorderLayout.CENTER);
        return panou;
    }
}