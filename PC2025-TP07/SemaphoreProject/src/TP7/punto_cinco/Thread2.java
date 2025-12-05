package TP7.punto_cinco;

import java.util.concurrent.Semaphore;

public class Thread2 extends Thread{
	
	private String firstWord;
	private String secondWord;
	private Semaphore sem1;
	private Semaphore sem2;
	private Semaphore sem3;
	
	public Thread2(Semaphore sem1,Semaphore sem2,  Semaphore sem3, String firstWord, String secondWord) {
		this.sem1 = sem1;
		this.sem2 = sem2;
		this.sem3 = sem3;
		this.firstWord =firstWord;
		this.secondWord = secondWord;
	}
	
	@Override
	public void run() {
		try {
			sem1.acquire();
			System.out.println(this.firstWord);
			sem2.release();
			sem3.acquire();
			System.out.println(this.secondWord);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}



	}

}
