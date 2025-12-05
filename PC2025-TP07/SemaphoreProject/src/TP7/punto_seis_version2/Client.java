package TP7.punto_seis_version2;

import java.util.LinkedList;
import java.util.concurrent.Semaphore;

public class Client implements Runnable {

	private int id;
	private Semaphore chairs;
	private LinkedList<Client> clientsQueue;
	private Semaphore availableBarberSemaphore;
	private Semaphore wakeBarberSemaphore;

	public Client(Integer id, Semaphore chairs, LinkedList<Client> clientsQueue, Semaphore availableBarberSemaphore,
			Semaphore wakeBarberSemaphore) {
		this.id = id;
		this.chairs = chairs;
		this.clientsQueue = clientsQueue;
		this.availableBarberSemaphore = availableBarberSemaphore;
		this.wakeBarberSemaphore = wakeBarberSemaphore;

	}

	@Override
	public void run() {
		System.out.println("El cliente(" + this.id + "). Llegó a la barbería");

		try {

			if (chairs.availablePermits() == 0) {
				System.out.println("El cliente(" + this.id + ") se fue porque no hay lugar disponible");
				return;
			}

			Boolean queueIsEmpty;

			synchronized (clientsQueue) {
				queueIsEmpty = clientsQueue.isEmpty();
				clientsQueue.add(this);
				chairs.acquire();
			}

			if (queueIsEmpty) {
				System.out.println("El cliente(" + this.id + ") tiene surte. No hay nadie esperando");

				if (availableBarberSemaphore.tryAcquire()) {
					if (!wakeBarberSemaphore.tryAcquire()) {
						System.out.println("El cliente(" + this.id + "). Despertó al barbero");

						wakeBarberSemaphore.release(2);

					}
					availableBarberSemaphore.release();
				} else {
					System.out.println("El barbero está ocupado. El cliente(" + this.id + ") se sienta a esperar.");
					viewQueueClients();
				}
			} else {
				System.out.println("El cliente(" + this.id + ") se sienta a esperar.");
				viewQueueClients();
			}

		} catch (Exception e) {
			Thread.currentThread().interrupt();

		}
	}

	public void viewQueueClients() {
		synchronized (clientsQueue) {
			System.out.println("-------Fila de espera-------");
			String queue = "[ ";
			for (int i = clientsQueue.size() - 1; i >= 0; i--) {
				queue += "Client " + clientsQueue.get(i).getIdClient() + " -> ";
			}
			queue += "(--Lugar donde el Barbero está atendiendo--) ]";
			System.out.println(queue);
			System.out.println("-----------------------------------");
		}
	}

	public int getIdClient() {
		return this.id;
	}

}