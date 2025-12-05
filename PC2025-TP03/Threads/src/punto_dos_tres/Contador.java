package punto_dos_tres;

public class Contador {
private int count;

public Contador(int count) {
	this.count=count;
}

public void incrementCount() {
	this.count++;
}

public void decrementCount() {
	this.count--;
}

public int getCount() {
	return this.count;
}

}
