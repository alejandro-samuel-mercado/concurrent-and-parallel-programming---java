package TP7.punto_seis;


import java.util.concurrent.Semaphore;

public class Barber implements Runnable {

	private int[] sillasDisponibles;
	private final Semaphore cliente, barbero, mutex;
	
	public Barber(Semaphore cliente, Semaphore barbero, Semaphore mutex, int[] sillasDisponibles) {
		this.cliente = cliente;
		this.barbero = barbero;
		this.mutex = mutex;
		this.sillasDisponibles = sillasDisponibles;
	}
	
	@Override
	public void run() {
		while (true) {
			try {
				System.out.println("| BARBERO: esperando que alguien me despierte |");
				//Espera que algun cliente lo despierte.
				cliente.acquire();
				System.out.println("| BARBERO: Llegó un cliente |");
				//Entra a la region crítica.
				mutex.acquire();
				sillasDisponibles[0]++;	//El cliente pasa de la fila de espera y libera un lugar.
				barbero.release();	//El cliente pasa a la silla a cortarse el pelo.
				System.out.println("| BARBERO: cliente pasa a cortarse |");
				mutex.release();
				System.out.println("| BARBERO: cortando a cliente |");
				Thread.sleep(2000);
				cliente.release();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}			
	}
}
