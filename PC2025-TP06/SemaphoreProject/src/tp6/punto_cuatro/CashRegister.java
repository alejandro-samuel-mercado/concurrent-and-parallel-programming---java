package tp6.punto_cuatro;

import java.util.Random;
import java.util.concurrent.Semaphore;

public class CashRegister {
	private Semaphore checkoutSemaphore;
	private int numberId;
	private Random random;
	
	public CashRegister(int numberId) {
		this.checkoutSemaphore=new Semaphore(1);
		this.numberId=numberId;
		this.random=new Random();
		
	}
	
	
	
	public void use(Client client) {
		try {
			checkoutSemaphore.acquire();
			System.out.println(client.viewData() + " está pagando en la caja("+ this.numberId +")...");
			//int timePayment=random.nextInt(24000-12000)+120000;
			int timePayment=random.nextInt(40000-10000)+10000;
			Thread.sleep(timePayment);
			System.out.println(client.viewData() + " terminó de pagar en la caja(" + this.numberId +")");
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}finally {
			checkoutSemaphore.release(); 
        }
	}
	
	
	public boolean isAvailable() {
		
		synchronized(this){
		return this.checkoutSemaphore.availablePermits()!=0;
		}
	}
	
	
	

}
