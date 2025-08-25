package br.engen.micheletti.thor;

import java.util.ArrayList;
import java.util.List;

public abstract class Ser {
    private String nome;
    private Boolean vivo; 
    private String moradia;
    private List<Ser> filhos = new ArrayList<>();


    public String getNome() {
        return nome;
    }
    public List<Ser> getFilhos() {
        return filhos;
    }
    public void setFilhos(List<Ser> filhos) {
        this.filhos = filhos;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public Boolean getVivo() {
        return vivo;
    }
    public void setVivo(Boolean vivo) {
        this.vivo = vivo;
    }
    public String getMoradia() {
        return moradia;
    }
    public void setMoradia(String moradia) {
        this.moradia = moradia;
    }

}
