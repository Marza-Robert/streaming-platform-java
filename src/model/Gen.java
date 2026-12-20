package model;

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
}
