/**
 * 
 */
package tp5.punto_uno.parte_dos;

/**
 * 
 */
public class Decrement implements Runnable {

	private Counter counter;

	public Decrement(Counter counter) {
		this.counter = counter;
	}

	@Override
	public void run() {
		for (int i = 0; i <= 100; i++) {
			counter.decrementCount();
			System.out.print(counter.getCount() + " ");

			try {
				int numRandom = (int) (Math.random() * 150) + 50;
				Thread.sleep(numRandom);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}

	}
}
