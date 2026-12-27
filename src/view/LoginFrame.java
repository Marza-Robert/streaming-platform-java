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
        setSize(480, 420);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel lblNume = new JLabel("STREAMHUB", SwingConstants.CENTER);
        lblNume.setForeground(Tema.ACCENT);
        lblNume.setFont(lblNume.getFont().deriveFont(Font.BOLD, 38f));
        JLabel lblIntrebare = new JLabel("Cine se uita?", SwingConstants.CENTER);
        lblIntrebare.setFont(lblIntrebare.getFont().deriveFont(18f));

        btnIntra.setBackground(Tema.ACCENT);
        btnIntra.setForeground(Color.WHITE);

        // toate unul sub altul, cu aceeasi latime
        JPanel panou = new JPanel(new GridLayout(6, 1, 0, 10));
        panou.setBorder(BorderFactory.createEmptyBorder(25, 90, 35, 90));
        panou.add(lblNume);
        panou.add(lblIntrebare);
        panou.add(cmbUtilizatori);
        panou.add(btnIntra);
        panou.add(btnContNou);
        panou.add(btnAdmin);
        add(panou);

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