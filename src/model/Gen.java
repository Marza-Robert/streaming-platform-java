package model;

import java.util.Objects;

public class Gen {
    private String nume;

    public Gen(String nume){
        this.nume=nume;

    }
    public String getNume(){
        return nume;
    }
    public void setNume(String nume){
        this.nume=nume;
    }
    @Override
    public String toString(){
        return nume;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Gen gen = (Gen) o;
        return Objects.equals(nume, gen.nume);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(nume);
    }
}
