package tp6.punto_cuatro;

import java.util.concurrent.Semaphore;
import java.util.*;

public class Main {
	static Random random = new Random();

	public static void main(String[] args) {
		
		Queue<Client> entryQueue=new LinkedList<>();
		Queue<Client> shoopingQueue= new LinkedList<>();
		
		int idClient=1;
		CashRegister cashRegister1=new CashRegister(1);
		CashRegister cashRegister2=new CashRegister(2);
		CashRegister cashRegister3=new CashRegister(3);
		
		
		Semaphore shoopinsCart=new Semaphore(15);
		
		while(true) {
			int arrivalTime=random.nextInt(500-300)+300;
			
			try {
			Thread.sleep(arrivalTime);
			Client client=new Client(idClient,entryQueue,shoopingQueue,cashRegister1,cashRegister2,cashRegister3,shoopinsCart);
			client.start();
			}catch (InterruptedException e) {
		        Thread.currentThread().interrupt();
		    }
			
			idClient++;
		}

	}

}
