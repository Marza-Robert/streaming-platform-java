import com.formdev.flatlaf.FlatDarkLaf;
import controller.CatalogController;
import exception.DateInvalideException;
import model.*;
import view.AdminFrame;

public class Main {
    public static void main(String[] args) throws DateInvalideException {
        FlatDarkLaf.setup();   // tema dark, inainte de orice fereastra

        Platforma platforma = new Platforma();

        // date de test
        Gen sf = new Gen("SF");
        Gen drama = new Gen("Drama");
        Regizor nolan = new Regizor("Christopher Nolan", 1970);

        Film f = new Film(1, "Inception", 2010, sf, "Un hot care fura idei din vise.",
                "postere/inception.jpg", false, 148, nolan);
        f.adaugaActor(new Actor("Leonardo DiCaprio", 1974));
        platforma.adaugaContinut(f);

        Serial bb = new Serial(2, "Breaking Bad", 2008, drama,
                "Un profesor de chimie devine traficant.", "postere/breaking_bad.jpg", true);
        Sezon s1 = new Sezon(1);
        s1.adaugaEpisod(new Episod(1, "Pilot", 58));
        s1.adaugaEpisod(new Episod(2, "Cat's in the Bag", 48));
        bb.adaugaSezon(s1);
        platforma.adaugaContinut(bb);

        platforma.adaugaContinut(new Film(3, "Interstellar", 2014, sf, "O calatorie in spatiu.",
                "postere/interstellar.jpg", false, 169, nolan));

        CatalogController controller = new CatalogController(platforma);

        // test adaugare si modificare
        controller.adaugaFilm("Dune", "2021", "SF", "Lupta pentru planeta Arrakis.", "",
                false, "155", "Denis Villeneuve");
        controller.modificaFilm(4, "Dune", "2021", "SF", "Lupta pentru planeta Arrakis.", "",
                true, "160", "Denis Villeneuve");
        System.out.println(controller.gaseste(4).descriere());

        // fereastra de admin
        AdminFrame frame = new AdminFrame(controller);
        frame.setVisible(true);
    }
}