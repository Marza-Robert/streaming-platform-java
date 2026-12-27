package controller;

import exception.ContinutIndisponibilException;
import exception.DateInvalideException;
import exception.NotaInvalidaException;
import model.*;

import java.time.LocalDate;
import java.util.List;

public class UtilizatorController {
    private Platforma platforma;
    private Recomandator recomandator;
    private Statistici statistici;

    public UtilizatorController(Platforma platforma){
        this.platforma=platforma;
        this.recomandator=new Recomandator(platforma);
        this.statistici=new Statistici(platforma);
    }

    public List<Utilizator> getUtilizatori(){
        return this.platforma.getUtilizatori();
    }

    public List<Continut> getRecomandari(Utilizator u){
        return this.recomandator.recomanda(u);
    }

    public int minuteVizionate(Utilizator u){
        return this.statistici.minuteVizionate(u);
    }

    public String genPreferat(Utilizator u){
        return this.recomandator.gasesteGenPreferat(u);
    }

    public Utilizator creeazaCont(String username, TipAbonament tip, List<Gen> genuri)throws DateInvalideException{
        double pret=30;
        if(tip==TipAbonament.PREMIUM)
            pret=50;
        Abonament abonament=new Abonament(tip,pret, LocalDate.now().plusMonths(1));
        Utilizator u=new Utilizator(username,abonament);
        for(Gen g:genuri)
            u.getPreferinte().adaugaGen(g);
        platforma.adaugaUtilizator(u);
        return u;
    }

    public void vizioneaza(Utilizator u,Continut c,Vizionabil v)throws ContinutIndisponibilException {
        u.vizioneaza(c,v);
    }
    public void scrieRecenzie(Utilizator u,Continut c,int nota,String comentariu) throws NotaInvalidaException, DateInvalideException {
        u.scrieRecenzie(c,nota,comentariu);
    }
    public void adaugaInWatchlist(Utilizator u,Continut c){
        u.adaugaInWatchlist(c);
    }
    public void scoateDinWatchlist(Utilizator u,Continut c){
        u.scoateDinWatchlist(c);
    }

}