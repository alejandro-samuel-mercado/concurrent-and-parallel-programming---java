package tp6.punto_uno;

import java.util.concurrent.Semaphore;

public class CapacityParking {

	private final Semaphore places;
	private final int maxCapacity;

	public CapacityParking(int maxCapacity) {
		this.places = new Semaphore(maxCapacity, true);
		this.maxCapacity = maxCapacity;
	}

	public void park(Vehicle vehicle) {
		try {
			//System.out.println(vehicle.viewData() + " está esperando un lugar..."); // en caso de usar una fila de espera
			places.acquire();
			System.out.println(vehicle.viewData() + " consiguió lugar para estacionar.");

		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	public void unPark(Vehicle vehicle) {

		places.release();
		System.out.println("----------------------------");
		System.out.println(vehicle.viewData() + " dejó el lugar donde estaba estacionado.");
		System.out.println("----------------------------");
	}

	public int getCurrentCapacity() {
		return this.maxCapacity - places.availablePermits();

	}

	public int getMaxCapacity() {
		return maxCapacity;
	}

	public boolean isMaxCapacity() {
		return places.availablePermits() < 1;
	}

}
