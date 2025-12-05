package TP7.punto_cuatro;

import java.util.concurrent.Semaphore;

public class ThreadR extends Thread {

	Semaphore semaphore;

	public ThreadR(Semaphore semaphore) {
		this.semaphore = semaphore;

	}

	@Override
	public void run() {
		try {
			System.out.println("ThreadR: Ejecutando R1.");
			Thread.sleep(2000);
		} catch (InterruptedException e) {

			e.printStackTrace();
		} finally {
			System.out.println("ThreadR:Finalizó R1. Liberando semáforo.");
			semaphore.release();
		}
		try {
			System.out.println("ThreadR: Ejecutando R2");
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("ThreadR: Finalizó R2.");
	}

}
