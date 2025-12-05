package tp5.punto_cuatro;

public class CalculoConcurrente extends Operaciones implements Runnable {
private Matrix matrixA;
private Matrix matrixB;
private Matrix matrixC;
private int row;
private int column;
	
	public CalculoConcurrente(Matrix matrixA, Matrix matrixB,Matrix matrixC, int row, int column) {
		this.matrixA = matrixA;
		this.matrixB = matrixB;
		this.matrixC = matrixC;
		this.row = row;
		this.column= column;
		
	}
	
	
	public void run() {
	
		int sum=0;
			
		 for (int k = 0; k < matrixA.size(0); k++) { 
	            int valorA = matrixA.getValue(row, k).intValue();
	            int valorB = matrixB.getValue(k, column).intValue();
	            sum += valorA * valorB;
	        }
		 
		double newElement = SumRootN(sum);		
			
			synchronized(matrixC) {		
				matrixC.setValue(row, column, newElement);
			}
		
	}
	
}
