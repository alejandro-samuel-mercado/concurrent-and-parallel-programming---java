package tp6.punto_dos.inciso_a;

public class Main {

	public static void main(String[] args) {
		
		int sleepTime = 5000;

		Thread[] threads = new Thread[10];
		for (int i = 0; i < 10; i++) {
			threads[i] = new Semaforo("Thread-" + (i + 1),sleepTime );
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
