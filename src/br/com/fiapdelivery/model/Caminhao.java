package br.com.fiapdelivery.model;

public class Caminhao extends Veiculo{
	private int quantidadeEixos;

    public Caminhao(String placa, double capacidadePeso, int quantidadeEixos) {
        super(placa, capacidadePeso); 

        this.setQuantidadeEixos(quantidadeEixos);
    }

    // Getters e Setters
    public int getQuantidadeEixos() {
        return this.quantidadeEixos;
    }

    private void setQuantidadeEixos(int quantidadeEixos) {
        this.quantidadeEixos = quantidadeEixos;
    }
}