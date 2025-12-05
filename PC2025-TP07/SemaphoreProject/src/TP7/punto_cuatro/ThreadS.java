package TP7.punto_cuatro;

import java.util.concurrent.Semaphore;

public class ThreadS extends Thread {

	Semaphore semaphore;

	public ThreadS(Semaphore semaphore) {
		this.semaphore = semaphore;

	}

	@Override
	public void run() {
		try {
			System.out.println("ThreadS: Ejecutando S1.");
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		try {
			if (!semaphore.tryAcquire()) {
				System.out.println("Thread S no puede ejecutar S2 hasta que TheadR ejecute R1");
				semaphore.acquire();
			}
			System.out.println("Permiso del semáforo adquirido. ThreadS: Ejecutando S2");
			Thread.sleep(2000);

		} catch (InterruptedException e) {
			e.printStackTrace();
		} finally {
			System.out.println("ThreadS: Finalizó S2. Poniendo el semáforo en 0 nuevamente.");
			semaphore.release();
		}

	}

}
