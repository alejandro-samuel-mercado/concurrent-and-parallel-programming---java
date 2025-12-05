package tp6.punto_tres.inciso_b;

import java.util.concurrent.Semaphore;


public class Booth {
	
	private Semaphore booth;
	private String name;
	
	public Booth( String name, int quantity) {
		this.booth=new Semaphore(quantity,true);
		this.name=name;
		
	}
	
	
	public void acquireBooth(Object vehicle) {
		Vehicle v = (Vehicle) vehicle;

		try {
			booth.acquire();
			System.out.println("El cliente con el vehículo-->" +v.viewData() + " está siendo atendido en la cabina ("+ this.name +")");
			int tiempoAtencion = (int)(Math.random() * 3000) + 1000; 
			Thread.sleep(tiempoAtencion);
			System.out.println("El cliente con el vehículo-->" +v.viewData() + " terminó de ser atendido en la cabina (" + this.name+")");
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}finally {
			booth.release(); 
        }
		
	}
	
	public void releaseBooth() {
		booth.release();
	}
	
	
	
	

}
