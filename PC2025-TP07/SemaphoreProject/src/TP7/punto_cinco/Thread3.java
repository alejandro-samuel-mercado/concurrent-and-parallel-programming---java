package TP7.punto_cinco;

import java.util.concurrent.Semaphore;

public class Thread3 extends Thread{
	private String firstWord;
	private String secondWord;
	private Semaphore sem2;
	private Semaphore sem3;
	
	public Thread3(Semaphore sem2,Semaphore sem3, String firstWord, String secondWord) {
		this.sem2 = sem2;
		this.sem3 = sem3;
		this.firstWord =firstWord;
		this.secondWord = secondWord;
	}
	
	@Override
	public void run() {
		try {
			sem2.acquire();
			System.out.println(this.firstWord);
			
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		finally {
			sem3.release();
			sem3.release();
			System.out.println(this.secondWord);
		}



	}
}
