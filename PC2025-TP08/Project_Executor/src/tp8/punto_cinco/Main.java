package tp8.punto_cinco;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

public class Main {
	static BigInteger M = new BigInteger("1999");

	public static void main(String[] args) {
		long[] vector = new long[] { 100477L, 105477L, 112986L, 100078L, 165987L, 142578L };

		List<Future<Task>> futureResults = new ArrayList<>();

		ExecutorService service = Executors.newFixedThreadPool(2);

		for (int i = 0; i < vector.length; i++) {
			final Long num = vector[i];

			Callable<Task> task = () -> {
				return task(num);
			};

			Future<Task> future = service.submit(task);
			futureResults.add(future);
			System.out.printf("Tarea enviada para el número: %d\n", num);
		}

		System.out.println("\n--- Esperando Resultados ---");
		for (int i = 0; i < vector.length; i++) {

			Future<Task> futureTask = futureResults.get(i);
			try {
				Task futureTaskResult= futureTask.get();// BLOQUEA el hilo principal hasta que la tarea termine
				System.out.printf("Resultado para %d: %s (Calculado por hilo: %s)\n", vector[i],futureTaskResult.result,
						futureTaskResult.threadName);
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
				System.err.println("Tarea interrumpida para el número: " + vector[i]);
			} catch (ExecutionException e) {
				System.err.println("Error durante la ejecución de la tarea para " + vector[i] + ": " + e.getCause());
			}
		}

		service.shutdown();
		try {
			service.awaitTermination(Long.MAX_VALUE, TimeUnit.NANOSECONDS);
		} catch (InterruptedException e) {
			service.shutdownNow();
		}

		System.out.println("\nProceso de cálculo finalizado.");
	}
	
	
	private static Task task(long n) {
		BigInteger result = computer(n);
       
        String threadName = Thread.currentThread().getName(); 
        return new Task(result, threadName);
	}
	
	

	private static BigInteger computer(long n) {
		String s = "";
		for (long i = 0; i < n; i++) {
			s = s + n;
		}
		return new BigInteger(s.toString()).mod(M);
	}

}
