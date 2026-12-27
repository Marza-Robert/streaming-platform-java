package model;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Recomandator {
    private Platforma platforma;
    public Recomandator(Platforma platforma){
        this.platforma=platforma;
    }
    public String gasesteGenPreferat(Utilizator u){
        Map<String,Integer> aparitii=new HashMap<>();
        String preferat=null;
        for(Vizionare v:u.getIstoric()){
            String gen=((v.getContinut()).getGen()).getNume();
            int nr=aparitii.getOrDefault(gen,0)+1;
            aparitii.put(gen,nr);
            if(preferat==null || nr>aparitii.get(preferat))
                preferat=((v.getContinut()).getGen()).getNume();
        }
        return preferat;
    }
    // daca istoricul e gol, folosim genurile alese la crearea contului
    private boolean genPotrivit(Utilizator u,Continut c,String genpreferat){
        if(genpreferat!=null)
            return genpreferat.equals((c.getGen()).getNume());
        if(!u.getPreferinte().getGenuri().isEmpty())
            return u.getPreferinte().contineGen(c.getGen());
        return true;
    }
    public List<Continut> recomanda(Utilizator u){
        String genpreferat=gasesteGenPreferat(u);
        List<Continut> rezultat=new ArrayList<>();
        for(Continut c:platforma.getCatalog()){
            if(!genPotrivit(u,c,genpreferat))
                continue;
            if(u.aVazut(c))
                continue;
            if(!(u.getAbonament()).permiteAcces(c))
                continue;
            rezultat.add(c);
        }
        rezultat.sort((a, b) -> Double.compare(b.getNotaMedie(), a.getNotaMedie()));
        if(rezultat.size()>5)
            return rezultat.subList(0,5);
        else
            return rezultat;
    }

}