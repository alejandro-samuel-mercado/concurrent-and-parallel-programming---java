package tp8.punto_uno;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Main {

	public static void main(String[] args) {
		ExecutorService service = Executors.newFixedThreadPool(3);
		long startTime = System.currentTimeMillis();

		for (int i = 0; i < 10; i++) {
			int root = i + 1;
			service.execute(() -> sumRoot(root));
		}

		service.shutdown();
		try {
			service.awaitTermination(Long.MAX_VALUE, TimeUnit.NANOSECONDS);
		} catch (InterruptedException e) {
			service.shutdownNow();
		}

		long endTime = System.currentTimeMillis();
		System.out.println("Tiempo total: " + (endTime - startTime) + " ms");

	}

	public static void sumRoot(int root) {
		double result = 0;
		for (int i = 0; i < 10000000; i++) {
			result += Math.exp(Math.log(i) / root);
		}
		System.out.println("Resultado de (" + Thread.currentThread().getName() + "): " + result);
	}

}
