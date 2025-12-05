package com.figuras.abstraccion;

public class Cuadrilatero extends Forma {
	private double base;
	private double altura;

	public Cuadrilatero(double base, double altura) {
		super("Cuadrilátero");
		this.base = base;
		this.altura = altura;
	}

	@Override
	public double area() {
		return Math.round(base * altura * 100.00) / 100.0;
	}

	@Override
	public double perimetro() {
		return Math.round(2 * (base + altura) * 100.00) / 100.0;
	}

}
