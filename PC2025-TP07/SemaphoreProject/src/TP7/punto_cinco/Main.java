package TP7.punto_cinco;

import java.util.concurrent.Semaphore;

public class Main {

	public static void main(String[] args) {
		
		Semaphore semaphore1 = new Semaphore(0);
		Semaphore semaphore2 = new Semaphore(0);
		Semaphore semaphore3 = new Semaphore(0);
		
		
		Thread1 thread1 = new Thread1(semaphore1, semaphore3," R ", " OK ");
		Thread2 thread2 = new Thread2(semaphore1, semaphore2, semaphore3," I ", " OK ");
		Thread thread3 = new Thread3(semaphore2, semaphore3," O ", " OK ");
		
		thread1.start();
		thread2.start();
		thread3.start();
		

	}

}
