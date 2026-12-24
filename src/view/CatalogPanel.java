package view;

import controller.CatalogController;
import exception.DateInvalideException;
import model.Continut;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

public class CatalogPanel extends JPanel {
    private CatalogController controller;
    private CardContinut cardSelectat;   // null = nu e ales nimic
    private Runnable laSelectare;

    private JTextField txtTitlu = new JTextField(15);
    private JTextField txtAn = new JTextField(5);
    private JComboBox<String> cmbTip = new JComboBox<>(new String[]{"Toate", "Film", "Serial"});
    private JButton btnCauta = new JButton("Cauta");
    private JPanel grila = new JPanel(new GridLayout(0, 5, 10, 10));   // 5 carduri pe rand

    public CatalogPanel(CatalogController controller) {
        this.controller = controller;
        setLayout(new BorderLayout());

        // grila sta intr-un FlowLayout ca sa nu se intinda cardurile
        JPanel mijloc = new JPanel(new FlowLayout(FlowLayout.LEFT));
        mijloc.add(grila);
        JScrollPane scroll = new JScrollPane(mijloc);
        scroll.getVerticalScrollBar().setUnitIncrement(20);

        add(creeazaPanouCautare(), BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);

        btnCauta.addActionListener(e -> cauta());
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

    // goleste grila si pune cate un card pentru fiecare titlu
    private void afiseaza(List<Continut> lista) {
        grila.removeAll();
        cardSelectat = null;
        for (Continut c : lista) {
            CardContinut card = new CardContinut(c);
            card.addMouseListener(new MouseAdapter() {
                @Override
                public void mousePressed(MouseEvent e) {
                    selecteaza(card);
                }
            });
            grila.add(card);
        }
        grila.revalidate();
        grila.repaint();
        anunta();
    }

    private void selecteaza(CardContinut card) {
        if (cardSelectat != null) {
            cardSelectat.seteazaSelectat(false);
        }
        cardSelectat = card;
        cardSelectat.seteazaSelectat(true);
        anunta();
    }

    public void cauta() {
        try {
            String tip = (String) cmbTip.getSelectedItem();
            afiseaza(controller.cauta(txtTitlu.getText(), txtAn.getText(), tip));
        } catch (DateInvalideException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Eroare", JOptionPane.ERROR_MESSAGE);
        }
    }

    // titlul ales de utilizator, sau null
    public Continut getSelectat() {
        if (cardSelectat == null) {
            return null;
        }
        return cardSelectat.getContinut();
    }
    public void setLaSelectare(Runnable laSelectare) {
        this.laSelectare = laSelectare;
    }

    private void anunta() {
        if (laSelectare != null) {
            laSelectare.run();
        }
    }
}