package tp6.punto_uno;

import java.util.Random;

public abstract class Vehicle implements Runnable {

	private String brand;
	private String model;
	private String patent;
	private int year;
	private String color;
	private int parkedTime;
	private Random random;
	private CapacityParking parkingLot;
	private Entrance entrance;
	private Exit exit;

	public Vehicle(String brand, String model, String patent, int year, String color, CapacityParking parkingLot,
			Entrance entrance1, Entrance entrance2, Exit exit1, Exit exit2) {
		this.parkingLot = parkingLot;
		this.random = new Random();
		this.entrance = random.nextInt(0, 2) == 0 ? entrance1 : entrance2;
		this.exit = random.nextInt(0, 2) == 0 ? exit1 : exit2;
		this.brand = brand;
		this.model = model;
		this.patent = patent;
		this.year = year;
		this.color = color;
		this.parkedTime = random.nextInt(60000, 120000);
	}

	@Override
	public void run() {

		try {

			entrance.use(this);

			System.out.println(this.viewData() + " está buscando un lugar para estacionar...");
			Thread.sleep(2000);
			boolean parked = false;

			while (!parked) {
				if (parkingLot.isMaxCapacity()) {

					int decision = new Random().nextInt(2);
					switch (decision) {
					case 0:
						int waitTime = new Random().nextInt(2000, 5000);
						System.out.println(this.viewData() + " se va a dar una vuelta y vuelve en " + (waitTime / 1000)
								+ " segundos...");
						exit.use(this);
						Thread.sleep(waitTime);
						entrance.use(this);

						System.out.println(this.viewData() + " está buscando un lugar para estacionar...");
						Thread.sleep(2000);
						break;
					case 1:
						System.out.println(this.viewData() + " se fue a otro estacionamiento porque no encontró lugar.");
						exit.use(this);
						return;
					}
				} else {

					parkingLot.park(this);
					System.out.println("----------------------------");
					System.out
							.println(this.viewData() + " está estacionado por " + (parkedTime / 1000) + " segundos...");
					
					System.out.println("----------------------------");
					System.out.println("----Estado: " + parkingLot.getCurrentCapacity() + " de "
							+ parkingLot.getMaxCapacity() + " ocupados-----");

					Thread.sleep(parkedTime);

					this.parkingLot.unPark(this);
					System.out.println("----Estado: " + parkingLot.getCurrentCapacity() + " de "
							+ parkingLot.getMaxCapacity() + " ocupados-----");
					

					System.out.println(this.viewData() + " se prepara para salir...");
					
					exit.use(this);
					
					
					parked = true;
				}
			
			}

		} catch (

		InterruptedException e) {
			Thread.currentThread().interrupt();
		}

	}

	public abstract String viewData();

	public String getBrand() {
		return brand;
	}

	public String getModel() {
		return model;
	}

	public String getPatent() {
		return patent;
	}

	public int getYear() {
		return year;
	}

	public String getColor() {
		return color;
	}
}
