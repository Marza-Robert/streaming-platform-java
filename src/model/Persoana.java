package model;

public abstract class Persoana {
    private String nume;
    private int anNastere;

    public Persoana(String nume, int anNastere) {
        this.nume = nume;
        this.anNastere = anNastere;
    }
    public Persoana(String nume) {
        this.nume = nume;
    }
    public String getNume() {
        return nume;
    }

    public void setNume(String nume) {
        this.nume = nume;
    }

    public int getAnNastere() {
        return anNastere;
    }

    public void setAnNastere(int anNastere) {
        this.anNastere = anNastere;
    }

    public abstract String getRol();   // "Actor" sau "Regizor"

    @Override
    public String toString() {
        return nume;
    }
}