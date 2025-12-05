package tp6.punto_uno;

import java.util.Random;

public class Main {
	static Random random = new Random();

	public static void main(String[] args) {

		final int maxCapacity = 20;
		Entrance entrance1 = new Entrance(1, "1");
		Entrance entrance2 = new Entrance(1, "2");
		Exit exit1 = new Exit(1,"1");
		Exit exit2 = new Exit(1,"2");

		CapacityParking parkingLot = new CapacityParking(maxCapacity);

		String[] brands = { "Toyota", "Ford", "Chevrolet", "Honda", "Nissan", "Volkswagen", "BMW", "Mercedes-Benz",
				"Audi", "Hyundai" };

		String[] models = { "Corolla", "Civic", "Mustang", "Camry", "Accord", "Sentra", "Golf", "Series 3", "Clase A",
				"A3" };

		String[] colors = { "Rojo", "Azul", "Negro", "Blanco", "Gris", "Plateado", "Verde", "Amarillo", "Naranja",
				"Morado" };

		int[] years = { 2018, 2019, 2020, 2021, 2022, 2023, 2024 };

		Thread[] threads = new Thread[100];

		for (int i = 0; i < 100; i++) {
			// Para que no lleguen todos juntos
			int arrivalDelay = random.nextInt(1000, 5000);
			try {
				Thread.sleep(arrivalDelay);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}

			int vehicleType = random.nextInt(0, 2);
			if (vehicleType == 0) {
				Vehicle car = new Car(brands[random.nextInt(brands.length)], models[random.nextInt(models.length)],
						triggerPatent(), years[random.nextInt(years.length)], colors[random.nextInt(colors.length)],
						parkingLot, entrance1,entrance2, exit1,exit2);

				threads[i] = new Thread(car);
				threads[i].start();

			} else {
				Vehicle van = new Van(brands[random.nextInt(brands.length)], models[random.nextInt(models.length)],
						triggerPatent(), years[random.nextInt(years.length)], colors[random.nextInt(colors.length)],
						parkingLot,entrance1,entrance2, exit1,exit2);
				threads[i] = new Thread(van);
				threads[i].start();

			}
		}

		for (Thread thread : threads) {
			try {
				thread.join();
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}

	}

	public static String triggerPatent() {
		String letras = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
		String numeros = "0123456789";

		StringBuilder patente = new StringBuilder();
		// Format: AAA111
		for (int i = 0; i < 3; i++) {
			patente.append(letras.charAt(random.nextInt(letras.length())));
		}
		for (int i = 0; i < 3; i++) {
			patente.append(numeros.charAt(random.nextInt(numeros.length())));
		}
		return patente.toString();
	}

}
