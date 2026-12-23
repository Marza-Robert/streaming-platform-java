package controller;

import exception.DateInvalideException;
import model.*;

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

    public Continut gaseste(int id) throws DateInvalideException {
        return platforma.gasesteDupaId(id);
    }

    public void adaugaFilm(String titlu, String an, String gen, String descriere, String poster,
                           boolean premium, String durata, String regizor) throws DateInvalideException {
        verificaCamp(gen, "Genul");
        verificaCamp(regizor, "Regizorul");
        Film f = new Film(platforma.urmatorulId(), titlu, transformaInNumar(an, "Anul"),
                new Gen(gen), descriere, poster, premium,
                transformaInNumar(durata, "Durata"), new Regizor(regizor));
        platforma.adaugaContinut(f);
    }

    public void adaugaSerial(String titlu, String an, String gen, String descriere, String poster,
                             boolean premium) throws DateInvalideException {
        verificaCamp(gen, "Genul");
        Serial s = new Serial(platforma.urmatorulId(), titlu, transformaInNumar(an, "Anul"),
                new Gen(gen), descriere, poster, premium);
        platforma.adaugaContinut(s);
    }

    public void modificaFilm(int id, String titlu, String an, String gen, String descriere, String poster,
                             boolean premium, String durata, String regizor) throws DateInvalideException {
        verificaCamp(gen, "Genul");
        verificaCamp(regizor, "Regizorul");
        platforma.modificaContinut(id, titlu, transformaInNumar(an, "Anul"), new Gen(gen),
                descriere, poster, premium,
                transformaInNumar(durata, "Durata"), new Regizor(regizor));
    }

    public void modificaSerial(int id, String titlu, String an, String gen, String descriere, String poster,
                               boolean premium) throws DateInvalideException {
        verificaCamp(gen, "Genul");
        platforma.modificaContinut(id, titlu, transformaInNumar(an, "Anul"), new Gen(gen),
                descriere, poster, premium);
    }

    private void verificaCamp(String text, String camp) throws DateInvalideException {
        if (text.isBlank()) {
            throw new DateInvalideException(camp + " nu poate fi gol");
        }
    }

    private int transformaInNumar(String text, String camp) throws DateInvalideException {
        try {
            return Integer.parseInt(text.trim());
        } catch (NumberFormatException e) {
            throw new DateInvalideException(camp + " trebuie sa fie un numar");
        }
    }
}