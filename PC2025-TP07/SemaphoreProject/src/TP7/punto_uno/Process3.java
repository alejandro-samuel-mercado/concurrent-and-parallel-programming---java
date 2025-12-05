package TP7.punto_uno;

import java.util.concurrent.Semaphore;

public class Process3 extends Thread{
	private Semaphore sem1;
	private Semaphore sem2;
	private SharedVariable x;

public Process3(Semaphore sem1, Semaphore sem2, SharedVariable x) {
	this.sem1 = sem1;
	this.sem2 = sem2;
	this.x = x;
}

public void run() {
	try {
		sem1.acquire();
		int newValue= this.x.getX()+3;
		this.x.setX(newValue);
		System.out.println("Proceso tres: "+this.x.getX());
		
	}catch (InterruptedException e) {
		e.printStackTrace();
	}
	finally {
		sem2.release();
		sem1.release();
	}
}

}
