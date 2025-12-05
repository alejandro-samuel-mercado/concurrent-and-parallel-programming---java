package tp6.punto_uno;

import java.util.concurrent.Semaphore;

public class Entrance {

    private final Semaphore sem;
    private final String name;
    
    public Entrance(int permits, String name) {
        this.sem = new Semaphore(permits);
        this.name = name;
    }

	public void use(Object vehicle) {
		Vehicle v = (Vehicle) vehicle;


		try {
			sem.acquire();
			System.out.println(v.viewData() + " está entrando por la entrada("+ this.name +")...");
			Thread.sleep(3000);
			System.out.println(v.viewData() + " terminó de entrar por la entrada(" + name+")");
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}finally {
            sem.release(); 
        }
	}
}
