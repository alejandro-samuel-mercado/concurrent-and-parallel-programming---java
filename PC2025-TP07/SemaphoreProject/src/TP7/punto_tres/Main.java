package TP7.punto_tres;

public class Main {

	public static void main(String[] args) {
		SharedVariable y = new SharedVariable(0);
		SharedVariable z = new SharedVariable(0);
		
		Thread1 t1 = new Thread1(y,z);
		Thread2 t2 = new Thread2(y,z);
		
		t1.start();
		t2.start();
		

	}

}
