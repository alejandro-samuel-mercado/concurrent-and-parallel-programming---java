package tp6.punto_cuatro;

import java.util.Queue;
import java.util.Random;
import java.util.concurrent.Semaphore;

public class Client extends Thread {
	private int idClient;
	private Random random;
	private CashRegister cashRegister1;
	private CashRegister cashRegister2;
	private CashRegister cashRegister3;
	private Semaphore shoopinsCart;

	private final Queue<Client> entryQueue; // Cola para la entrada al supermercado
	private final Queue<Client> shoopingQueue; // Cola para comprar

	public Client(int id, Queue<Client> entryQueue, Queue<Client> shoopingQueue, CashRegister cashRegister1,
			CashRegister cashRegister2, CashRegister cashRegister3, Semaphore shoopinsCart) {
		this.idClient = id;
		this.entryQueue = entryQueue;
		this.shoopingQueue = shoopingQueue;
		this.shoopinsCart = shoopinsCart;
		this.random = new Random();
		this.cashRegister1 = cashRegister1;
		this.cashRegister2 = cashRegister2;
		this.cashRegister3 = cashRegister3;
	}

	public void run() {
		synchronized (entryQueue) {
			entryQueue.add(this);
			System.out.println("El cliente(" + this.idClient + ") se unió a la fila para entrar al supermercado. ");
			System.out.println("------ Fila actual -----");
			for (Client client : entryQueue) {
				System.out.println("Cliente(" + client.getId() + ")");
			}
			System.out.println("------------------");
		}
		try {

			boolean waitEntry = false;
			while (true) {
				synchronized (entryQueue) {
					if (entryQueue.peek() == this) {
						if (shoopinsCart.availablePermits() != 0) {
							shoopinsCart.acquire();
							entryQueue.poll();
							System.out.println("Cliente(" + this.idClient + ") agarró un carrito y dejó la fila");
							break;
						} else {
							if (waitEntry == false) {
								System.out.println("-------No hay carritos disponibles. El cliente(" + this.idClient
										+ ") se queda esperando... --------");
								waitEntry = true;
							}
						}

					}
				}
				Thread.sleep(1000);

			}

			System.out.println("El cliente(" + this.idClient + ")  está comprando");
			// int timeShooping = random.nextInt(420000 - 240000) + 240000;
			int timeShooping = random.nextInt(120000 - 60000) + 60000;
			Thread.sleep(timeShooping);
			System.out.println("El cliente(" + this.idClient + ")  terminó de comprar y está yendo a pagar");

			synchronized (shoopingQueue) {
				shoopingQueue.add(this);
				System.out.println("El cliente(" + this.idClient + ") se unió a la fila para pagar.");
			}

			boolean waitShooping = false;
			while (true) {

				synchronized (shoopingQueue) {
					if (shoopingQueue.peek() == this) {
						try {
							// Intentar usar cualquier caja disponible
							if (cashRegister1.isAvailable()) {
								shoopingQueue.poll();

								cashRegister1.use(this);
								break;
							} else if (cashRegister2.isAvailable()) {
								shoopingQueue.poll();

								cashRegister2.use(this);
								break;
							} else if (cashRegister3.isAvailable()) {
								shoopingQueue.poll();

								cashRegister3.use(this);
								break;
							} else {
								if (!waitShooping) {
									System.out.println("El cliente(" + this.idClient
											+ ") está esperando a que una caja se libere");
									waitShooping = true;
								}
							}
						} catch (Exception e) {
							// Si algo falla, volver a encolar
							synchronized (shoopingQueue) {
								if (!shoopingQueue.contains(this)) {
									shoopingQueue.add(this);
								}
							}
							
						}
					}
				}

				Thread.sleep(1000);

			}

		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		} finally {
			shoopinsCart.release();
			System.out.println(
					"El cliente(" + this.idClient + ")" + "dejó el carrito libre y se retira del supermercado");

		}

	}

	public String viewData() {
		return "Cliente (" + this.idClient + ")";
	}

	public long getId() {
		return this.idClient;
	}

}
