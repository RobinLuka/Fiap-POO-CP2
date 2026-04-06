package br.com.fiapdelivery.model;

public class Veiculo {
	private String placa;
	private double capacidadePeso;
	
	public Veiculo(String placa, double capacidadePeso) {
        this.setPlaca(placa);
        this.setCapacidadePeso(capacidadePeso);
        System.out.println("O veículo de placa " + this.placa + " tem capacidade de " + this.capacidadePeso + "Kg.");
    }

    // Getters
    public String getPlaca() {
        return this.placa;
    }

    public double getCapacidadePeso() {
        return this.capacidadePeso;
    }

    // Setters
    private void setPlaca(String novaPlaca) {
        // A placa não pode ser nula nem vazia
        if (novaPlaca != null && !novaPlaca.trim().isEmpty()) {
            this.placa = novaPlaca;
            System.out.println("A placa agora é " + this.placa);
        } else {
            System.out.println("A placa informada é inválida!");
        }
    }
    
    private void setCapacidadePeso(double capacidadePeso) {
    	this.capacidadePeso = capacidadePeso;
    }
}

