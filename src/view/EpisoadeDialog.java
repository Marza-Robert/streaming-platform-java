package view;

import controller.CatalogController;
import exception.DateInvalideException;
import model.Episod;
import model.Serial;
import model.Sezon;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class EpisoadeDialog extends JDialog {
    private CatalogController controller;
    private Serial serial;

    private JTextField txtSezon = new JTextField(4);
    private JTextField txtTitlu = new JTextField(15);
    private JTextField txtDurata = new JTextField(4);
    private JButton btnAdauga = new JButton("Adauga");
    private JButton btnSterge = new JButton("Sterge episodul ales");

    private DefaultTableModel modelTabel;
    private JTable tabel;

    public EpisoadeDialog(JFrame parinte, CatalogController controller, Serial serial) {
        super(parinte, true);   // true = blocheaza fereastra din spate
        this.controller = controller;
        this.serial = serial;

        setTitle("Episoade - " + serial.getTitlu());
        add(creeazaPanouAdaugare(), BorderLayout.NORTH);
        add(creeazaTabel(), BorderLayout.CENTER);
        add(creeazaPanouStergere(), BorderLayout.SOUTH);

        btnAdauga.addActionListener(e -> adauga());
        btnSterge.addActionListener(e -> sterge());

        afiseaza();
        setSize(650, 400);
        setLocationRelativeTo(parinte);
    }

    private JPanel creeazaPanouAdaugare() {
        JPanel panou = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panou.add(new JLabel("Sezon:"));
        panou.add(txtSezon);
        panou.add(new JLabel("Titlu episod:"));
        panou.add(txtTitlu);
        panou.add(new JLabel("Durata:"));
        panou.add(txtDurata);
        panou.add(btnAdauga);
        return panou;
    }

    private JScrollPane creeazaTabel() {
        String[] coloane = {"Sezon", "Episod", "Titlu", "Durata (min)"};
        modelTabel = new DefaultTableModel(coloane, 0) {
            @Override
            public boolean isCellEditable(int rand, int coloana) {
                return false;
            }
        };
        tabel = new JTable(modelTabel);
        tabel.setRowHeight(28);
        tabel.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        return new JScrollPane(tabel);
    }

    private JPanel creeazaPanouStergere() {
        JPanel panou = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panou.add(btnSterge);
        return panou;
    }

    // cate un rand pentru fiecare episod din fiecare sezon
    private void afiseaza() {
        modelTabel.setRowCount(0);
        for (Sezon s : serial.getSezoane()) {
            for (Episod e : s.getEpisoade()) {
                modelTabel.addRow(new Object[]{s.getNumar(), e.getNumar(), e.getTitlu(), e.getDurata()});
            }
        }
    }

    private void adauga() {
        try {
            controller.adaugaEpisod(serial, txtSezon.getText(), txtTitlu.getText(), txtDurata.getText());
            txtTitlu.setText("");
            txtDurata.setText("");
            afiseaza();
        } catch (DateInvalideException e) {
            arataEroare(e.getMessage());
        }
    }

    private void sterge() {
        int rand = tabel.getSelectedRow();
        if (rand == -1) {
            arataEroare("Selecteaza un episod din tabel");
            return;
        }
        int numarSezon = (int) modelTabel.getValueAt(rand, 0);
        int numarEpisod = (int) modelTabel.getValueAt(rand, 1);

        Sezon sezon = serial.gasesteSezon(numarSezon);
        Episod deSters = null;
        for (Episod e : sezon.getEpisoade()) {
            if (e.getNumar() == numarEpisod) {
                deSters = e;
            }
        }
        controller.stergeEpisod(serial, sezon, deSters);
        afiseaza();
    }

    private void arataEroare(String mesaj) {
        JOptionPane.showMessageDialog(this, mesaj, "Eroare", JOptionPane.ERROR_MESSAGE);
    }
}