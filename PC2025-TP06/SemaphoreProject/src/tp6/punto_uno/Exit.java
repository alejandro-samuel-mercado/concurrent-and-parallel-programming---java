package tp6.punto_uno;

import java.util.concurrent.Semaphore;

public class Exit {

	private final Semaphore sem;
	private final String name;

	public Exit(int permits, String name) {
		this.sem = new Semaphore(permits);
		this.name = name;
	}

	public void use(Object vehicle) {
		Vehicle v = (Vehicle) vehicle;

		if (vehicle instanceof Car) {
			v = (Car) vehicle;
		}

		else if (vehicle instanceof Van) {
			v = (Van) vehicle;
		}

		try {
			sem.acquire();
			System.out.println(v.viewData() + " está saliendo por la salida(" + this.name + ")...");
			Thread.sleep(3000);
			System.out.println(v.viewData() + " terminó de salir por la salida(" + this.name + ")");
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		} finally {
			sem.release();
		}
	}

}
