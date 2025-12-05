package tp6.punto_dos.inciso_b;

import java.util.concurrent.Semaphore;

public class Semaforo  extends Thread{
	
	private String threadName;
	private int sleepTime;
	private Semaphore sem; 

	public Semaforo(String name, int sleepTime, Semaphore semaphore) {
		this.threadName = name;
		this.sleepTime = sleepTime;
		this.sem = semaphore;
	}

	@Override
	public void run() {
		try {
			System.out.println(threadName + " está a punto de dormir.");
			sem.acquire();
			System.out.println(threadName + " está durmiendo por " + sleepTime + " millisegundos.");
			Thread.sleep(sleepTime);
			System.out.println(threadName + " ha despertado.");
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}finally {
			sem.release();
		}
	}
}