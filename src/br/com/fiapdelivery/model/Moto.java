package br.com.fiapdelivery.model;

public class Moto extends Veiculo{
    private boolean temBau;

    public Moto(String placa, double capacidadePeso, boolean temBau) {
        super(placa, capacidadePeso);    
        this.setTemBau(temBau);
    }

    public boolean getTemBau() {
        return this.temBau;
    }

    private void setTemBau(boolean temBau){
        this.temBau = temBau;
    }
}
