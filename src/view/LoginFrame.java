package view;

import controller.CatalogController;
import controller.UtilizatorController;
import model.Utilizator;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;


public class LoginFrame extends JFrame{
    private UtilizatorController utilizatorController;
    private CatalogController catalogController;

    private JComboBox<Utilizator> cmbUtilizatori=new JComboBox<>();
    private JButton btnIntra=new JButton("Intra");
    private JButton btnContNou=new JButton("Cont Nou");
    private JButton btnAdmin=new JButton("Admin");

    public LoginFrame(UtilizatorController utilizatorController,CatalogController catalogController){
        this.utilizatorController = utilizatorController;
        this.catalogController = catalogController;

        setTitle("StreamHub - Login");
        setSize(400,200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel sus=new JPanel(new FlowLayout());
        sus.add(new JLabel("Utilizator:"));
        sus.add(cmbUtilizatori);

        JPanel jos=new JPanel(new FlowLayout());
        jos.add(btnIntra);
        jos.add(btnContNou);
        jos.add(btnAdmin);

        add(sus,BorderLayout.CENTER);
        add(jos,BorderLayout.SOUTH);

        incarcaUtilizatori();
        btnAdmin.addActionListener(e -> deschideAdmin());
        btnIntra.addActionListener(e -> intra());
        btnContNou.addActionListener(e -> deschideContNou());
    }
    private void deschideAdmin() {
        AdminFrame admin = new AdminFrame(catalogController);
        admin.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        admin.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
                LoginFrame.this.setVisible(true);
            }
        });
        admin.setVisible(true);
        setVisible(false);
    }
    private void intra() {
        Utilizator u = (Utilizator) cmbUtilizatori.getSelectedItem();
        if (u == null) {
            JOptionPane.showMessageDialog(this, "Alege un utilizator.");
            return;
        }
        UtilizatorFrame frame = new UtilizatorFrame(u, utilizatorController, catalogController);
        frame.setVisible(true);
        dispose();
    }
    private void deschideContNou() {
        ContNouDialog dialog = new ContNouDialog(this, utilizatorController, catalogController);
        dialog.setVisible(true);
        incarcaUtilizatori();
    }
    private void incarcaUtilizatori() {
        cmbUtilizatori.removeAllItems();
        for (Utilizator u : utilizatorController.getUtilizatori()) {
            cmbUtilizatori.addItem(u);
        }
    }

}
