package br.engen.micheletti.thor;

public abstract class Divindade extends Ser {
    private String fraqueza; 
    private String designacao;
    private String governa; 
    private Mortal icorpora;
    
    public String getFraqueza() {
        return fraqueza;
    }
    public void setFraqueza(String fraqueza) {
        this.fraqueza = fraqueza;
    }
    public String getDesignacao() {
        return designacao;
    }
    public void setDesignacao(String designacao) {
        this.designacao = designacao;
    }
    public String getGoverna() {
        return governa;
    }
    public void setGoverna(String governa) {
        this.governa = governa;
    }
    public Mortal getIcorpora() {
        return icorpora;
    }
    public void setIcorpora(Mortal icorpora) {
        this.icorpora = icorpora;
    } 
}
