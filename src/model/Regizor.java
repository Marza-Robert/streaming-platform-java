package model;

public class Regizor extends Persoana {

    public Regizor(String nume, int anNastere) {
        super(nume, anNastere);
    }

    @Override
    public String getRol() {
        return "Regizor";
    }
}