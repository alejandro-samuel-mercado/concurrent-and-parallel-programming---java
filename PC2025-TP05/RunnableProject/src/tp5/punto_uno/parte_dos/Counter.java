package tp5.punto_uno.parte_dos;

public class Counter {
	private int count;

	public Counter(int count) {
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
