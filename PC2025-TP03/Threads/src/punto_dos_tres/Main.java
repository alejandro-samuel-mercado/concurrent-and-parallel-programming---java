package punto_dos_tres;

public class Main {

	public static void main(String[] args) {
		Contador count= new Contador(100);
		
		ThreadIncrement hiloIncrement=new ThreadIncrement(count);
		ThreadDecrement hiloDecrement=new ThreadDecrement(count);
		System.out.println("Iniciando contador");
		hiloIncrement.start();
		hiloDecrement.start();
		
		try {
			hiloIncrement.join();
			hiloDecrement.join();
		}catch(InterruptedException e) {
			e.printStackTrace();
		}
		System.out.println();
		System.out.println("Valor final: "+count.getCount());
		System.out.println("Fin...");	
	}

}
