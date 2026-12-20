package model;

public class Episod implements Vizionabil {
    private int numar;
    private String titlu;
    private int durata;     // in minute

    public Episod(int numar, String titlu, int durata) {
        this.numar = numar;
        this.titlu = titlu;
        this.durata = durata;
    }

    public void setDurata(int durata) {
        this.durata = durata;
    }

    public int getNumar() {
        return numar;
    }

    public void setNumar(int numar) {
        this.numar = numar;
    }

    public String getTitlu() {
        return titlu;
    }

    public void setTitlu(String titlu) {
        this.titlu = titlu;
    }

    // din Vizionabil
    @Override
    public int getDurata() {
        return durata;
    }

    @Override
    public String reda() {
        return "Se reda: Episodul " + numar + " - " + titlu + " (" + durata + " min)";
    }

    @Override
    public String toString() {
        return "E" + numar + " - " + titlu;
    }
}