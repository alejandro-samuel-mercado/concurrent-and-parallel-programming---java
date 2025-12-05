package punto_uno;

public class Sucesion_a {
	private String sucesion_de;
	
	public Sucesion_a(String sucesion_de) {
		this.sucesion_de=sucesion_de;
	}

	public void start() {
		for(int i=0; i<100; i++) {
			System.out.print(i+sucesion_de);
			
			try {
				Thread.sleep(100);
				
			}catch(InterruptedException e) {
				e.printStackTrace();
			}
		}
		System.out.println();
	}
	
}
