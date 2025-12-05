package tp5.punto_dos;

import java.util.Random;

public abstract class Vehicle implements Runnable {

	private String brand;
	private String model;
	private String patent;
	private int year;
	private String color;
	private int parkedTime;
	private Random randomTime;
	private ParkingLot parkingLot;
	private int maxCapacity;
	private Exit exit;
	private Entrance entrance;

	public Vehicle(String brand, String model, String patent, int year, String color, ParkingLot parkingLot,
			int maxCapacity, Entrance entrance1, Exit exit1, Entrance entrance2, Exit exit2) {
		this.parkingLot = parkingLot;
		this.maxCapacity = maxCapacity;
		this.entrance = (new Random().nextInt(0, 2) == 0) ? entrance1 : entrance2;
		this.exit = (new Random().nextInt(0, 2) == 0) ? exit1 : exit2;
		this.brand = brand;
		this.model = model;
		this.patent = patent;
		this.year = year;
		this.color = color;
		this.randomTime = new Random();
		this.parkedTime = randomTime.nextInt(100000, 200000);
	}

	@Override
	public void run() {

		try {
			synchronized (this.entrance) {


				while (this.parkingLot.getCurrentCapacity() >= this.maxCapacity) {
					int actionRadom = new Random().nextInt(0, 2);
					int carWaitTime = new Random().nextInt(5000, 15000);

					if (actionRadom == 0) {
						System.out.println(
								"El estacionamiento está lleno, " + this.viewData() + " se va a dar unas vueltas por"
										+ " la ciudad y vuelve en " + (carWaitTime / 1000) + " segundos...");
				         entrance.wait(carWaitTime);
					} else {
						System.out.println(
								"El estacionamiento está lleno, " + this.viewData() + " está haciendo fila para entrar...");
						entrance.wait();
					}
				}
				this.parkingLot.parked();
				entrance.entry(this, this.parkingLot, this.maxCapacity);
				this.entrance.notify();
				


			}
			System.out.println(this.viewData() + " está estacionado por " + (parkedTime / 1000) + " segundos...");
			Thread.sleep(parkedTime);
			System.out.println(this.viewData() + " se prepara para salir...");

			synchronized (this.exit) {
				this.parkingLot.unparked();
				this.exit.finish(this, this.parkingLot, this.maxCapacity);
				this.exit.notify();
				
				synchronized (this.entrance) {
	                this.entrance.notify(); 
	            }
			}

		} catch (InterruptedException e) {
			e.printStackTrace();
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
