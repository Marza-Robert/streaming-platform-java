package model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Statistici {
    private Platforma platforma;

    public Statistici(Platforma platforma) {
        this.platforma = platforma;
    }

    // primele titluri dupa nota medie; cele fara recenzii nu intra in top
    public List<Continut> topDupaNota(int cate) {
        List<Continut> top = new ArrayList<>();
        for (Continut c : platforma.getCatalog()) {
            if (!c.getRecenzii().isEmpty()) {
                top.add(c);
            }
        }
        top.sort((a, b) -> Double.compare(b.getNotaMedie(), a.getNotaMedie()));
        if (top.size() > cate) {
            return top.subList(0, cate);
        }
        return top;
    }

    // de cate ori a fost vizionat un titlu, de toti utilizatorii
    public int numarVizionari(Continut c) {
        int nr = 0;
        for (Utilizator u : platforma.getUtilizatori()) {
            for (Vizionare v : u.getIstoric()) {
                if (v.getContinut() == c) {
                    nr++;
                }
            }
        }
        return nr;
    }

    // titlurile cu cele mai multe vizionari
    public List<Continut> celeMaiVizionate(int cate) {
        List<Continut> top = new ArrayList<>();
        for (Continut c : platforma.getCatalog()) {
            if (numarVizionari(c) > 0) {
                top.add(c);
            }
        }
        top.sort((a, b) -> numarVizionari(b) - numarVizionari(a));
        if (top.size() > cate) {
            return top.subList(0, cate);
        }
        return top;
    }

    // pentru fiecare gen, cate titluri sunt in catalog
    public Map<String, Integer> titluriPeGen() {
        Map<String, Integer> rezultat = new HashMap<>();
        for (Continut c : platforma.getCatalog()) {
            String gen = c.getGen().getNume();
            int nr = rezultat.getOrDefault(gen, 0) + 1;
            rezultat.put(gen, nr);
        }
        return rezultat;
    }

    // cate minute a vizionat un utilizator, filme si episoade
    public int minuteVizionate(Utilizator u) {
        int total = 0;
        for (Vizionare v : u.getIstoric()) {
            total += v.getRedat().getDurata();
        }
        return total;
    }
}