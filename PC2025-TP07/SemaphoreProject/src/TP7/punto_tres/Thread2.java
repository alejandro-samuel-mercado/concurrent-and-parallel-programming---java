package TP7.punto_tres;

public class Thread2 extends Thread{
	private SharedVariable y;
	private SharedVariable z;
	
	public Thread2(SharedVariable y,SharedVariable z) {
		this.y = y;
		this.z = z;
	}
	
	@Override
	public void run() {
		this.y.setVariable(1);
		this.z.setVariable(2);

	}
	
}
