package tp5.punto_dos;

public class ParkingLot {

	private int currentCapacity;
	private final int maxCapacity;

	public ParkingLot(int maxCapacity) {
		this.maxCapacity = maxCapacity;
		this.currentCapacity = 0;
	}

	public void parked() {
		synchronized (this) {
			  if (currentCapacity < maxCapacity) {
		            currentCapacity++;
		        }
		}
	}

	public void unparked() {
		synchronized (this) {
		    if (currentCapacity > 0) {
	            currentCapacity--;
	        }
		}
	}

	public int getCurrentCapacity() {
		synchronized (this) {
			return currentCapacity;
	}
	
	}

	public int getMaxCapacity() {
		return maxCapacity;
	}

}
