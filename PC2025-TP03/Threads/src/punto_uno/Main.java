package punto_uno;

public class Main {

	public static void main(String[] args) {

	// --- Sucesiones secuenciales ----
		/*Sucesion_a sucesionX= new Sucesion_a("X");
		Sucesion_a sucesionY= new Sucesion_a("Y");
		
		System.out.println("Sucesión de X: ");
		sucesionX.start();
		
		System.out.println("Sucesión de Y: ");
		sucesionY.start();*/
		
		
		
	// --- Sucesiones con hilos ----
  
		ImprimirX_b hiloX=new ImprimirX_b();
		ImprimirY_b hiloY=new ImprimirY_b();
	
		//Ejecución concurrente
		
		System.out.println("Inicio de la secuencia");
		hiloX.start();
		hiloY.start();
		
	
		try {
            hiloX.join();
            hiloY.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }	
		System.out.println("Fin de la secuencia");
		
		
		//Ejecución secuencial de hilos
		  /*hiloX.start();  
	        
	        try {
	            hiloX.join(); 
	        } catch (InterruptedException e) {
	            e.printStackTrace();
	        }
	      
	        hiloY.start(); 
	        try {
	            hiloY.join(); 
	        } catch (InterruptedException e) {
	            e.printStackTrace();
	        }*/
	}
}
