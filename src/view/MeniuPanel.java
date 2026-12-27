package view;

import javax.swing.*;
import java.awt.*;

// meniul din stanga si paginile din dreapta
public class MeniuPanel extends JPanel {
    private JPanel butoane = new JPanel();
    private CardLayout layoutPagini = new CardLayout();   // arata o singura pagina o data
    private JPanel pagini = new JPanel(layoutPagini);
    private ButtonGroup grup = new ButtonGroup();         // un singur buton apasat o data

    public MeniuPanel(JButton btnIesire) {
        JLabel lblNume = new JLabel("STREAMHUB");
        lblNume.setForeground(Tema.ACCENT);
        lblNume.setFont(lblNume.getFont().deriveFont(Font.BOLD, 20f));
        lblNume.setBorder(BorderFactory.createEmptyBorder(20, 15, 25, 15));

        butoane.setLayout(new BoxLayout(butoane, BoxLayout.Y_AXIS));   // unul sub altul
        butoane.setOpaque(false);
        butoane.add(lblNume);

        JPanel jos = new JPanel();
        jos.setOpaque(false);
        jos.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        jos.add(btnIesire);

        JPanel stanga = new JPanel(new BorderLayout());
        stanga.setBackground(Tema.MENIU);
        stanga.add(butoane, BorderLayout.NORTH);
        stanga.add(jos, BorderLayout.SOUTH);

        setLayout(new BorderLayout());
        add(stanga, BorderLayout.WEST);
        add(pagini, BorderLayout.CENTER);
    }

    public void adaugaPagina(String nume, JPanel pagina) {
        pagini.add(pagina, nume);

        JToggleButton buton = new JToggleButton("   " + nume);
        buton.setHorizontalAlignment(SwingConstants.LEFT);
        buton.setMaximumSize(new Dimension(170, 42));
        buton.setPreferredSize(new Dimension(170, 42));
        buton.putClientProperty("JButton.buttonType", "toolBarButton");   // fara chenar
        buton.setFocusable(false);
        buton.setFont(buton.getFont().deriveFont(15f));
        buton.addActionListener(e -> layoutPagini.show(pagini, nume));
        if (grup.getButtonCount() == 0) {
            buton.setSelected(true);   // prima pagina e cea deschisa
        }
        grup.add(buton);
        butoane.add(buton);
    }
}