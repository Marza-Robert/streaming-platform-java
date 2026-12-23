package model;
import java.util.List;
import java.util.ArrayList;

public abstract class Continut {
    private int id;
    private String titlu;
    private int an;
    private Gen gen;
    private String descriereScurta;
    private String poster;
    private boolean doarPremium;
    private List<Recenzie> recenzii=new ArrayList<>();

    public int getId() {
        return id;
    }



    public String getTitlu() {
        return titlu;
    }

    public void setTitlu(String titlu) {
        this.titlu = titlu;
    }

    public int getAn() {
        return an;
    }

    public void setAn(int an) {
        this.an = an;
    }

    public Gen getGen() {
        return gen;
    }

    public void setGen(Gen gen) {
        this.gen = gen;
    }

    public String getDescriereScurta() {
        return descriereScurta;
    }

    public void setDescriereScurta(String descriereScurta) {
        this.descriereScurta = descriereScurta;
    }

    public String getPoster() {
        return poster;
    }

    public void setPoster(String poster) {
        this.poster = poster;
    }

    public boolean isDoarPremium() {
        return doarPremium;
    }

    public void setDoarPremium(boolean doarPremium) {
        this.doarPremium = doarPremium;
    }

    public Continut(int id, String titlu, int an, Gen gen, String descriereScurta, String poster, boolean doarPremium){
        this.id=id;
        this.titlu=titlu;
        this.an=an;
        this.gen=gen;
        this.descriereScurta=descriereScurta;
        this.poster=poster;
        this.doarPremium=doarPremium;

    }

    public abstract String descriere();
    public abstract String getTip();
    public void adaugaRecenzie(Recenzie r){
        recenzii.add(r);
    }
    public List<Recenzie> getRecenzii(){
        return recenzii;
    }
    public double getNotaMedie(){
        if(recenzii.isEmpty())
            return 0;
        double suma=0;
        int c=0;
        for(Recenzie r:recenzii){
            suma=suma+r.getNota();
            c++;
        }
        return suma/c;
    }
    @Override
    public String toString(){
        return titlu + " (" + an + ")";
    }
}
