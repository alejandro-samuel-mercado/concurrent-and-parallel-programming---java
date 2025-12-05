package tp5.punto_cuatro;

public class Matrix  {
	private Number[][] matrix;

	 public Matrix(int rows, int columns) {
	       this.matrix = new Number[rows][columns];
	    }	 

	 
	 public Number getValue(int fila, int columna) {
	        return matrix[fila][columna];
	    }
	 
	   public void setValue(int fila, int columna, Number valor) {
	        matrix[fila][columna] = valor;
	    }
	   
	   
	   public int size() {
		   return matrix.length ;
	   }
	   
	   public int size(int fila) {
		   return matrix[fila].length;
	   }
	   
	   public void show() {
	        for (int i = 0; i < matrix.length; i++) {
	            for (int j = 0; j < matrix[i].length; j++) {
	                System.out.print(matrix[i][j] + "\t");
	            }
	            System.out.println();
	        }
	    }
}
