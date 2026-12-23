package model;

import java.util.ArrayList;
import java.util.List;

public class Film extends Continut implements Vizionabil {
    private int durata;           // in minute
    private Regizor regizor;
    private List<Actor> actori;

    public Film(int id, String titlu, int an, Gen gen, String descriereScurta,
                String poster, boolean doarPremium, int durata, Regizor regizor) {
        super(id, titlu, an, gen, descriereScurta, poster, doarPremium);
        this.durata = durata;
        this.regizor = regizor;
        this.actori = new ArrayList<>();
    }

    public void setDurata(int durata) {
        this.durata = durata;
    }

    public Regizor getRegizor() {
        return regizor;
    }

    public void setRegizor(Regizor regizor) {
        this.regizor = regizor;
    }

    public List<Actor> getActori() {
        return actori;
    }

    public void adaugaActor(Actor a) {
        actori.add(a);
        a.adaugaFilm(this);   // si actorul stie ca a jucat in film
    }

    // scoate toti actorii, folosit la modificarea filmului
    public void golesteActori() {
        for (Actor a : actori) {
            a.stergeFilm(this);
        }
        actori.clear();
    }

    // din Continut
    @Override
    public String descriere() {
        return getTitlu() + " este un film " + getGen() + " din " + getAn()
                + ", regizat de " + regizor + ", cu durata de " + durata + " minute.";
    }

    @Override
    public String getTip() {
        return "Film";
    }

    // din Vizionabil
    @Override
    public int getDurata() {
        return durata;
    }

    @Override
    public String reda() {
        return "Se reda: " + getTitlu() + " (" + durata + " min)";
    }

    @Override
    public String toString() {
        return super.toString() + " - film, " + durata + " min";
    }
}