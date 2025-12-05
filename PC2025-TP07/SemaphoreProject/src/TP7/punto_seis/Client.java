package TP7.punto_seis;

import java.util.concurrent.Semaphore;

public class Client implements Runnable {

	private final int idCliente;
	private int[] sillasDisponibles;
	private final Semaphore clientes, barbero, mutex;
	
	public Client(int idCliente, int[] sillasDisponibles, Semaphore clientes, Semaphore barbero, Semaphore mutex) {
		this.idCliente = idCliente;
		this.sillasDisponibles = sillasDisponibles;
		this.clientes = clientes;
		this.barbero = barbero;
		this.mutex = mutex;		
	}
	
	@Override
	public void run() {
		try {
			System.out.println("| CLIENTE " + idCliente + ": intenta ingresar a la barbería |");
			//Entra a la region crítica.
			mutex.acquire();
			if (sillasDisponibles[0] > 0) {
				sillasDisponibles[0]--;
				System.out.println("| CLIENTE " + idCliente + ": ingresó a la barbería |"
						+ " Lugares disponibles --> " + sillasDisponibles[0] + "/5 |");
				mutex.release();
				//Sale de la region crítica.
				clientes.release();	//Despierta al barbero o se añade a la fila de espera.
				barbero.acquire();	//Espera a que el barbero lo haga pasar a la silla.
				System.out.println("| CLIENTE " + idCliente + ": se retira con el pelo cortado.");
			} else {
				System.out.println("| SIN LUGAR | Cliente " + idCliente + ": se va sin cortarse.");
				mutex.release();
				//Sale de la región crítica.
			}
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}