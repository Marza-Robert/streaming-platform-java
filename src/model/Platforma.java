package model;

import exception.DateInvalideException;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Platforma {
    private Map<Integer, Continut> catalog;   // cheia = id-ul continutului

    public Platforma() {
        catalog = new HashMap<>();
    }

    public List<Continut> getCatalog() {
        return new ArrayList<>(catalog.values());
    }

    public void adaugaContinut(Continut c) throws DateInvalideException {
        verificaDate(c.getTitlu(), c.getAn());
        if (c instanceof Film) {
            verificaDurata(((Film) c).getDurata());
        }
        if (catalog.containsKey(c.getId())) {
            throw new DateInvalideException("Exista deja un titlu cu id-ul " + c.getId());
        }
        catalog.put(c.getId(), c);
    }

    // modifica datele comune (film sau serial)
    public void modificaContinut(int id, String titlu, int an, Gen gen,
                                 boolean doarPremium) throws DateInvalideException {
        Continut c = gasesteDupaId(id);
        verificaDate(titlu, an);
        c.setTitlu(titlu);
        c.setAn(an);
        c.setGen(gen);
        c.setDoarPremium(doarPremium);
    }

    public void stergeContinut(int id) throws DateInvalideException {
        gasesteDupaId(id);   // arunca exceptie daca nu exista
        catalog.remove(id);
    }

    public Continut gasesteDupaId(int id) throws DateInvalideException {
        Continut c = catalog.get(id);
        if (c == null) {
            throw new DateInvalideException("Nu exista niciun titlu cu id-ul " + id);
        }
        return c;
    }

    private void verificaDate(String titlu, int an) throws DateInvalideException {
        if (titlu == null || titlu.isBlank()) {
            throw new DateInvalideException("Titlul nu poate fi gol");
        }
        int anCurent = LocalDate.now().getYear();
        if (an < 1888 || an > anCurent) {
            throw new DateInvalideException("Anul trebuie sa fie intre 1888 si " + anCurent);
        }
    }

    private void verificaDurata(int durata) throws DateInvalideException {
        if (durata <= 0) {
            throw new DateInvalideException("Durata trebuie sa fie pozitiva");
        }
    }
}