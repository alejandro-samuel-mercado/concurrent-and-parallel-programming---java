package punto_uno;

public class ImprimirX_b extends Thread {

	@Override
	public void run () {
		for (int i=0; i<100; i++) {
			System.out.print(i+"X ");
			
			try {
				Thread.sleep(100);
			}catch(InterruptedException e) {
				e.printStackTrace();
			}
		}
		System.out.println();
	}
}
