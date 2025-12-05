package TP7.punto_tres;

public class Thread1 extends Thread{
	private int x;
	private SharedVariable y;
	private SharedVariable z;
	
	public Thread1(SharedVariable y,SharedVariable z) {
		this.y = y;
		this.z = z;
	}
	
	@Override
	public void run() {
		this.x=this.y.getVariable() + this.z.getVariable() ;
		
		System.out.println("El valor de x es: " + this.x);
	}

}
