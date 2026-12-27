package view;

import controller.UtilizatorController;
import model.Utilizator;

import javax.swing.*;
import java.awt.*;

// pagina cu statisticile utilizatorului
public class StatisticiPanel extends JPanel {
    private UtilizatorController controller;
    private Utilizator utilizator;

    private JLabel lblTimp = new JLabel();
    private JLabel lblVizionari = new JLabel();
    private JLabel lblGen = new JLabel();
    private JLabel lblRecenzii = new JLabel();

    public StatisticiPanel(UtilizatorController controller, Utilizator utilizator) {
        this.controller = controller;
        this.utilizator = utilizator;

        JPanel panou = new JPanel(new GridLayout(2, 2, 20, 20));
        panou.add(creeazaCasuta("Timp de vizionare", lblTimp));
        panou.add(creeazaCasuta("Vizionari", lblVizionari));
        panou.add(creeazaCasuta("Gen preferat", lblGen));
        panou.add(creeazaCasuta("Recenzii scrise", lblRecenzii));

        setLayout(new FlowLayout(FlowLayout.LEFT, 25, 25));
        add(panou);
        reincarca();
    }

    // o casuta cu titlu mic sus si valoarea mare dedesubt
    private JPanel creeazaCasuta(String titlu, JLabel lblValoare) {
        JLabel lblTitlu = new JLabel(titlu);
        lblTitlu.setForeground(Tema.TEXT_GRI);
        lblValoare.setFont(lblValoare.getFont().deriveFont(Font.BOLD, 26f));

        JPanel casuta = new JPanel(new GridLayout(2, 1, 0, 5));
        casuta.setBackground(Tema.CASUTA);
        casuta.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));
        casuta.setPreferredSize(new Dimension(330, 120));
        casuta.add(lblTitlu);
        casuta.add(lblValoare);
        return casuta;
    }

    // se apeleaza dupa fiecare vizionare sau recenzie
    public void reincarca() {
        int minute = controller.minuteVizionate(utilizator);
        lblTimp.setText(minute / 60 + " h " + minute % 60 + " min");
        lblVizionari.setText("" + utilizator.getIstoric().size());
        lblRecenzii.setText("" + utilizator.getRecenzii().size());

        String gen = controller.genPreferat(utilizator);
        if (gen == null) {
            gen = "-";
        }
        lblGen.setText(gen);
    }
}