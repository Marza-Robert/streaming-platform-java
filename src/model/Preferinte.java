package model;
import java.util.HashSet;
import java.util.Set;

public class Preferinte {
    private Set<Gen> genuri;

    public Preferinte(){
        genuri=new HashSet<>();
    }

    public void adaugaGen(Gen g){
        genuri.add(g);
    }

    public void stergeGen(Gen g){
        genuri.remove(g);
    }

    public boolean contineGen(Gen g)
    {
        return genuri.contains(g);
    }

    public Set<Gen> getGenuri(){
        return genuri;
    }


}
