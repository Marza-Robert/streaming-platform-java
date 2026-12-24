package view;
import controller.CatalogController;
import controller.UtilizatorController;
import model.Utilizator;

import javax.swing.*;
import java.awt.*;
public class UtilizatorFrame extends JFrame{
    private Utilizator utilizator;                      // cine a intrat in cont
    private UtilizatorController utilizatorController;
    private CatalogController catalogController;

    public UtilizatorFrame(Utilizator utilizator, UtilizatorController utilizatorController, CatalogController catalogController) {
        this.utilizator = utilizator;
        this.utilizatorController = utilizatorController;
        this.catalogController = catalogController;
        setTitle("StreamHub - " + utilizator.getUsername());
        setSize(1100, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
