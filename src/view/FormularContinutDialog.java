package view;

import controller.CatalogController;
import exception.DateInvalideException;
import model.Actor;
import model.Continut;
import model.Film;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

public class FormularContinutDialog extends JDialog {
    private CatalogController controller;
    private Continut deModificat;   // null = adaugam un titlu nou

    private JComboBox<String> cmbTip = new JComboBox<>(new String[]{"Film", "Serial"});
    private JTextField txtTitlu = new JTextField(20);
    private JTextField txtAn = new JTextField();
    private JTextField txtGen = new JTextField();
    private JTextField txtDescriere = new JTextField();
    private JTextField txtDurata = new JTextField();
    private JTextField txtRegizor = new JTextField();
    private JTextField txtActori = new JTextField();
    private JTextField txtPoster = new JTextField();
    private JCheckBox chkPremium = new JCheckBox("Doar Premium");
    private JButton btnPoster = new JButton("Alege poster");
    private JButton btnSalveaza = new JButton("Salveaza");
    private JButton btnRenunta = new JButton("Renunta");

    public FormularContinutDialog(JFrame parinte, CatalogController controller, Continut deModificat) {
        super(parinte, true);   // true = blocheaza fereastra din spate
        this.controller = controller;
        this.deModificat = deModificat;

        txtPoster.setEditable(false);   // se completeaza doar din buton
        add(creeazaCampuri(), BorderLayout.CENTER);
        add(creeazaButoane(), BorderLayout.SOUTH);

        cmbTip.addActionListener(e -> schimbaTip());
        btnPoster.addActionListener(e -> alegePoster());
        btnSalveaza.addActionListener(e -> salveaza());
        btnRenunta.addActionListener(e -> dispose());

        if (deModificat == null) {
            setTitle("Adauga titlu");
        } else {
            setTitle("Modifica titlu");
            completeazaCampuri();
        }

        pack();
        setLocationRelativeTo(parinte);
    }

    private JPanel creeazaCampuri() {
        JPanel panou = new JPanel(new GridLayout(0, 2, 8, 8));
        panou.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        panou.add(new JLabel("Tip:"));
        panou.add(cmbTip);
        panou.add(new JLabel("Titlu:"));
        panou.add(txtTitlu);
        panou.add(new JLabel("An:"));
        panou.add(txtAn);
        panou.add(new JLabel("Gen:"));
        panou.add(txtGen);
        panou.add(new JLabel("Descriere:"));
        panou.add(txtDescriere);
        panou.add(new JLabel("Durata (minute):"));
        panou.add(txtDurata);
        panou.add(new JLabel("Regizor:"));
        panou.add(txtRegizor);
        panou.add(new JLabel("Actori (cu virgula intre ei):"));
        panou.add(txtActori);
        panou.add(btnPoster);
        panou.add(txtPoster);
        panou.add(new JLabel("Abonament:"));
        panou.add(chkPremium);
        return panou;
    }

    private JPanel creeazaButoane() {
        JPanel panou = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panou.add(btnRenunta);
        panou.add(btnSalveaza);
        return panou;
    }

    // la modificare punem in campuri datele pe care titlul le are deja
    private void completeazaCampuri() {
        cmbTip.setSelectedItem(deModificat.getTip());
        cmbTip.setEnabled(false);   // un film nu poate deveni serial
        txtTitlu.setText(deModificat.getTitlu());
        txtAn.setText("" + deModificat.getAn());
        txtGen.setText(deModificat.getGen().getNume());
        txtDescriere.setText(deModificat.getDescriereScurta());
        txtPoster.setText(deModificat.getPoster());
        chkPremium.setSelected(deModificat.isDoarPremium());
        if (deModificat instanceof Film) {
            Film f = (Film) deModificat;
            txtDurata.setText("" + f.getDurata());
            txtRegizor.setText(f.getRegizor().getNume());
            String actori = "";
            for (Actor a : f.getActori()) {
                if (!actori.isEmpty()) {
                    actori = actori + ", ";
                }
                actori = actori + a.getNume();
            }
            txtActori.setText(actori);
        }
    }

    // serialul nu are durata, regizor si actori
    private void schimbaTip() {
        boolean esteFilm = cmbTip.getSelectedItem().equals("Film");
        txtDurata.setEnabled(esteFilm);
        txtRegizor.setEnabled(esteFilm);
        txtActori.setEnabled(esteFilm);
    }

    // copiaza imaginea aleasa in folderul "postere" din proiect
    private void alegePoster() {
        JFileChooser fereastra = new JFileChooser();
        if (fereastra.showOpenDialog(this) != JFileChooser.APPROVE_OPTION) {
            return;
        }
        File ales = fereastra.getSelectedFile();
        File folder = new File("postere");
        folder.mkdir();
        File copie = new File(folder, ales.getName());
        try {
            if (!copie.exists()) {
                Files.copy(ales.toPath(), copie.toPath());
            }
            txtPoster.setText("postere/" + ales.getName());
        } catch (IOException e) {
            arataEroare("Nu am putut copia posterul");
        }
    }

    private void salveaza() {
        String titlu = txtTitlu.getText();
        String an = txtAn.getText();
        String gen = txtGen.getText();
        String descriere = txtDescriere.getText();
        String poster = txtPoster.getText();
        boolean premium = chkPremium.isSelected();
        String durata = txtDurata.getText();
        String regizor = txtRegizor.getText();
        String actori = txtActori.getText();
        boolean esteFilm = cmbTip.getSelectedItem().equals("Film");

        try {
            if (deModificat == null && esteFilm) {
                controller.adaugaFilm(titlu, an, gen, descriere, poster, premium,
                        durata, regizor, actori);
            } else if (deModificat == null) {
                controller.adaugaSerial(titlu, an, gen, descriere, poster, premium);
            } else if (esteFilm) {
                controller.modificaFilm(deModificat.getId(), titlu, an, gen, descriere, poster,
                        premium, durata, regizor, actori);
            } else {
                controller.modificaSerial(deModificat.getId(), titlu, an, gen, descriere, poster, premium);
            }
            dispose();   // inchide formularul doar daca datele au fost bune
        } catch (DateInvalideException e) {
            arataEroare(e.getMessage());
        }
    }

    private void arataEroare(String mesaj) {
        JOptionPane.showMessageDialog(this, mesaj, "Eroare", JOptionPane.ERROR_MESSAGE);
    }
}