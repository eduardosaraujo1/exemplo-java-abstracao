package com.eduardosaraujo1.abstracao.model;

public class Carro {
	public String nomeDoDono;
	public String marca;
	public String modelo;
	public int ano;
	public double cc;
	public boolean ac;

	
	public void ligar() {
		System.out.println("Ligando..");
		System.out.println("Ligado!");
	}
	public void desligar () {
	    System.out.println("Desligado!");
	}
	public void buzinar() {
		System.out.println(nomeDoDono + " Bi Bi Bi Bi");
	}
	public void apresentar() {
		System.out.println("Carro{\n"
				+ "Marca: " + this.marca + ",\n"
				+ "Modelo: " + this.modelo + ",\n"
				+ "Ano: " + this.ano + ",\n"
				+ "Motor: " + this.cc + ",\n"
				+ "AC: " + this.ac+ ",\n"
				);
	}
}
