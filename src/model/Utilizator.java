package model;
import exception.ContinutIndisponibilException;
import exception.DateInvalideException;
import exception.NotaInvalidaException;

import java.util.ArrayList;
import java.util.List;

public class Utilizator {
    private String username;
    private Abonament abonament;
    private Preferinte preferinte=new Preferinte();
    private List<Continut> watchlist=new ArrayList<>();
    private List<Vizionare> istoric=new ArrayList<>();
    private List<Recenzie> recenzii=new ArrayList<>();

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

    public List<Vizionare> getIstoric(){
        return this.istoric;
    }
    public List<Recenzie> getRecenzii(){
        return recenzii;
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


    public void vizioneaza(Continut c,Vizionabil v) throws ContinutIndisponibilException {
        if(!abonament.permiteAcces(c)){
            throw new ContinutIndisponibilException("Ai nevoie de abonament Premium pentru " +c.getTitlu()+".");
        }
        istoric.add(new Vizionare(c,v));

    }

    public boolean areRecenzie(Continut c){
        for(Recenzie r:recenzii)
            if(r.getContinut()==c)
                return true;
        return false;
    }

    public void scrieRecenzie(Continut c,int nota,String comentariu)throws NotaInvalidaException, DateInvalideException {
        if(areRecenzie(c))
            throw new DateInvalideException("Ai scris deja o recenzie la "+c.getTitlu()+".");
        Recenzie r=new Recenzie(this,c,nota,comentariu);
        recenzii.add(r);
        c.adaugaRecenzie(r);
    }
    public boolean aVazut(Continut c){
        for(Vizionare v:istoric)
            if(v.getContinut()==c)
                return true;
        return false;
    }

    @Override
    public String toString(){
        return this.username;
    }
}
