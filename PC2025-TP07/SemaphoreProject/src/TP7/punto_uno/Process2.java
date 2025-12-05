package TP7.punto_uno;

import java.util.concurrent.Semaphore;

public class Process2 extends Thread{
	private Semaphore sem1;
	private SharedVariable x;

public Process2(Semaphore sem1, SharedVariable  x) {
	this.sem1 = sem1;
	this.x = x;
}

public void run() {
	try {
		sem1.acquire();
		int newValue= this.x.getX()*this.x.getX();
		this.x.setX(newValue);
		System.out.println("Proceso Dos: "+this.x.getX());
		
	}catch (InterruptedException e) {
		e.printStackTrace();
	}
	finally {
		sem1.release();
	}
}

}
