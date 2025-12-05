package com.figuras.interfaces;

public class Cuadrilatero implements Forma {
	private double base;
	private double altura;
	private String nombreForma = "Cuadrilátero";

	public Cuadrilatero(String nombreForma, double base, double altura) {
		this.nombreForma = nombreForma;
		this.base = base;
		this.altura = altura;
	}

	@Override
	public double area() {
		return Math.round(base * altura * 100.0) / 100.0;
	}

	@Override
	public double perimetro() {
		return Math.round(2 * (base + altura) * 100.0) / 100.0;
	}

	@Override
	public String getNombreForma() {
		return nombreForma;
	}
}
