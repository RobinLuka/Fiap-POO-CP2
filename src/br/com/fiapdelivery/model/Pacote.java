package br.com.fiapdelivery.model;

public class Pacote {
	private String codigo;
	private double peso;
	private String status;

	public Pacote(String codigo, double peso, String status) {
		this.setCodigo(codigo);
		this.setPeso(peso);
		this.setStatus(status);
		System.out.println("O pacote " + this.codigo + " pesa " + this.peso + "Kg.");
	}
	
	// Getters
	public String getCodigo() { return this.codigo; }
	public double getPeso() { return this.peso; }
	public String getStatus() { return this.status; }
	
	// Setters
	private void setCodigo(String codigo) {	this.codigo = codigo; }
	private void setPeso(double peso) { this.peso = peso; }
	private void setStatus(String status) { this.status = status; }
	
	public void atualizaStatus(String novoStatus) {
		this.setStatus(novoStatus);
	}
}
