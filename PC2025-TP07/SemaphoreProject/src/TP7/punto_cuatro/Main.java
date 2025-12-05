package TP7.punto_cuatro;

import java.util.concurrent.Semaphore;

public class Main {

	public static void main(String[] args) {
		
		Semaphore semaphore = new Semaphore(0);
		ThreadS threadS = new ThreadS(semaphore);
		ThreadR threadR = new ThreadR(semaphore);
		
		threadS.start();
		threadR.start();

	}

}
