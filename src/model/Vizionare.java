package model;
import java.time.LocalDate;

public class Vizionare {
    private Continut continut;
    private Vizionabil redat;
    private LocalDate data;

    public Vizionare(Continut continut,Vizionabil redat){
        this.continut=continut;
        this.redat=redat;
        this.data=LocalDate.now();
    }

    public Continut getContinut(){
        return this.continut;
    }

    public Vizionabil getRedat(){
        return this.redat;
    }

    public LocalDate getData(){
        return this.data;
    }
}
