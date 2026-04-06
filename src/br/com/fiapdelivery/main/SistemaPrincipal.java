package br.com.fiapdelivery.main;

import br.com.fiapdelivery.model.Caminhao;
import br.com.fiapdelivery.model.Moto;
import br.com.fiapdelivery.model.Pacote;
import br.com.fiapdelivery.model.Rota;

public class SistemaPrincipal {
	public static void main(String[] args) {
		Caminhao caminhaoSedex = new Caminhao("ABC1234", 1000, 3);
		Pacote pacote1 = new Pacote("BR999", 10.5, "Pendente");
		Rota rota1 = new Rota("Jardim Taboao", pacote1, caminhaoSedex);
		rota1.exibirResumo();
		
		Moto motoShopee = new Moto("WYZ7890", 50, true);
		Pacote pacote2 = new Pacote("JP666", 1.5, "A caminho");
		Rota rota2 = new Rota("Jacarepagua", pacote2, motoShopee);
		rota2.saiuParaEntrega();
	}

}
