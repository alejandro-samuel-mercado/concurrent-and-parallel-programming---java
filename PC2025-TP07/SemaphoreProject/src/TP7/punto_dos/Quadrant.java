package TP7.punto_dos;

import java.util.concurrent.Semaphore;

public class Quadrant {
	private Semaphore sem;
	private String name;
	
	public Quadrant(String name) {
		this.name = name;
		this.sem = new Semaphore(1);
	}
	
	public String getName() {
		return name;
	}
	
	public boolean tryAcquire() {
		return sem.tryAcquire();
	}
	
	public void acquire() throws InterruptedException {
		sem.acquire();
	}
	
	public void release() {
		sem.release();
	}
	
	public Semaphore getSem() {
		synchronized(sem) {
				return sem;
		}	
	}
	
	
}
