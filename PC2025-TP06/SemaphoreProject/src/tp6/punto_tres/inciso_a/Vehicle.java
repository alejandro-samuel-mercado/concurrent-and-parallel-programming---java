package tp6.punto_tres.inciso_a;

import java.util.concurrent.Semaphore;

public abstract class Vehicle implements Runnable {

	private String brand;
	private String model;
	private String patent;
	private int year;
	private String color;
	private Semaphore cabinas;
	private Cabinas contadorCabinas;

	public Vehicle(String brand, String model, String patent, int year, String color,Semaphore cabinas, Cabinas contadorCabinas) {
		this.cabinas=cabinas;
		this.contadorCabinas=contadorCabinas;
		this.brand = brand;
		this.model = model;
		this.patent = patent;
		this.year = year;
		this.color = color;
	}

	@Override
	public void run() {
		
		try {
			cabinas.acquire();
			contadorCabinas.ocuppy();
			System.out.println("El cliente con el vehículo --> " + this.viewData() + 
                    " está siendo atendido. Cabinas ocupadas : "+contadorCabinas.getUsed()+" de "+contadorCabinas.getCurrentCapacity());

			
			
			int tiempoAtencion = (int)(Math.random() * 3000) + 1000; 
			Thread.sleep(tiempoAtencion);
			contadorCabinas.release();
			 System.out.println("El cliente con el vehículo --> " + this.viewData() + 
                     " ha finalizado su atención. Cabinas ocupadas : " +contadorCabinas.getUsed()+" de " +contadorCabinas.getCurrentCapacity());
		
			

		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}
		finally {
			cabinas.release();
			System.out.println("El cliente con el vehículo-->" +this.viewData() + " salió del peaje...");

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
