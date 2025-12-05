package TP7.punto_seis_version2;

import java.util.LinkedList;
import java.util.concurrent.Semaphore;

public class Barber implements Runnable {

	LinkedList<Client> clientsQueue;
	private Semaphore availableBarberSemaphore;
	private Semaphore wakeBarberSemaphore;
	private Semaphore chairs;

	public Barber(Semaphore chairs, LinkedList<Client> clientsQueue, Semaphore availableBarberSemaphore,
			Semaphore wakeBarberSemaphore) {
		this.chairs = chairs;
		this.clientsQueue = clientsQueue;
		this.availableBarberSemaphore = availableBarberSemaphore;
		this.wakeBarberSemaphore = wakeBarberSemaphore;

	}

	@Override
	public void run() {
		try {

			while (true) {

				Client client = null;

				synchronized (clientsQueue) {
					if (clientsQueue.isEmpty()) {
						wakeBarberSemaphore.acquire();

					} else {
						client = clientsQueue.pollFirst();
					}
				}

				if (wakeBarberSemaphore.availablePermits() == 0) {
					System.out.println("Como no hay nadie. El barbero se durmió....");
					wakeBarberSemaphore.acquire();
				}

				this.chairs.release();
				serveClient(client);

				Thread.sleep(1000);
			}
		} catch (Exception error) {
			Thread.currentThread().interrupt();
		}

	}

	public void serveClient(Client client) {
		try {
			this.availableBarberSemaphore.acquire();
			System.out.println("El cliente (" + client.getIdClient() + ") está siendo atendido..");
			Thread.sleep((int) ((Math.random() * 15000)) + 5000);
			System.out.println("El cliente (" + client.getIdClient() + ") fue atendido y está saliendo..");

		} catch (Exception e) {

		} finally {
			this.availableBarberSemaphore.release();
		}

	}

}
