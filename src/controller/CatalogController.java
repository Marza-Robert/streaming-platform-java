package controller;

import exception.DateInvalideException;
import model.Continut;
import model.Platforma;

import java.util.ArrayList;
import java.util.List;

public class CatalogController {
    private Platforma platforma;

    public CatalogController(Platforma platforma) {
        this.platforma = platforma;
    }

    public List<Continut> getCatalog() {
        return platforma.getCatalog();
    }

    // an vine ca text din fereastra; tip = "Toate", "Film" sau "Serial"
    public List<Continut> cauta(String titlu, String an, String tip) throws DateInvalideException {
        List<Continut> gasite;
        if (an.isBlank()) {
            gasite = platforma.cauta(titlu);
        } else {
            gasite = platforma.cauta(titlu, transformaInNumar(an, "Anul"));
        }

        List<Continut> rezultat = new ArrayList<>();
        for (Continut c : gasite) {
            if (tip.equals("Toate") || c.getTip().equals(tip)) {
                rezultat.add(c);
            }
        }
        return rezultat;
    }

    public void sterge(int id) throws DateInvalideException {
        platforma.stergeContinut(id);
    }

    private int transformaInNumar(String text, String camp) throws DateInvalideException {
        try {
            return Integer.parseInt(text.trim());
        } catch (NumberFormatException e) {
            throw new DateInvalideException(camp + " trebuie sa fie un numar");
        }
    }
}