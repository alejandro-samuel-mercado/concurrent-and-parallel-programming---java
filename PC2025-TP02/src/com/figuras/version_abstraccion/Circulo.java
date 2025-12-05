package com.figuras.abstraccion;

public class Circulo extends Forma {
	private double radio;

	public Circulo(double radio) {
		super("Círculo");
		this.radio = radio;
	}

	@Override
	public double area() {
		return Math.round(Math.PI * Math.pow(radio, 2) * 100.0) / 100.0;
	}

	@Override
	public double perimetro() {
		return Math.round(2 * Math.PI * radio * 100.0) / 100.0;
	}
}
