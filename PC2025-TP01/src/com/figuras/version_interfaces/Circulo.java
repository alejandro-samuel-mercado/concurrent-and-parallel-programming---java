package com.figuras.interfaces;

public class Circulo implements Forma {
	private double radio;
	private String nombreForma;

	public Circulo(String nombre, double radio) {
		this.nombreForma = nombre;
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

	@Override
	public String getNombreForma() {
		return nombreForma;
	}
}
