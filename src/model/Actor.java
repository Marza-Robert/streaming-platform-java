package model;

import java.util.ArrayList;
import java.util.List;

public class Actor extends Persoana {
    private List<Film> filme;   // filmele in care a jucat

    public Actor(String nume, int anNastere) {
        super(nume, anNastere);
        filme = new ArrayList<>();
    }

    // cand nu stim anul nasterii
    public Actor(String nume) {
        super(nume);
        filme = new ArrayList<>();
    }

    public void adaugaFilm(Film f) {
        filme.add(f);
    }

    public void stergeFilm(Film f) {
        filme.remove(f);
    }

    public List<Film> getFilme() {
        return filme;
    }

    @Override
    public String getRol() {
        return "Actor";
    }
}