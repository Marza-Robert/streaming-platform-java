package model;
import java.util.ArrayList;
import java.util.List;

public class Utilizator {
    private String username;
    private Abonament abonament;
    private Preferinte preferinte=new Preferinte();
    private List<Continut> watchlist=new ArrayList<>();

    public Utilizator(String username , Abonament abonament){
        this.username=username;
        this.abonament=abonament;
    }

    public String getUsername(){
        return this.username;
    }

    public Abonament getAbonament(){
        return this.abonament;
    }

    public Preferinte getPreferinte(){
        return this.preferinte;
    }

    public void setAbonament(Abonament abonament){
        this.abonament=abonament;
    }

    public List<Continut> getWatchlist()
    {
        return this.watchlist;
    }

    public void adaugaInWatchlist(Continut c)
    {
        if(!watchlist.contains(c))
             watchlist.add(c);
    }
    public void scoateDinWatchlist(Continut c)
    {
        watchlist.remove(c);
    }

    @Override
    public String toString(){
        return this.username;
    }
}
