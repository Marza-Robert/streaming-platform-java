package model;

public class Regizor extends Persoana {

    public Regizor(String nume, int anNastere) {
        super(nume, anNastere);
    }
    public Regizor(String nume) {
        super(nume);
    }
    @Override
    public String getRol() {
        return "Regizor";
    }
}