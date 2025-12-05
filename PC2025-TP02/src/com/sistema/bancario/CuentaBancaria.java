package com.sistema.bancario;

public class CuentaBancaria {
	private long numeroCuenta;
	private long dni;
	private double saldoActual;
	private double interesAnual;
	private String tipoCuenta;
	private static long contadorCuentas = 100001;

	public CuentaBancaria() {
		this.numeroCuenta = generarNumeroCuenta();
		this.dni = 0L;
		this.saldoActual = 0.0;
		this.interesAnual = 0.0;
		this.tipoCuenta = "Cliente";
	}

	public CuentaBancaria(long numeroCuenta, long dni, double saldoActual, double interesAnual, String tipoCuenta) {
		this.numeroCuenta = numeroCuenta;
		this.dni = dni;
		this.saldoActual = saldoActual;
		this.interesAnual = interesAnual;
		this.tipoCuenta = tipoCuenta;
	}

	private long generarNumeroCuenta() {
		contadorCuentas++;
		return contadorCuentas;
	}

	public void actualizarSaldo() {
		double interesDiario = (this.interesAnual / 365) / 100;
		this.saldoActual += this.saldoActual * interesDiario;
	}

	public void depositar(long cantidad) {
		if (cantidad > 0) {
			this.saldoActual += cantidad;
			System.out.println("Se ha depositado " + cantidad + ". Saldo actual	: " + this.saldoActual);
		} else {
			System.out.println("Error: No se puede depositar una cantidad negativa.");
		}
	}

	public void retirar(double cantidad) {
		if (this.saldoActual <= 0) {
			System.out.println("Error: No se puede retirar dinero. No poseé saldo.");
		} else if (cantidad > this.saldoActual) {
			System.out.println("Error: No se puede retirar una cantidad mayor al saldo actual.");
		} else if (cantidad < 0) {
			System.out.println("Error: No se puede retirar una cantidad negativa.");
		} else {
			this.saldoActual -= cantidad;
			System.out.println("Se ha retirado " + cantidad + ". Saldo actual: " + this.saldoActual);
		}
	}

	public void mostrarInformacion() {
		System.out.println("Numero de cuenta: " + this.numeroCuenta);
		System.out.println("DNI: " + this.dni);
		System.out.println("Saldo actual: " + this.saldoActual);
		System.out.println("Interes anual: " + this.interesAnual);
	}

	public long getNumeroCuenta() {
		return numeroCuenta;
	}

	public void setNumeroCuenta(long numeroCuenta) {
		this.numeroCuenta = numeroCuenta;
	}

	public long getDni() {
		return dni;
	}

	public void setDni(long dni) {
		this.dni = dni;
	}

	public double getSaldoActual() {
		return saldoActual;
	}

	public void setSaldoActual(double saldoActual) {
		this.saldoActual = saldoActual;
	}

	public double getInteresAnual() {
		return interesAnual;
	}

	public void setInteresAnual(double interesAnual) {
		this.interesAnual = interesAnual;
	}

	public String getTipoCuenta() {
		return tipoCuenta;
	}

}
