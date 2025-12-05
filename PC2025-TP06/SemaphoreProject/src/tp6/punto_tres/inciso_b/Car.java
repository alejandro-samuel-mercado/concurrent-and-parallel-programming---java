package tp6.punto_tres.inciso_b;


public class Car extends Vehicle {

	public Car(String brand, String model, String patent, int year, String color,Booth booth1,Booth booth2, Booth booth3) {
		super(brand, model, patent, year, color, booth1,booth2,booth3);
	}

	public String viewData() {
		return "Car [brand=" + this.getBrand() + ", model=" + this.getModel() + ", patent=" + this.getPatent() + "]";
	}

}
