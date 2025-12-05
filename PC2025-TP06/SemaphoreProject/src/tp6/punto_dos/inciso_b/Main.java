package tp6.punto_dos.inciso_b;

import java.util.concurrent.Semaphore;

public class Main {

	public static void main(String[] args) {
		
		int sleepTime = 5000;

		Thread[] threads = new Thread[10];
		Semaphore semaphore = new Semaphore(3);
		
		for (int i = 0; i < 10; i++) {
			threads[i] = new Semaforo("Thread-" + (i + 1),sleepTime,semaphore );
			threads[i].start();
		}
		
		try {
			for (Thread thread : threads) {
				thread.join();
			}
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}
		
	}

}
