package tp8.punto_tres;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Main {

	public static void main(String[] args) {

		final int numCashRegister = 3;
		final int numClients = 50;
	
		ExecutorService service = Executors.newFixedThreadPool(numCashRegister);

		for (int i = 0; i < numClients; i++) {
			//String id = String.valueOf(i+1);
			//service.execute(new Client(id));
			service.execute(new Client());
		}

		service.shutdown();
		try {
			service.awaitTermination(Long.MAX_VALUE, TimeUnit.NANOSECONDS);
		} catch (InterruptedException e) {
			service.shutdownNow();
		}
	}

}
