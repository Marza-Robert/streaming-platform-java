package view;

import controller.UtilizatorController;
import model.Utilizator;

import javax.swing.*;
import java.awt.*;

// tab-ul cu statisticile utilizatorului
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

        JPanel panou = new JPanel(new GridLayout(4, 2, 30, 20));
        panou.add(new JLabel("Timp de vizionare:"));
        panou.add(lblTimp);
        panou.add(new JLabel("Numar de vizionari:"));
        panou.add(lblVizionari);
        panou.add(new JLabel("Gen preferat:"));
        panou.add(lblGen);
        panou.add(new JLabel("Recenzii scrise:"));
        panou.add(lblRecenzii);

        setLayout(new FlowLayout(FlowLayout.LEFT, 30, 30));
        add(panou);
        reincarca();
    }

    // se apeleaza dupa fiecare vizionare sau recenzie
    public void reincarca() {
        int minute = controller.minuteVizionate(utilizator);
        lblTimp.setText(minute / 60 + " ore si " + minute % 60 + " minute");
        lblVizionari.setText("" + utilizator.getIstoric().size());
        lblRecenzii.setText("" + utilizator.getRecenzii().size());

        String gen = controller.genPreferat(utilizator);
        if (gen == null) {
            gen = "inca nu ai vizionat nimic";
        }
        lblGen.setText(gen);
    }
}