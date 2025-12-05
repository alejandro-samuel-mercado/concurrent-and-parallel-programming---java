package TP7.punto_seis_version2;

import java.util.LinkedList;
import java.util.concurrent.Semaphore;

public class Main {

	public static void main(String[] args) {

		LinkedList<Client> clientsQueue = new LinkedList<>();

		Semaphore barberSemaphore = new Semaphore(1);
		Semaphore barberWakeSemaphore = new Semaphore(1);
		Semaphore chairs = new Semaphore(10);

		int idClient = 0;

		Thread barber = new Thread(new Barber(chairs, clientsQueue, barberSemaphore, barberWakeSemaphore));
		barber.start();

		while (true) {
			try {
				Thread.sleep((int) (Math.random() * 10000) + 1000); // Cada cliente llega cada cierto tiempo
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
			}
			Thread clientThread = new Thread(new Client(idClient++, chairs, clientsQueue,barberSemaphore, barberWakeSemaphore));
			clientThread.start();
		}
	}

}
