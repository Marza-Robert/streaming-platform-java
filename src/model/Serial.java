package model;

import java.util.ArrayList;
import java.util.List;

public class Serial extends Continut {
    private List<Sezon> sezoane;

    public Serial(int id, String titlu, int an, Gen gen, String descriereScurta,
                  String poster, boolean doarPremium) {
        super(id, titlu, an, gen, descriereScurta, poster, doarPremium);
        this.sezoane = new ArrayList<>();
    }

    public List<Sezon> getSezoane() {
        return sezoane;
    }

    public void adaugaSezon(Sezon s) {
        sezoane.add(s);
    }

    public int getNumarTotalEpisoade() {
        int total = 0;
        for (Sezon s : sezoane) {
            total += s.getNumarEpisoade();
        }
        return total;
    }

    // din Continut
    @Override
    public String descriere() {
        return getTitlu() + " este un serial " + getGen() + " din " + getAn()
                + ", cu " + sezoane.size() + " sezoane si "
                + getNumarTotalEpisoade() + " episoade.";
    }

    @Override
    public String getTip() {
        return "Serial";
    }

    @Override
    public String toString() {
        return super.toString() + " - serial, " + sezoane.size() + " sezoane";
    }
}