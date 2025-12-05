package tp6.punto_tres.inciso_a;

public class Cabinas {

	private int currentCapacity;
	private int used;

	public Cabinas(int initialQuantity) {
		this.used = 0;
		this.currentCapacity= initialQuantity;
	}

	public void ocuppy() {
		synchronized (this) {
			if (this.used < currentCapacity) {
				this.used++;
				
			}
		}
	}

	public void release() {
		synchronized (this) {
			if (this.used > 0) {
				this.used--;
				 
			}
		}
	}

	public int getCurrentCapacity() {
		synchronized (this) {
			return this.currentCapacity;
		}

	}
	
	
	public void incrementCurrentCapacity() {
		this.currentCapacity++;
	}
	
	public int getUsed() {
		synchronized (this) {
			return this.used;
		}

	}

}
