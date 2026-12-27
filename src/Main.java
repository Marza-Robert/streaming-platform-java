import controller.CatalogController;
import controller.UtilizatorController;
import exception.ContinutIndisponibilException;
import exception.DateInvalideException;
import exception.NotaInvalidaException;
import model.DateInitiale;
import model.Platforma;
import view.LoginFrame;
import view.Tema;

public class Main {
    public static void main(String[] args) throws DateInvalideException, NotaInvalidaException,
            ContinutIndisponibilException {
        Tema.aplica();   // tema aplicatiei, inainte de orice fereastra

        Platforma platforma = new Platforma();
        DateInitiale.incarcaCatalog(platforma);
        DateInitiale.incarcaUtilizatori(platforma);

        CatalogController catalogController = new CatalogController(platforma);
        UtilizatorController utilizatorController = new UtilizatorController(platforma);

        LoginFrame login = new LoginFrame(utilizatorController, catalogController);
        login.setVisible(true);
    }
}