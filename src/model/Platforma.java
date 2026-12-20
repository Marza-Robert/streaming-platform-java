package model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Platforma {
    private Map<Integer, Continut> catalog;   // cheia = id-ul continutului

    public Platforma() {
        catalog = new HashMap<>();
    }

    public void adaugaContinut(Continut c) {
        catalog.put(c.getId(), c);
    }

    public List<Continut> getCatalog() {
        return new ArrayList<>(catalog.values());
    }
}