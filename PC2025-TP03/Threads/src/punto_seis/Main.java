package punto_seis;
import java.util.Random;

public class Main {

	public static void main(String[] args) {
		int matrizA[][]=new int[100][200]; 
		int matrizB[][]=new int[200][100]; 
		
		Thread [] hilos= new Thread[100];
		
		
		long start= System.currentTimeMillis();
		
		inicializarMatriz(matrizA);
		inicializarMatriz(matrizB);
		
		System.out.println("Matriz A normal:");
		mostrarMatriz(matrizA);
		System.out.println("---------");
		System.out.println("Matriz B normal:");
		mostrarMatriz(matrizB);
		System.out.println("----------------------------------------");
		
		for (int i=0; i<100; i++) {
			hilos[i]= new IntercambiarFilaColumna(matrizA,matrizB,i);
			hilos[i].start();
		}
		
		try {
			for (Thread hilo: hilos) {
			hilo.join();
			
			}
		} catch(InterruptedException e) {
			e.printStackTrace();
			}	
		
		System.out.println("Matriz A intercambiada:");
		mostrarMatriz(matrizA);
		System.out.println("---------");
		System.out.println("Matriz B intercambiada:");
		mostrarMatriz(matrizB);
		System.out.println("----------------------------------------");
		long end= System.currentTimeMillis();
		
		long timeTotal=end-start;
		System.out.println("Tiempo total: "+timeTotal+ "ms");
		
	}
	
	public static void inicializarMatriz(int[][] matriz) {
		 Random random = new Random();
		for (int i=0; i<matriz.length;i++) {
			for (int j=0; j< matriz[i].length;j++) {
				matriz[i][j] = random.nextInt(100) + 1;
			}
		}
	}
	
	
	public static void mostrarMatriz(int[][] matriz) {
			for (int i=0; i<matriz.length;i++) {
					for (int j=0; j< matriz[i].length;j++) {
						System.out.print(matriz[i][j] +" ");	
					}
					System.out.println();
				}
	}
	

}