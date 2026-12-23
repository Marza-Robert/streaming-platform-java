package model;

import java.util.ArrayList;
import java.util.List;

public class Sezon {
    private int numar;
    private List<Episod> episoade;

    public Sezon(int numar) {
        this.numar = numar;
        this.episoade = new ArrayList<>();
    }

    public void adaugaEpisod(Episod e) {
        episoade.add(e);
    }

    public void stergeEpisod(Episod e) {
        episoade.remove(e);
    }

    // numarul ultimului episod + 1
    public int urmatorulNumar() {
        if (episoade.isEmpty()) {
            return 1;
        }
        return episoade.get(episoade.size() - 1).getNumar() + 1;
    }

    public int getNumarEpisoade() {
        return episoade.size();
    }

    public int getDurataTotala() {
        int total = 0;
        for (Episod e : episoade) {
            total += e.getDurata();
        }
        return total;
    }

    public int getNumar() {
        return numar;
    }

    public List<Episod> getEpisoade() {
        return episoade;
    }

    @Override
    public String toString() {
        return "Sezonul " + numar + " (" + episoade.size() + " episoade)";
    }
}