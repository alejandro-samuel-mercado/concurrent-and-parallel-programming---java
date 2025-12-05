package tp6.punto_tres.inciso_a;

import java.util.concurrent.Semaphore;

public class Car extends Vehicle {

	public Car(String brand, String model, String patent, int year, String color, Semaphore cabinas,Cabinas contadorCabinas) {
		super(brand, model, patent, year, color, cabinas,contadorCabinas);
	}

	public String viewData() {
		return "Car [brand=" + this.getBrand() + ", model=" + this.getModel() + ", patent=" + this.getPatent() + "]";
	}

}
