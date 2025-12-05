package tp8.punto_tres;

import java.util.concurrent.atomic.AtomicInteger;

public class Client implements Runnable {
	// private String id;
	private static final AtomicInteger nextId = new AtomicInteger(1);
	private final int id;

//	public Client(String id) {
//		this.id = id;
//	}

	public Client() {
		this.id = nextId.getAndIncrement();
	}

	@Override
	public void run() {
		try {
			System.out.println("Cliente(" + this.id + ") está siendo atendido en una caja ");
			Thread.sleep((int) (Math.random() * 3000) + 1000);
			System.out.println("Cliente(" + this.id + ") fue atendido. Se retira...");

		} catch (Exception e) {
			Thread.currentThread().interrupt();
		}
	}

}
