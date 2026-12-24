import com.formdev.flatlaf.FlatDarkLaf;
import controller.CatalogController;
import controller.UtilizatorController;
import exception.ContinutIndisponibilException;
import exception.DateInvalideException;
import exception.NotaInvalidaException;
import model.DateInitiale;
import model.Platforma;
import view.LoginFrame;

public class Main {
    public static void main(String[] args) throws DateInvalideException, NotaInvalidaException,
            ContinutIndisponibilException {
        FlatDarkLaf.setup();

        Platforma platforma = new Platforma();
        DateInitiale.incarcaCatalog(platforma);
        DateInitiale.incarcaUtilizatori(platforma);


        CatalogController catalogController = new CatalogController(platforma);
        UtilizatorController utilizatorController = new UtilizatorController(platforma);

        LoginFrame login = new LoginFrame(utilizatorController, catalogController);
        login.setVisible(true);
    }
}