package punto_cinco;

public class Main {

	public static void main(String[] args) {
		
		//------ Inciso a -------
		
	
		long inicio = System.currentTimeMillis();
		
		for (int i=1; i<=20; i++) {
			double resultadoI=SumRootN(i);
			System.out.println("Resultado"+ i + ": "+ resultadoI);
		}
		
		long fin = System.currentTimeMillis();
		long tiempo = fin - inicio;
		
		System.out.println("Tiempo de ejecución: " + tiempo + " ms");
		
		
		//------ Inciso b ---------
		/*long inicio = System.currentTimeMillis();
		
		Thread[] hilos= new Thread[20];
		
		for (int i=0; i<20; i++) {
			hilos[i]= new ThreadSumRoot(i+1);
			
			hilos[i].start();
		}
		
		try {
			for (Thread hilo: hilos) {
			hilo.join();
			}
		} catch(InterruptedException e) {
			e.printStackTrace();
			}
		
		
		 long fin = System.currentTimeMillis();
	     long tiempo = fin - inicio;
	        
	        System.out.println("Tiempo de ejecución concurrente: " + tiempo + " ms");
		*/
		}
	
	
	public static double SumRootN(int root) {
		double result= 0;
		for (int i=0; i<10000000; i++) {
			result += Math.exp(Math.log(i) / root);
		}
		return result;
	}

}
