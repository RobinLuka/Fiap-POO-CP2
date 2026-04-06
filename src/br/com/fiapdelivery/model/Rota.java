package br.com.fiapdelivery.model;

public class Rota {
	private String destino;
	
	private Pacote pedido;
	private Veiculo veiculoUtilizado;

	public Rota(String destino, Pacote pedido, Veiculo veiculoUtilizado) {
		this.destino = destino;
	    this.pedido = pedido;
	    this.veiculoUtilizado = veiculoUtilizado;
	        
	    System.out.println("Novo pacote solicitado para: " + this.destino);
	    }

	public void exibirResumo() {
	    System.out.println("\n--- RESUMO DA VIAGEM ---");
	    System.out.println("Destino: " + this.destino);
	        
	    System.out.println("Pacote: " + this.pedido.getCodigo());
	    System.out.println("Placa do Veiculo: " + this.veiculoUtilizado.getPlaca());
	    System.out.println("------------------------\n");
		}
	    
	// Getters
	public String getDestino() { return this.destino; }
	public Pacote getPedido() { return this.pedido; }
	public Veiculo getVeiculoUtilizado() { return this.veiculoUtilizado; }
	
	
	public void saiuParaEntrega() {
	System.out.println("Levando pacote " + pedido.getCodigo() + " no veiculo de placa " + veiculoUtilizado.getPlaca() + " para " + getDestino());
	}
}
