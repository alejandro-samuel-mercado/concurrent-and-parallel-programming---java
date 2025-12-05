package tp6.punto_dos.inciso_a;

import java.util.concurrent.Semaphore;

public class Semaforo  extends Thread{
	
	private String threadName;
	private int sleepTime;
	static Semaphore sem= new Semaphore(3); 

	public Semaforo(String name, int sleepTime) {
		this.threadName = name;
		this.sleepTime = sleepTime;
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