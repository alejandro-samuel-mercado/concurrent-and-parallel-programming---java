package com.sistema.bancario;

public interface OperacionesComunes {
	String[] servicio = { "Internet", "Telefono", "Cable" };
	String empresa = "Claro";
	String moneda = "ARS";

	abstract public void pagarServicio(double monto);

	abstract public void cambiarAlias(String nuevoAlias);

}
