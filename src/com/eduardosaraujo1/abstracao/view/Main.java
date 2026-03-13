package com.eduardosaraujo1.abstracao.view;
import com.eduardosaraujo1.abstracao.model.Carro;

public class Main {

	public static void main(String[] args) {
		int total = multiplicar(8, 5);
		System.out.println("Total: "+ total);
		
		Carro carroDoJorge = new Carro();
		carroDoJorge.nomeDoDono = "Jorge";
		carroDoJorge.modelo = "Volkswagen";
		carroDoJorge.ano = 2026;
		carroDoJorge.marca = "Audi";
		carroDoJorge.cc = 3.4;
		carroDoJorge.ac = true;
		
		Carro carroDoEduardo = new Carro();
		carroDoEduardo.nomeDoDono = "Eduardo";
		carroDoEduardo.modelo = "HB20";
		carroDoEduardo.ano = 2020;
		carroDoEduardo.marca = "Fiat";
		carroDoEduardo.cc = 1.5;
		carroDoEduardo.ac = false;
		
		carroDoEduardo.buzinar();
		carroDoJorge.buzinar();
		
	}
	public static Carro criarCarro() {
		 Carro meuCarro = new Carro();
		 meuCarro.marca = "Nissan";
			meuCarro.modelo = "Duster";
			meuCarro.ano = 2016;
			meuCarro.cc = 1.6;
			meuCarro.ac = true;
			
		 return meuCarro; 
	}
	
	public static int multiplicar(int primeiroNumero, int segundoNumero) {
		
		return primeiroNumero * segundoNumero;
	}
}