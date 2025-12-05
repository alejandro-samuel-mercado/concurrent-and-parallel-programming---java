package punto_dos;

public class Bizcocho {
	private int numBizcocho;
	private String tipoBizcocho;
	private String nombre;

public Bizcocho(int numBizcocho, String tipoBizcocho) {
	this.numBizcocho=numBizcocho;
	this.tipoBizcocho=tipoBizcocho;
	this.nombre="Bizcocho";
}

public int getNumBizcocho() {
	return this.numBizcocho;
}

public String getTipoBizcocho() {
	return this.tipoBizcocho;
}

public String getnombre() {
	return this.nombre;
}


}
