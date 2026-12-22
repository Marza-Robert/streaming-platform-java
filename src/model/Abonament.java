package model;
import java.time.LocalDate;

public class Abonament {
    private TipAbonament tip;
    private double pret;
    private LocalDate dataExpirare;

    public Abonament(TipAbonament tip,double pret,LocalDate data){
        this.tip=tip;
        this.pret=pret;
        this.dataExpirare=data;
    }

    public void setTip(TipAbonament tip){
        this.tip=tip;
    }
    public void setPret(double pret){
        this.pret=pret;
    }
    public void setDataExpirare(LocalDate data){
        this.dataExpirare=data;
    }

    public TipAbonament getTip(){
        return this.tip;
    }
    public double getPret(){
        return this.pret;
    }
    public LocalDate getDataExpirare(){
        return this.dataExpirare;
    }

    public boolean permiteAcces(Continut c){
        if(c.isDoarPremium()&&this.tip==TipAbonament.BASIC)
            return false;
        return true;
    }
}
