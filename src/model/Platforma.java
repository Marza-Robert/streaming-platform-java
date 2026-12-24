package model;

import exception.DateInvalideException;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Platforma {
    private Map<Integer, Continut> catalog;// cheia = id-ul continutului
    private List<Utilizator> utilizatori=new ArrayList<>();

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
    public void modificaContinut(int id, String titlu, int an, Gen gen, String descriere,
                                 String poster, boolean doarPremium) throws DateInvalideException {
        Continut c = gasesteDupaId(id);
        verificaDate(titlu, an);
        c.setTitlu(titlu);
        c.setAn(an);
        c.setGen(gen);
        c.setDescriereScurta(descriere);
        c.setPoster(poster);
        c.setDoarPremium(doarPremium);
    }

    // modifica un film: datele comune + durata si regizorul
    public void modificaContinut(int id, String titlu, int an, Gen gen, String descriere,
                                 String poster, boolean doarPremium,
                                 int durata, Regizor regizor) throws DateInvalideException {
        verificaDurata(durata);
        modificaContinut(id, titlu, an, gen, descriere, poster, doarPremium);
        Film f = (Film) gasesteDupaId(id);
        f.setDurata(durata);
        f.setRegizor(regizor);
    }

    // cel mai mare id din catalog + 1
    public int urmatorulId() {
        int maxim = 0;
        for (int id : catalog.keySet()) {
            if (id > maxim) {
                maxim = id;
            }
        }
        return maxim + 1;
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

    // cautare dupa titlu (sau o parte din titlu)
    public List<Continut> cauta(String titlu) {
        List<Continut> rezultat = new ArrayList<>();
        for (Continut c : catalog.values()) {
            if (c.getTitlu().toLowerCase().contains(titlu.toLowerCase())) {
                rezultat.add(c);
            }
        }
        return rezultat;
    }

    // cautare dupa titlu si an
    public List<Continut> cauta(String titlu, int an) {
        List<Continut> rezultat = new ArrayList<>();
        for (Continut c : cauta(titlu)) {
            if (c.getAn() == an) {
                rezultat.add(c);
            }
        }
        return rezultat;
    }

    public List<Utilizator> getUtilizatori(){
        return utilizatori;
    }

    public void adaugaUtilizator(Utilizator u)throws DateInvalideException{
        if(utilizatori.contains(u))
            throw new DateInvalideException("Contul deja exista");
        if(u.getUsername()==null || u.getUsername().isBlank())
            throw new DateInvalideException("Username-ul nu este completat");
        for(Utilizator k:utilizatori)
            if(k.getUsername().equals(u.getUsername()))
                throw new DateInvalideException("Exista deja acest Username");
        utilizatori.add(u);

    }

    // cautare dupa gen
    public List<Continut> cauta(Gen gen) {
        List<Continut> rezultat = new ArrayList<>();
        for (Continut c : catalog.values()) {
            if (c.getGen().equals(gen)) {
                rezultat.add(c);
            }
        }
        return rezultat;
    }

    // tip = "Film" sau "Serial"
    public List<Continut> filtreazaDupaTip(String tip) {
        List<Continut> rezultat = new ArrayList<>();
        for (Continut c : catalog.values()) {
            if (c.getTip().equals(tip)) {
                rezultat.add(c);
            }
        }
        return rezultat;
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