package view;

import model.Continut;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

// o grila de carduri din care poti alege un titlu (folosita la Watchlist)
public class GrilaPanel extends JPanel {
    private JPanel grila = new JPanel(new GridLayout(0, 6, 10, 10));   // 6 carduri pe rand
    private CardContinut cardSelectat;   // null = nu e ales nimic

    public GrilaPanel() {
        JPanel mijloc = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 10));
        mijloc.add(grila);
        JScrollPane scroll = new JScrollPane(mijloc);
        scroll.getVerticalScrollBar().setUnitIncrement(20);

        setLayout(new BorderLayout());
        add(scroll, BorderLayout.CENTER);
    }

    public void afiseaza(List<Continut> lista) {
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
        if (lista.isEmpty()) {
            grila.add(new JLabel("Nu ai niciun titlu aici."));
        }
        grila.revalidate();
        grila.repaint();
    }

    private void selecteaza(CardContinut card) {
        if (cardSelectat != null) {
            cardSelectat.seteazaSelectat(false);
        }
        cardSelectat = card;
        cardSelectat.seteazaSelectat(true);
    }

    public Continut getSelectat() {
        if (cardSelectat == null) {
            return null;
        }
        return cardSelectat.getContinut();
    }
}