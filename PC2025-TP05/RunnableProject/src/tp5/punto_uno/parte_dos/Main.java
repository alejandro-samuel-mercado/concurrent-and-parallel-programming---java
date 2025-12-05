package tp5.punto_uno.parte_dos;

public class Main {

	public static void main(String[] args) {
		/** Punto 2 de TP3 con Runnable **/
		Counter counter = new Counter(100);
		Increment increment = new Increment(counter);
		Decrement decrement = new Decrement(counter);

		Thread threadIncrement = new Thread(increment);
		Thread threadDecrement = new Thread(decrement);

		System.out.println("Iniciando contador");
		threadIncrement.start();
		threadDecrement.start();
		try {
			threadIncrement.join();
			threadDecrement.join();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		System.out.println();
		System.out.println("Valor final: " + counter.getCount());
		System.out.println("Fin...");

	}

}
