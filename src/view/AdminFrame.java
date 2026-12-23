package view;

import controller.CatalogController;
import exception.DateInvalideException;
import model.Continut;
import model.Serial;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class AdminFrame extends JFrame {
    private CatalogController controller;

    private JTextField txtTitlu = new JTextField(15);
    private JTextField txtAn = new JTextField(5);
    private JComboBox<String> cmbTip = new JComboBox<>(new String[]{"Toate", "Film", "Serial"});
    private JButton btnCauta = new JButton("Cauta");
    private JButton btnAdauga = new JButton("Adauga");
    private JButton btnModifica = new JButton("Modifica");
    private JButton btnEpisoade = new JButton("Episoade");
    private JButton btnSterge = new JButton("Sterge");
    private JButton btnStatistici = new JButton("Statistici");

    private DefaultTableModel modelTabel;
    private JTable tabel;

    public AdminFrame(CatalogController controller) {
        this.controller = controller;

        setTitle("StreamHub - Admin");
        setSize(900, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        add(creeazaPanouCautare(), BorderLayout.NORTH);
        add(creeazaTabel(), BorderLayout.CENTER);
        add(creeazaPanouButoane(), BorderLayout.SOUTH);

        btnCauta.addActionListener(e -> cauta());
        btnAdauga.addActionListener(e -> adauga());
        btnModifica.addActionListener(e -> modifica());
        btnEpisoade.addActionListener(e -> deschideEpisoade());
        btnSterge.addActionListener(e -> sterge());
        btnStatistici.addActionListener(e -> deschideStatistici());

        afiseaza(controller.getCatalog());
    }

    private JPanel creeazaPanouCautare() {
        JPanel panou = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panou.add(new JLabel("Titlu:"));
        panou.add(txtTitlu);
        panou.add(new JLabel("An:"));
        panou.add(txtAn);
        panou.add(new JLabel("Tip:"));
        panou.add(cmbTip);
        panou.add(btnCauta);
        return panou;
    }

    private JScrollPane creeazaTabel() {
        String[] coloane = {"ID", "Titlu", "Tip", "Gen", "An", "Abonament"};
        modelTabel = new DefaultTableModel(coloane, 0) {
            @Override
            public boolean isCellEditable(int rand, int coloana) {
                return false;   // nu se scrie direct in tabel
            }
        };
        tabel = new JTable(modelTabel);
        tabel.setRowHeight(28);
        tabel.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        return new JScrollPane(tabel);
    }

    private JPanel creeazaPanouButoane() {
        JPanel panou = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panou.add(btnAdauga);
        panou.add(btnModifica);
        panou.add(btnEpisoade);
        panou.add(btnSterge);
        panou.add(btnStatistici);
        return panou;
    }

    // goleste tabelul si pune cate un rand pentru fiecare titlu
    private void afiseaza(List<Continut> lista) {
        modelTabel.setRowCount(0);
        for (Continut c : lista) {
            String abonament = "Basic";
            if (c.isDoarPremium()) {
                abonament = "Premium";
            }
            modelTabel.addRow(new Object[]{c.getId(), c.getTitlu(), c.getTip(),
                    c.getGen(), c.getAn(), abonament});
        }
    }

    private void cauta() {
        try {
            String tip = (String) cmbTip.getSelectedItem();
            afiseaza(controller.cauta(txtTitlu.getText(), txtAn.getText(), tip));
        } catch (DateInvalideException e) {
            arataEroare(e.getMessage());
        }
    }

    private void adauga() {
        FormularContinutDialog formular = new FormularContinutDialog(this, controller, null);
        formular.setVisible(true);   // asteapta pana se inchide formularul
        cauta();   // reincarca tabelul
    }

    private void modifica() {
        int rand = tabel.getSelectedRow();
        if (rand == -1) {
            arataEroare("Selecteaza un titlu din tabel");
            return;
        }
        int id = (int) modelTabel.getValueAt(rand, 0);
        try {
            Continut c = controller.gaseste(id);
            FormularContinutDialog formular = new FormularContinutDialog(this, controller, c);
            formular.setVisible(true);
            cauta();
        } catch (DateInvalideException e) {
            arataEroare(e.getMessage());
        }
    }

    private void deschideEpisoade() {
        int rand = tabel.getSelectedRow();
        if (rand == -1) {
            arataEroare("Selecteaza un serial din tabel");
            return;
        }
        int id = (int) modelTabel.getValueAt(rand, 0);
        try {
            Continut c = controller.gaseste(id);
            if (!(c instanceof Serial)) {
                arataEroare("Doar serialele au episoade");
                return;
            }
            EpisoadeDialog fereastra = new EpisoadeDialog(this, controller, (Serial) c);
            fereastra.setVisible(true);
        } catch (DateInvalideException e) {
            arataEroare(e.getMessage());
        }
    }

    private void deschideStatistici() {
        StatisticiDialog fereastra = new StatisticiDialog(this, controller);
        fereastra.setVisible(true);
    }

    private void sterge() {
        int rand = tabel.getSelectedRow();
        if (rand == -1) {
            arataEroare("Selecteaza un titlu din tabel");
            return;
        }
        int id = (int) modelTabel.getValueAt(rand, 0);
        String titlu = (String) modelTabel.getValueAt(rand, 1);

        int raspuns = JOptionPane.showConfirmDialog(this, "Stergi " + titlu + "?",
                "Confirmare", JOptionPane.YES_NO_OPTION);
        if (raspuns != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            controller.sterge(id);
            cauta();   // reincarca tabelul
        } catch (DateInvalideException e) {
            arataEroare(e.getMessage());
        }
    }

    private void arataEroare(String mesaj) {
        JOptionPane.showMessageDialog(this, mesaj, "Eroare", JOptionPane.ERROR_MESSAGE);
    }
}