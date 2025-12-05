package TP7.punto_dos;


public class Main {

	public static void main(String[] args) {
		
		Quadrant sem1 = new Quadrant("1");
		Quadrant sem2 = new Quadrant("2");
		Quadrant sem3 = new Quadrant("3");
		Quadrant sem4 = new Quadrant("4");

		Vehicle car1 = new Car("Toyota", "Corolla", "ABC123", 2020, "Rojo",sem1, sem2,
				"Norte");
		Vehicle car2 = new Car("Honda", "Civic", "DEF456", 2019, "Azul", sem3, sem4,
				"Sur");
		Vehicle car3 = new Car("Ford", "Focus", "GHI789", 2018, "Verde", sem4, sem1,
				"Este");
		Vehicle car4 = new Car("Chevrolet", "Cruze", "JKL012", 2021, "Blanco",sem2,sem3,"Oeste");

		Thread t1 = new Thread(car1);
		Thread t2 = new Thread(car2);
		Thread t3 = new Thread(car3);
		Thread t4 = new Thread(car4);

		t1.start();
		t2.start();
		t3.start();
		t4.start();

		try {
			t1.join();
			t2.join();
			t3.join();
			t4.join();
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}

		System.out.println("Todos los vehículos han cruzado la intersección.");

	}

}
