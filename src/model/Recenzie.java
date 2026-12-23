package model;

import exception.NotaInvalidaException;

public class Recenzie {
    private Utilizator utilizator;
    private Continut continut;
    private int nota;
    private String comentariu;

    public Recenzie(Utilizator utilizator,Continut continut,int nota,String comentariu) throws NotaInvalidaException {
        if(nota<1 || nota>10)
            throw new NotaInvalidaException("Nota trebuie sa fie intre 1 si 10");
        this.utilizator=utilizator;
        this.continut=continut;
        this.nota=nota;
        this.comentariu=comentariu;
    }

    public Utilizator getUtilizator(){
        return this.utilizator;
    }

    public Continut getContinut(){
        return this.continut;
    }

    public int getNota(){
        return this.nota;
    }

    public String getComentariu(){
        return this.comentariu;
    }
}
