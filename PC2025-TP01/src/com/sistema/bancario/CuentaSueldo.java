package com.sistema.bancario;

public class CuentaSueldo extends CuentaBancaria implements OperacionesBancarias {
	private int legajo;
	private String institucion;
	private String beneficios;
	private long CBU;
	private String alias;
	private String nombreUsuario;
	private String contraseña;
	private double tope;
	private static double MAX_TOPE = 15000.0;

	public CuentaSueldo() {
		super();
		this.legajo = 0;
		this.institucion = null;
		this.beneficios = null;
		this.alias = "Sin.Alias";
		this.CBU = 0L;
		this.tope = MAX_TOPE;
		this.nombreUsuario = "mi_cuenta";
		this.contraseña = "password123";
	}

	public CuentaSueldo(long CBU, String alias, String nombreUsuario, String contraseña, Integer legajo,
			String institucion, String beneficios, long numeroCuenta, long dni, double saldoActual, double interesAnual,
			String tipoCuenta) {
		super(numeroCuenta, dni, saldoActual, interesAnual, tipoCuenta);
		this.CBU = validarCBU(CBU);
		this.alias = (alias != null && !alias.isEmpty()) ? alias : "";
		this.nombreUsuario = (nombreUsuario != null && !nombreUsuario.isEmpty()) ? nombreUsuario : "mi_cuenta";
		this.contraseña = (contraseña != null && !contraseña.isEmpty()) ? contraseña : "password123";
		this.legajo = (legajo != null) ? legajo : 0;
		this.institucion = institucion;
		this.beneficios = beneficios;
		this.tope = MAX_TOPE;
	}

	private long validarCBU(long CBU) {
		String cbuStr = String.valueOf(CBU);
		if (cbuStr.length() != 18) {
			System.out.println("Error: El CBU debe tener 18 dígitos.");
			return 0L;
		}
		return CBU;
	}

	private boolean validarTransferencia(double monto) {
		if (monto <= 0) {
			System.out.println("Error: No se puede transferir una cantidad negativa o cero.");
			return false;
		}
		if (monto > getSaldoActual()) {
			System.out.println("Error: No se puede transferir más del saldo actual.");
			return false;
		}
		if (monto > tope) {
			System.out.println("Error: No se puede retirar más del tope establecido de " + tope);
			return false;
		}
		return true;
	}

	public void pagarServicio(double monto) {
		if (monto <= 0) {
			System.out.println("Error: No se puede pagar un servicio con una cantidad negativa o cero.");
			return;
		}
		if (monto > getSaldoActual()) {
			System.out.println("Error: No poseé fondos suficientes.");
			return;
		}

		setSaldoActual(getSaldoActual() - monto);
	}

	public void cambiarAlias(String nuevoAlias) {
		if (nuevoAlias == null || nuevoAlias.isEmpty() || !nuevoAlias.matches("[a-zA-Z0-9]+")) {
			System.out.println("Error: alias inválido.");
			return;
		}
		if (nuevoAlias.equals(this.alias)) {
			System.out.println("Error: El nuevo alias es el mismo que el actual.");
			return;
		}
		this.alias = nuevoAlias;
		System.out.println("Alias cambiado a: " + this.alias);

	}

	public void transferenciaAltoMonto(double monto) {
		if (monto <= 0 || monto < tope || monto > getSaldoActual()) {
			System.out.println("Error en la transferencia de alto monto.");
			return;
		}
		setSaldoActual(getSaldoActual() - monto);

	}

	public void transferir(double monto, long CBUDestino) {
		if (!validarTransferencia(monto)) {
			return;
		}
		long CBUValidado = validarCBU(CBUDestino);
		if (CBUValidado == this.CBU) {
			System.out.println("Error: No se puede transferir a la misma cuenta.");
			return;
		} else {
			setSaldoActual(getSaldoActual() - monto);
			System.out.println("Se ha transferido " + monto + " a la cuenta con CBU: " + CBUValidado);
			System.out.println("Saldo actual: " + getSaldoActual());

		}
	}

	public void transferir(double monto, String alias) {
		if (alias == null || alias.isEmpty() || !alias.matches("[a-zA-Z0-9]+")) {
			System.out.println("Error: alias inválido.");
			return;
		}
		if (!validarTransferencia(monto)) {
			return;
		}
		if (alias.equals(this.alias)) {
			System.out.println("Error: No se puede transferir a la misma cuenta.");
			return;
		} else {
			setSaldoActual(getSaldoActual() - monto);
			System.out.println("Se ha transferido " + monto + " a la cuenta con CBU: " + alias);
			System.out.println("Saldo actual: " + getSaldoActual());
		}
	}

	@Override
	public void retirar(double cantidad) {
		if (cantidad > tope) {
			System.out.println("Error: No se puede retirar más del tope establecido de " + tope);
		} else {
			super.retirar(cantidad);
		}
	}

	public long getCBU() {
		return CBU;
	}

	public void setCBU(long CBU) {
		this.CBU = validarCBU(CBU);
	}

	public String getAlias() {
		return alias;
	}

	public void setAlias(String alias) {
		this.alias = alias;
	}

	public String getNombreUsuario() {
		return nombreUsuario;
	}

	public void setNombreUsuario(String nombreUsuario) {
		this.nombreUsuario = nombreUsuario;
	}

	public String getContraseña() {
		return contraseña;
	}

	public int getLegajo() {
		return legajo;
	}

	public void setLegajo(int legajo) {
		this.legajo = legajo;
	}

	public String getInstitucion() {
		return institucion;
	}

	public void setInstitucion(String institucion) {
		this.institucion = institucion;
	}

	public String getBeneficios() {
		return beneficios;
	}

	public void setBeneficios(String beneficios) {
		this.beneficios = beneficios;
	}
}
