package tp8.punto_dos;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class Main {

	public static void main(String[] args) {
		List<String> timeList = new ArrayList<>();
		ScheduledExecutorService service = Executors.newScheduledThreadPool(2);

		Runnable task1 = () -> task1(timeList);
		Runnable task2 = () -> task2(timeList);

		service.scheduleAtFixedRate(task1, 2, 2, TimeUnit.SECONDS);
		service.scheduleAtFixedRate(task2, 2, 2, TimeUnit.SECONDS);

		

	}

	public static void task1(List<String> timeList) {

		DateTimeFormatter format = DateTimeFormatter.ofPattern("HH:mm:ss:SSS");
		LocalTime currentTime = LocalTime.now();
		String formatTime = currentTime.format(format);
		synchronized (timeList) {
			timeList.add(formatTime);
			System.out.println("Tarea 1 - Hora añadida: " + formatTime);
		}
	}

	public static void task2(List<String> timeList) {
		synchronized (timeList) {

			if (timeList.isEmpty()) {
				System.out.println("Tarea 2 - Lista vacía, esperando hora...");
				return;
			}
		}
		try {
			String lastTime = timeList.get(timeList.size() - 1);
			String miliSecondsStr = lastTime.substring(9, 12);
			int miliSecondsInt = Integer.parseInt(miliSecondsStr);

			if (isPrime(miliSecondsInt)) {
				addContent("Primos.txt", miliSecondsStr);
				System.out.println("Tarea 2 - El valor " + miliSecondsInt + " es primo. Guardado en 'Primos.txt'");
			} else {
				addContent("NoPrimos.txt", miliSecondsStr);
				System.out.println("Tarea 2 - El valor " + miliSecondsInt + " NO es primo. Guardado en 'NoPrimos.txt'");
			}
		} catch (Exception e) {

			System.err.println("Error en Tarea 2 al acceder a la lista: " + e.getMessage());
		}
	}

	public static boolean isPrime(int num) {
		if (num <= 1)
			return false;

		if (num <= 3)
			return true;

		if (num % 2 == 0 || num % 3 == 0)
			return false;

		for (int i = 3; i < num; i++) {
			if (num % i == 0) {
				return false;
			}
		}
		return true;

	}

	public static void addContent(String fileName, String content) {
		try {
			FileWriter writer = new FileWriter(fileName, true);
			writer.write(content + "\n");
			writer.close();
		} catch (IOException e) {
			System.err.println("Ocurrió un error al escribir en el archivo: " + e.getMessage());
		}
	}
}
