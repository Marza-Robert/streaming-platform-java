package view;

import controller.CatalogController;
import model.Continut;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;

// pagina principala: banner sus si randuri de carduri dedesubt
public class AcasaPanel extends JPanel {
    private CatalogController controller;
    private BannerPanel banner = new BannerPanel();
    private JPanel randuri = new JPanel();
    private CardContinut cardSelectat;
    private Continut selectat;   // titlul din banner

    public AcasaPanel(CatalogController controller) {
        this.controller = controller;
        randuri.setLayout(new BoxLayout(randuri, BoxLayout.Y_AXIS));

        JScrollPane scroll = new JScrollPane(randuri);
        scroll.getVerticalScrollBar().setUnitIncrement(20);

        setLayout(new BorderLayout());
        add(banner, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
    }

    // reface randurile, pentru ca recomandarile si notele se schimba
    public void reincarca(List<Continut> recomandate) {
        randuri.removeAll();
        cardSelectat = null;

        adaugaRand("Recomandate pentru tine", recomandate);
        adaugaRand("Top dupa nota", controller.topDupaNota());
        adaugaRand("Cele mai vizionate", controller.celeMaiVizionate());
        for (String gen : controller.titluriPeGen().keySet()) {
            List<Continut> dinGen = new ArrayList<>();
            for (Continut c : controller.getCatalog()) {
                if (c.getGen().getNume().equals(gen)) {
                    dinGen.add(c);
                }
            }
            adaugaRand(gen, dinGen);
        }
        randuri.revalidate();
        randuri.repaint();

        // la pornire, in banner apare prima recomandare
        if (selectat == null && !recomandate.isEmpty()) {
            selectat = recomandate.get(0);
        }
        if (selectat == null && !controller.getCatalog().isEmpty()) {
            selectat = controller.getCatalog().get(0);
        }
        if (selectat != null) {
            banner.afiseaza(selectat);
        }
    }

    private void adaugaRand(String titlu, List<Continut> lista) {
        if (lista.isEmpty()) {
            return;
        }
        JLabel lblTitlu = new JLabel(titlu);
        lblTitlu.setFont(lblTitlu.getFont().deriveFont(Font.BOLD, 17f));
        lblTitlu.setBorder(BorderFactory.createEmptyBorder(10, 25, 5, 0));

        JPanel carduri = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        carduri.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 0));
        for (Continut c : lista) {
            CardContinut card = new CardContinut(c);
            card.addMouseListener(new MouseAdapter() {
                @Override
                public void mousePressed(MouseEvent e) {
                    selecteaza(card);
                }
            });
            carduri.add(card);
        }

        // randul se misca doar stanga-dreapta
        JScrollPane scroll = new JScrollPane(carduri,
                JScrollPane.VERTICAL_SCROLLBAR_NEVER, JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        scroll.getHorizontalScrollBar().setUnitIncrement(30);
        // latime mica, altfel un rand lung ar intinde toata pagina
        scroll.setPreferredSize(new Dimension(600, carduri.getPreferredSize().height + 12));
        // rotita mouse-ului misca toata pagina, nu randul
        scroll.setWheelScrollingEnabled(false);
        scroll.addMouseWheelListener(e ->
                randuri.dispatchEvent(SwingUtilities.convertMouseEvent(scroll, e, randuri)));

        JPanel rand = new JPanel(new BorderLayout());
        rand.add(lblTitlu, BorderLayout.NORTH);
        rand.add(scroll, BorderLayout.CENTER);
        randuri.add(rand);
    }

    private void selecteaza(CardContinut card) {
        if (cardSelectat != null) {
            cardSelectat.seteazaSelectat(false);
        }
        cardSelectat = card;
        cardSelectat.seteazaSelectat(true);
        selectat = card.getContinut();
        banner.afiseaza(selectat);
    }

    public Continut getSelectat() {
        return selectat;
    }

    public BannerPanel getBanner() {
        return banner;
    }
}