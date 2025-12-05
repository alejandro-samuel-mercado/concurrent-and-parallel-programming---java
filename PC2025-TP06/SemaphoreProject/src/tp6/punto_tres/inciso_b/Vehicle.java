package tp6.punto_tres.inciso_b;

import java.util.Random;

public abstract class Vehicle implements Runnable {

	private String brand;
	private String model;
	private String patent;
	private int year;
	private String color;
	private Booth booth;
	private Random random;

	public Vehicle(String brand, String model, String patent, int year, String color,Booth booth1,Booth booth2,Booth booth3) {
		this.random=new Random();
		Booth[] booths = {booth1, booth2, booth3};
		this.booth = booths[random.nextInt(booths.length)];
		this.brand = brand;
		this.model = model;
		this.patent = patent;
		this.year = year;
		this.color = color;
	}

	@Override
	public void run() {
		
		try {
			this.booth.acquireBooth(this);
			System.out.println("El cliente con el vehículo-->" +this.viewData()+" está saliendo del peaje ");
			Thread.sleep(4000);

		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}
		
			System.out.println("El cliente con el vehículo-->" +this.viewData() + " salió del peaje...");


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
