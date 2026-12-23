import com.formdev.flatlaf.FlatDarkLaf;
import controller.CatalogController;
import exception.DateInvalideException;
import model.DateInitiale;
import model.Platforma;
import view.AdminFrame;
import view.CatalogPanel;

import javax.swing.*;

public class Main {
    public static void main(String[] args) throws DateInvalideException {
        FlatDarkLaf.setup();   // tema dark, inainte de orice fereastra

        Platforma platforma = new Platforma();
        DateInitiale.incarcaCatalog(platforma);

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