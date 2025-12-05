package tp5.punto_cuatro;

import java.util.Random;

public class Main {
	static Random random=new Random();

	public static void main(String[] args) {
		
		  long startTime = System.currentTimeMillis();
		  
		Matrix matrixA = new Matrix(20,15);
		Matrix matrixB = new Matrix(15,20);
		Matrix matrixC = new Matrix(20,20);
		
		loadInMatrix(matrixA);
		loadInMatrix(matrixB);
		
        System.out.println("Matriz A (20x15):");
		matrixA.show();
		System.out.println("-------------------");

	    System.out.println("Matriz B (15x20):");
		matrixB.show();
		
		Thread[][] threads = new Thread[20][20];
		
		for (int i = 0; i <20; i++) {
			for (int j = 0; j < 20; j++) {
				threads[i][j] = new Thread(new CalculoConcurrente(matrixA, matrixB, matrixC, i, j));
				threads[i][j].start();
			}
		}
		
		
		for (int i = 0; i < 20; i++) {
			for (int j = 0; j <20; j++) {
				try {
					threads[i][j].join();
				} catch (InterruptedException e) {
				
					e.printStackTrace();
				}
			}
		}
		
		long endTime = System.currentTimeMillis();
		
		System.out.println("-------------------");
		System.out.println("Matriz C (Resultado):");
		matrixC.show();
		
		System.out.println("Tiempo de ejecución: " + (endTime - startTime) + " ms");
	}
	
	
	public static void loadInMatrix(Matrix matrix) {
		for (int i = 0; i < matrix.size(); i++) {
			for (int j = 0; j < matrix.size(i); j++) {
				int randomValue = random.nextInt(5, 16);
				matrix.setValue(i, j, randomValue);
			}
		}
	}
	
}
