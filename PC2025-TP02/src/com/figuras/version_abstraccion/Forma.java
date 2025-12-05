package com.figuras.abstraccion;

public abstract class Forma {
	String nombreForma;

	public Forma(String nombreForma) {
		this.nombreForma = nombreForma;
	}

	public abstract double area();

	public abstract double perimetro();

	public String getNombreForma() {
		return nombreForma;
	}
}
