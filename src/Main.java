import com.formdev.flatlaf.FlatDarkLaf;
import controller.CatalogController;
import exception.ContinutIndisponibilException;
import exception.DateInvalideException;
import exception.NotaInvalidaException;
import model.*;
import view.AdminFrame;
import view.CatalogPanel;

import javax.swing.*;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) throws DateInvalideException, NotaInvalidaException,
            ContinutIndisponibilException {
        FlatDarkLaf.setup();   // tema dark, inainte de orice fereastra

        Platforma platforma = new Platforma();
        DateInitiale.incarcaCatalog(platforma);

        // utilizatori de test pentru statistici, ii mutam cand Radu face lista de utilizatori
        LocalDate expirare = LocalDate.now().plusMonths(1);
        Utilizator ana = new Utilizator("ana", new Abonament(TipAbonament.PREMIUM, 50, expirare));
        Utilizator mihai = new Utilizator("mihai", new Abonament(TipAbonament.BASIC, 30, expirare));

        Film inception = (Film) platforma.gasesteDupaId(1);
        Serial breakingBad = (Serial) platforma.gasesteDupaId(2);
        Film interstellar = (Film) platforma.gasesteDupaId(3);

        ana.scrieRecenzie(inception, 9, "Foarte bun");
        mihai.scrieRecenzie(inception, 8, "Complicat, dar bun");
        ana.scrieRecenzie(breakingBad, 10, "Cel mai bun serial");
        mihai.scrieRecenzie(interstellar, 9, "Muzica superba");

        ana.vizioneaza(inception, inception);
        ana.vizioneaza(breakingBad, breakingBad.gasesteSezon(1).getEpisoade().get(0));

        Statistici statistici = new Statistici(platforma);
        System.out.println("Ana a vizionat " + statistici.minuteVizionate(ana) + " minute");

        // fereastra de admin
        CatalogController controller = new CatalogController(platforma);
        AdminFrame frame = new AdminFrame(controller);
        frame.setVisible(true);

        // fereastra de test pentru carduri, dispare cand Radu face UtilizatorFrame
        JFrame test = new JFrame("Test carduri");
        test.add(new CatalogPanel(controller));
        test.setSize(900, 600);
        test.setVisible(true);
    }
}