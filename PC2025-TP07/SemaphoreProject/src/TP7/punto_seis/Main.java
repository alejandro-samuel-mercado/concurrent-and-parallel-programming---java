package TP7.punto_seis;

import java.util.concurrent.Semaphore;

public class Main {

	public static Semaphore barbero = new Semaphore(0), cliente = new Semaphore(0), mutex = new Semaphore(1);
	public static int[] sillasDisponibles = {5};
	
	public static void main(String[] args) {
		
		int id = 1;
		Thread hiloBarbero = new Thread(new Barber(cliente, barbero, mutex, sillasDisponibles));
		hiloBarbero.start();
		while (true) {
			Thread hiloCliente = new Thread(new Client(id, sillasDisponibles, cliente, barbero, mutex));
			try {
				Thread.sleep(1000);				
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			hiloCliente.start();
			System.out.println("| Llegó el cliente " + id);
			id++;
		}		
	}
}
