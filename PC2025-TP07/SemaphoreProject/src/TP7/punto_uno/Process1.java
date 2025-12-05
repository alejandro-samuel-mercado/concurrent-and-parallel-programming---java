package TP7.punto_uno;

import java.util.concurrent.Semaphore;

public class Process1 extends Thread{
	private Semaphore sem1;
	private Semaphore sem2;
	private SharedVariable x;

public Process1(Semaphore sem1, Semaphore sem2, SharedVariable x) {
	this.sem1 = sem1;
	this.sem2 = sem2;
	this.x = x;
}

public void run() {
	try {
		sem2.acquire();
		sem1.acquire();
		int newValue= this.x.getX()*2;
		this.x.setX(newValue);
		System.out.println("Proceso Uno: "+this.x.getX());
		
	}catch (InterruptedException e) {
		e.printStackTrace();
	}
	finally {
		sem1.release();
	}
}



}
