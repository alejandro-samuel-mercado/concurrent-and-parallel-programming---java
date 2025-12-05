package punto_dos;

public class Factura {
	private int numFactura;
	private String tipoFactura;
	private String nombre;
	
public Factura(int numFactura,String tipoFactura) {
	this.numFactura=numFactura;
	this.tipoFactura=tipoFactura;
	this.nombre="Bizcocho";
}

public int getNumFactura() {
	return this.numFactura;
}

public String getTipoFactura() {
	return this.tipoFactura;
}

public String getnombre() {
	return this.nombre;
}

}
