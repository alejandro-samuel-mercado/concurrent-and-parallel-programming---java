package tp6.punto_tres.inciso_b;

import java.util.Random;


public class Main {
	static Random random = new java.util.Random();
	
	public static void main(String[] args) {
			
			
			int numFila=50;

			String[] brands = { "Toyota", "Ford", "Chevrolet", "Honda", "Nissan", "Volkswagen", "BMW", "Mercedes-Benz",
					"Audi", "Hyundai" };

			String[] models = { "Corolla", "Civic", "Mustang", "Camry", "Accord", "Sentra", "Golf", "Series 3", "Clase A",
					"A3" };

			String[] colors = { "Rojo", "Azul", "Negro", "Blanco", "Gris", "Plateado", "Verde", "Amarillo", "Naranja",
					"Morado" };

			int[] years = { 2018, 2019, 2020, 2021, 2022, 2023, 2024 };

			Thread[] threads = new Thread[numFila];

			
			Booth booth1=new Booth("Cabina 1",1);
			Booth booth2=new Booth("Cabina 2",1);
			Booth booth3=new Booth("Cabina 3",0);
			
			System.out.println("---------------El sistema de peaje está en marcha--------------");
			System.out.println(numFila+" autos están en la fila de espera");
			
			
			System.out.println("Una de las cabinas está temporalmente fuera de servicio. Vuelve en 15 segundos.");

			
			new Thread(() -> {
			    try {
			        Thread.sleep(15000);
			        System.out.println("-----La cabina que estaba fuera de servicio ha vuelto a estar disponible.------");
			        booth3.releaseBooth();
			      
			        ;
			    } catch (InterruptedException e) {
			        Thread.currentThread().interrupt();
			    }
			}).start();
			
			
			for (int i = 0; i < numFila; i++) {

				Vehicle car = new Car(brands[random.nextInt(brands.length)], models[random.nextInt(models.length)],
						triggerPatent(), years[random.nextInt(years.length)], colors[random.nextInt(colors.length)],
						booth1,booth2,booth3);

				threads[i] = new Thread(car);
				threads[i].start();

			}

			for (Thread thread : threads) {
				try {
					if (thread != null) {
						thread.join();
					}
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}

			System.out.println("Todos los vehículos han sido atendidos.");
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
