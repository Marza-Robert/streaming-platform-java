package view;

import controller.CatalogController;
import controller.UtilizatorController;
import exception.ContinutIndisponibilException;
import exception.DateInvalideException;
import exception.NotaInvalidaException;
import model.*;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class UtilizatorFrame extends JFrame {
    private Utilizator utilizator;
    private UtilizatorController utilizatorController;
    private CatalogController catalogController;

    private AcasaPanel acasaPanel;
    private CatalogPanel catalogPanel;
    private GrilaPanel watchlistPanel = new GrilaPanel();
    private StatisticiPanel statisticiPanel;
    private JTextArea txtDetalii = new JTextArea();
    private DefaultListModel<String> modelIstoric = new DefaultListModel<>();
    private JButton btnIesire = new JButton("Iesire din cont");

    public UtilizatorFrame(Utilizator utilizator, UtilizatorController utilizatorController,
                           CatalogController catalogController) {
        this.utilizator = utilizator;
        this.utilizatorController = utilizatorController;
        this.catalogController = catalogController;

        setTitle("StreamHub - " + utilizator.getUsername());
        setSize(1360, 800);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        acasaPanel = new AcasaPanel(catalogController);
        catalogPanel = new CatalogPanel(catalogController);
        statisticiPanel = new StatisticiPanel(utilizatorController, utilizator);

        MeniuPanel meniu = new MeniuPanel(btnIesire);
        meniu.adaugaPagina("Acasa", acasaPanel);
        meniu.adaugaPagina("Catalog", creeazaPaginaCatalog());
        meniu.adaugaPagina("Watchlist", creeazaPaginaWatchlist());
        meniu.adaugaPagina("Istoric", creeazaPaginaIstoric());
        meniu.adaugaPagina("Statistici", creeazaPagina("Statisticile tale", statisticiPanel));
        add(meniu);

        // butoanele din banner lucreaza cu titlul care se vede in banner
        BannerPanel banner = acasaPanel.getBanner();
        banner.getBtnVizioneaza().addActionListener(e -> vizioneaza(acasaPanel.getSelectat()));
        banner.getBtnWatchlist().addActionListener(e -> adaugaInWatchlist(acasaPanel.getSelectat()));
        banner.getBtnRecenzie().addActionListener(e -> scrieRecenzie(acasaPanel.getSelectat()));
        btnIesire.addActionListener(e -> iesire());

        reincarca();
    }

    // o pagina cu titlu mare sus
    private JPanel creeazaPagina(String titlu, JComponent continut) {
        JLabel lblTitlu = new JLabel(titlu);
        lblTitlu.setFont(lblTitlu.getFont().deriveFont(Font.BOLD, 24f));
        lblTitlu.setBorder(BorderFactory.createEmptyBorder(20, 25, 10, 0));

        JPanel pagina = new JPanel(new BorderLayout());
        pagina.add(lblTitlu, BorderLayout.NORTH);
        pagina.add(continut, BorderLayout.CENTER);
        return pagina;
    }

    private JPanel creeazaPaginaCatalog() {
        txtDetalii.setEditable(false);
        txtDetalii.setLineWrap(true);
        txtDetalii.setWrapStyleWord(true);
        txtDetalii.setMargin(new Insets(15, 15, 15, 15));
        catalogPanel.setLaSelectare(() -> afiseazaDetalii(catalogPanel.getSelectat()));
        afiseazaDetalii(null);

        JButton btnVizioneaza = new JButton("Vizioneaza");
        JButton btnWatchlist = new JButton("Adauga in watchlist");
        JButton btnRecenzie = new JButton("Scrie recenzie");
        btnVizioneaza.setBackground(Tema.ACCENT);
        btnVizioneaza.setForeground(Color.WHITE);
        btnVizioneaza.addActionListener(e -> vizioneaza(catalogPanel.getSelectat()));
        btnWatchlist.addActionListener(e -> adaugaInWatchlist(catalogPanel.getSelectat()));
        btnRecenzie.addActionListener(e -> scrieRecenzie(catalogPanel.getSelectat()));

        JPanel butoane = new JPanel(new GridLayout(3, 1, 0, 8));
        butoane.setBorder(BorderFactory.createEmptyBorder(10, 15, 15, 15));
        butoane.add(btnVizioneaza);
        butoane.add(btnWatchlist);
        butoane.add(btnRecenzie);

        JPanel dreapta = new JPanel(new BorderLayout());
        dreapta.setPreferredSize(new Dimension(270, 0));
        dreapta.add(new JScrollPane(txtDetalii), BorderLayout.CENTER);
        dreapta.add(butoane, BorderLayout.SOUTH);

        JPanel pagina = new JPanel(new BorderLayout());
        pagina.add(catalogPanel, BorderLayout.CENTER);
        pagina.add(dreapta, BorderLayout.EAST);
        return creeazaPagina("Catalog", pagina);
    }

    private JPanel creeazaPaginaWatchlist() {
        JButton btnVizioneaza = new JButton("Vizioneaza");
        JButton btnScoate = new JButton("Scoate din watchlist");
        btnVizioneaza.setBackground(Tema.ACCENT);
        btnVizioneaza.setForeground(Color.WHITE);
        btnVizioneaza.addActionListener(e -> vizioneaza(watchlistPanel.getSelectat()));
        btnScoate.addActionListener(e -> scoateDinWatchlist());

        JPanel butoane = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 15));
        butoane.add(btnVizioneaza);
        butoane.add(btnScoate);

        JPanel pagina = new JPanel(new BorderLayout());
        pagina.add(watchlistPanel, BorderLayout.CENTER);
        pagina.add(butoane, BorderLayout.SOUTH);
        return creeazaPagina("Watchlist", pagina);
    }

    private JPanel creeazaPaginaIstoric() {
        JList<String> listaIstoric = new JList<>(modelIstoric);
        listaIstoric.setFixedCellHeight(40);
        listaIstoric.setFont(listaIstoric.getFont().deriveFont(15f));
        listaIstoric.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 20));
        return creeazaPagina("Istoric", new JScrollPane(listaIstoric));
    }

    // arata un mesaj daca nu e ales niciun titlu
    private boolean nimicAles(Continut c) {
        if (c == null) {
            JOptionPane.showMessageDialog(this, "Alege intai un titlu.");
            return true;
        }
        return false;
    }

    private void adaugaInWatchlist(Continut c) {
        if (nimicAles(c)) {
            return;
        }
        utilizatorController.adaugaInWatchlist(utilizator, c);
        reincarca();
        JOptionPane.showMessageDialog(this, c.getTitlu() + " este in watchlist.");
    }

    private void scoateDinWatchlist() {
        Continut c = watchlistPanel.getSelectat();
        if (nimicAles(c)) {
            return;
        }
        utilizatorController.scoateDinWatchlist(utilizator, c);
        reincarca();
    }

    private Vizionabil alegeCeSeReda(Continut c) {
        if (c instanceof Film) {
            return (Film) c;
        }

        Serial s = (Serial) c;
        List<Episod> episoade = new ArrayList<>();
        for (Sezon sezon : s.getSezoane()) {
            episoade.addAll(sezon.getEpisoade());
        }
        if (episoade.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Serialul nu are episoade.");
            return null;
        }
        return (Episod) JOptionPane.showInputDialog(this, "Alege episodul:", s.getTitlu(),
                JOptionPane.PLAIN_MESSAGE, null, episoade.toArray(), episoade.get(0));
    }

    private void vizioneaza(Continut c) {
        if (nimicAles(c)) {
            return;
        }
        Vizionabil v = alegeCeSeReda(c);
        if (v == null) {
            return;
        }
        try {
            utilizatorController.vizioneaza(utilizator, c, v);
            reincarca();
            JOptionPane.showMessageDialog(this, v.reda());
        } catch (ContinutIndisponibilException e) {
            arataEroare(e.getMessage());
        }
    }

    private void scrieRecenzie(Continut c) {
        if (nimicAles(c)) {
            return;
        }

        JTextField txtNota = new JTextField();
        JTextField txtComentariu = new JTextField();
        Object[] campuri = {"Nota (1-10):", txtNota, "Comentariu:", txtComentariu};
        int raspuns = JOptionPane.showConfirmDialog(this, campuri, c.getTitlu(),
                JOptionPane.OK_CANCEL_OPTION);
        if (raspuns != JOptionPane.OK_OPTION) {
            return;
        }

        try {
            int nota = Integer.parseInt(txtNota.getText().trim());
            utilizatorController.scrieRecenzie(utilizator, c, nota, txtComentariu.getText());
            reincarca();
            catalogPanel.cauta();   // nota de pe card s-a schimbat
            afiseazaDetalii(c);
            JOptionPane.showMessageDialog(this, "Recenzia a fost salvata.");
        } catch (NumberFormatException e) {
            arataEroare("Nota trebuie sa fie un numar.");
        } catch (NotaInvalidaException | DateInvalideException e) {
            arataEroare(e.getMessage());
        }
    }

    // reface toate paginile care depind de utilizator
    private void reincarca() {
        acasaPanel.reincarca(utilizatorController.getRecomandari(utilizator));
        watchlistPanel.afiseaza(utilizator.getWatchlist());
        statisticiPanel.reincarca();

        modelIstoric.clear();
        for (Vizionare v : utilizator.getIstoric()) {
            String rand = v.getData() + "     " + v.getContinut().getTitlu();
            if (v.getRedat() instanceof Episod) {
                rand = rand + ", " + v.getRedat();
            }
            modelIstoric.addElement(rand);
        }
    }

    private void afiseazaDetalii(Continut c) {
        if (c == null) {
            txtDetalii.setText("Alege un titlu din catalog.");
            return;
        }

        String text = c.descriere() + "\n\n" + c.getDescriereScurta();
        if (c.isDoarPremium()) {
            text = text + "\n\nDoar pentru abonamentul Premium.";
        }

        if (c.getRecenzii().isEmpty()) {
            text = text + "\n\nNu are recenzii inca.";
        } else {
            text = text + "\n\nNota medie: " + String.format("%.1f", c.getNotaMedie()) + "\n\nRecenzii:";
            for (Recenzie r : c.getRecenzii()) {
                text = text + "\n\n" + r.getUtilizator() + " - " + r.getNota() + "/10\n" + r.getComentariu();
            }
        }

        txtDetalii.setText(text);
        txtDetalii.setCaretPosition(0);
    }

    private void arataEroare(String mesaj) {
        JOptionPane.showMessageDialog(this, mesaj, "Eroare", JOptionPane.ERROR_MESSAGE);
    }

    private void iesire() {
        LoginFrame login = new LoginFrame(utilizatorController, catalogController);
        login.setVisible(true);
        dispose();
    }
}