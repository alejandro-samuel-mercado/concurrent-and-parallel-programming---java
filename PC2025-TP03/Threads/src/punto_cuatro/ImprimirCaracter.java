package punto_cuatro;

public class ImprimirCaracter extends Thread {
	private String texto;
	private int numHilo;
	
	public ImprimirCaracter(String texto,int numHilo) {
		this.texto=texto;
		this.numHilo=numHilo;
	}
	
	public void run() {
		for(int i=0; i<texto.length();i++) {
			System.out.print("Hilo"+(this.numHilo+1)+":"+texto.charAt(i)+" ");
			
		try {
			Thread.sleep(1000);
		}catch(InterruptedException e) {
			e.printStackTrace();
		}
	}}
}
