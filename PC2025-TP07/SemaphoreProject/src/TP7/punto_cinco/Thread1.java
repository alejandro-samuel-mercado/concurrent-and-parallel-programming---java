package TP7.punto_cinco;

import java.util.concurrent.Semaphore;

public class Thread1 extends Thread{
	private String firstWord;
	private String secondWord;
	private Semaphore sem1;
	private Semaphore sem3;
	
	public Thread1(Semaphore sem1,Semaphore sem3, String firstWord, String secondWord) {
		this.sem1 = sem1;
		this.sem3 = sem3;
		this.firstWord =firstWord;
		this.secondWord = secondWord;
	}
	
	@Override
	public void run() {
		System.out.println(this.firstWord);
		sem1.release();
		try {
			sem3.acquire();
			System.out.println(this.secondWord);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}



	}
	
}
