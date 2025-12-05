package TP7.punto_uno;

import java.util.concurrent.Semaphore;

public class Main {

	public static void main(String[] args) {
		Semaphore sem1 = new Semaphore(1);
		Semaphore sem2 = new Semaphore(0);
		SharedVariable x = new SharedVariable(0);

		
		Process1 p1 = new Process1(sem1, sem2, x);
		Process2 p2 = new Process2(sem1, x);
		Process3 p3 = new Process3(sem1, sem2, x);

		p1.start();
		p2.start();
		p3.start();
		
		try {
			p1.join();
			p2.join();
			p3.join();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		
		
		System.out.println("Valor final de x: "+x.getX());
	}

}
