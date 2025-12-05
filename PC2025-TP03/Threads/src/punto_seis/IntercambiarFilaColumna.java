package punto_seis;

public class IntercambiarFilaColumna extends Thread{
	private int [][] matrizA;
	private int [][] matrizB;
	private int indice;
	
	public IntercambiarFilaColumna(int [][] matrizA,int [][] matrizB, int indice) {
		this.matrizA=matrizA;
		this.matrizB=matrizB;
		 this.indice = indice;
	}
	
	@Override
	public void run() {
		
		   for (int i = 0; i < 200; i++) {
	            int temp = matrizA[indice][i];
	            matrizA[indice][i] = matrizB[i][indice];
	            matrizB[i][indice] = temp;
	        }
	}

}
