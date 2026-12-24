package view;

import controller.CatalogController;
import controller.UtilizatorController;
import exception.DateInvalideException;
import model.Gen;
import model.TipAbonament;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class ContNouDialog extends JDialog {
    private UtilizatorController utilizatorController;

    private JTextField txtUsername = new JTextField(15);
    private JComboBox<TipAbonament> cmbTip = new JComboBox<>(TipAbonament.values());
    private List<JCheckBox> bifeGenuri = new ArrayList<>();
    private JButton btnCreeaza = new JButton("Creeaza cont");

    public ContNouDialog(JFrame parinte, UtilizatorController utilizatorController,
                         CatalogController catalogController) {
        super(parinte, true);
        this.utilizatorController = utilizatorController;
        setTitle("Cont nou");

        JPanel date = new JPanel(new GridLayout(2, 2, 10, 10));
        date.add(new JLabel("Username:"));
        date.add(txtUsername);
        date.add(new JLabel("Abonament:"));
        date.add(cmbTip);

        JPanel genuri = new JPanel(new GridLayout(0, 3));
        genuri.setBorder(BorderFactory.createTitledBorder("Genuri preferate"));
        for (String gen : catalogController.titluriPeGen().keySet()) {
            JCheckBox bifa = new JCheckBox(gen);
            bifeGenuri.add(bifa);
            genuri.add(bifa);
        }

        JPanel jos = new JPanel(new FlowLayout());
        jos.add(btnCreeaza);

        add(date, BorderLayout.NORTH);
        add(genuri, BorderLayout.CENTER);
        add(jos, BorderLayout.SOUTH);
        btnCreeaza.addActionListener(e -> creeaza());
        pack();
        setLocationRelativeTo(parinte);
    }
    private void creeaza() {
        List<Gen> genuri = new ArrayList<>();
        for (JCheckBox bifa : bifeGenuri) {
            if (bifa.isSelected()) {
                genuri.add(new Gen(bifa.getText()));
            }
        }

        TipAbonament tip = (TipAbonament) cmbTip.getSelectedItem();

        try {
            utilizatorController.creeazaCont(txtUsername.getText(), tip, genuri);
            JOptionPane.showMessageDialog(this, "Contul a fost creat!");
            dispose();
        } catch (DateInvalideException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Eroare", JOptionPane.ERROR_MESSAGE);
        }
    }
}