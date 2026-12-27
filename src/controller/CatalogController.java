package controller;

import exception.DateInvalideException;
import model.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class CatalogController {
    private Platforma platforma;
    private Statistici statistici;

    public CatalogController(Platforma platforma) {
        this.platforma = platforma;
        this.statistici = new Statistici(platforma);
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
                           boolean premium, String durata, String regizor,
                           String actori) throws DateInvalideException {
        verificaCamp(gen, "Genul");
        verificaCamp(regizor, "Regizorul");
        Film f = new Film(platforma.urmatorulId(), titlu, transformaInNumar(an, "Anul"),
                new Gen(gen), descriere, poster, premium,
                transformaInNumar(durata, "Durata"), gasesteRegizor(regizor));
        platforma.adaugaContinut(f);
        puneActori(f, actori);
    }

    public void adaugaSerial(String titlu, String an, String gen, String descriere, String poster,
                             boolean premium) throws DateInvalideException {
        verificaCamp(gen, "Genul");
        Serial s = new Serial(platforma.urmatorulId(), titlu, transformaInNumar(an, "Anul"),
                new Gen(gen), descriere, poster, premium);
        platforma.adaugaContinut(s);
    }

    public void modificaFilm(int id, String titlu, String an, String gen, String descriere, String poster,
                             boolean premium, String durata, String regizor,
                             String actori) throws DateInvalideException {
        verificaCamp(gen, "Genul");
        verificaCamp(regizor, "Regizorul");
        platforma.modificaContinut(id, titlu, transformaInNumar(an, "Anul"), new Gen(gen),
                descriere, poster, premium,
                transformaInNumar(durata, "Durata"), gasesteRegizor(regizor));
        puneActori((Film) platforma.gasesteDupaId(id), actori);
    }

    public void modificaSerial(int id, String titlu, String an, String gen, String descriere, String poster,
                               boolean premium) throws DateInvalideException {
        verificaCamp(gen, "Genul");
        platforma.modificaContinut(id, titlu, transformaInNumar(an, "Anul"), new Gen(gen),
                descriere, poster, premium);
    }

    public List<Continut> topDupaNota() {
        return statistici.topDupaNota(10);
    }

    public List<Continut> celeMaiVizionate() {
        return statistici.celeMaiVizionate(10);
    }

    public int numarVizionari(Continut c) {
        return statistici.numarVizionari(c);
    }

    public Map<String, Integer> titluriPeGen() {
        return statistici.titluriPeGen();
    }

    // daca sezonul nu exista, il cream
    public void adaugaEpisod(Serial serial, String sezon, String titlu,
                             String durata) throws DateInvalideException {
        verificaCamp(titlu, "Titlul episodului");
        int numarSezon = transformaInNumar(sezon, "Sezonul");
        int minute = transformaInNumar(durata, "Durata");
        if (numarSezon <= 0 || minute <= 0) {
            throw new DateInvalideException("Sezonul si durata trebuie sa fie pozitive");
        }

        Sezon s = serial.gasesteSezon(numarSezon);
        if (s == null) {
            s = new Sezon(numarSezon);
            serial.adaugaSezon(s);
        }
        s.adaugaEpisod(new Episod(s.urmatorulNumar(), titlu, minute));
    }

    // daca sezonul ramane gol, il stergem si pe el
    public void stergeEpisod(Serial serial, Sezon sezon, Episod episod) {
        sezon.stergeEpisod(episod);
        if (sezon.getNumarEpisoade() == 0) {
            serial.stergeSezon(sezon);
        }
    }

    // actori = nume separate prin virgula
    private void puneActori(Film f, String actori) {
        List<Actor> lista = new ArrayList<>();
        for (String nume : actori.split(",")) {
            if (!nume.isBlank()) {
                lista.add(gasesteActor(nume.trim()));
            }
        }
        f.golesteActori();
        for (Actor a : lista) {
            f.adaugaActor(a);
        }
    }

    // daca actorul exista deja in catalog il folosim pe acela
    private Actor gasesteActor(String nume) {
        for (Continut c : platforma.filtreazaDupaTip("Film")) {
            for (Actor a : ((Film) c).getActori()) {
                if (a.getNume().equalsIgnoreCase(nume)) {
                    return a;
                }
            }
        }
        return new Actor(nume);
    }

    private Regizor gasesteRegizor(String nume) {
        for (Continut c : platforma.filtreazaDupaTip("Film")) {
            Regizor r = ((Film) c).getRegizor();
            if (r.getNume().equalsIgnoreCase(nume.trim())) {
                return r;
            }
        }
        return new Regizor(nume.trim());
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