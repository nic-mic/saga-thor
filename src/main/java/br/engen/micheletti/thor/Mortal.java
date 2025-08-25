package br.engen.micheletti.thor;

import java.sql.Date;

public abstract class Mortal extends Ser{
    private Date nasciment;
    private Divindade hospedada;
    
    public Date getNasciment() {
        return nasciment;
    }
    public void setNasciment(Date nasciment) {
        this.nasciment = nasciment;
    }
    public Divindade getHospedada() {
        return hospedada;
    }
    public void setHospedada(Divindade hospedada) {
        this.hospedada = hospedada;
    } 
}
