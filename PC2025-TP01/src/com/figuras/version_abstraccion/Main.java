package com.figuras.abstraccion;

public class Main {

	public static void main(String[] args) {
		Cuadrilatero cuadrilatero = new Cuadrilatero(5, 10);
		System.out.println("Figura: " + cuadrilatero.getNombreForma());
		System.out.println("Área: " + cuadrilatero.area());
		System.out.println("Perímetro: " + cuadrilatero.perimetro());
		System.out.println("=====================================");

		Circulo circulo = new Circulo(7);
		System.out.println("Figura: " + circulo.getNombreForma());
		System.out.println("Área: " + circulo.area());
		System.out.println("Perímetro: " + circulo.perimetro());

	}

}
