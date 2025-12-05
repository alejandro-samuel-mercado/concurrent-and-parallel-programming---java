package TP7.punto_dos;


public class Car extends Vehicle {

	public Car(String brand, String model, String patent, int year, String color,Quadrant quantrant1,
			Quadrant quantrant2,String direction) {
		super(brand, model, patent, year, color,quantrant1, quantrant2, direction);
	}

	public String viewData() {
		return "Car [brand=" + this.getBrand() + ", model=" + this.getModel() + ", patent=" + this.getPatent() + "]";
	}
	public String dataResume() {
		return "Car [Modelo: "+this.getModel()+", Dirección: "+this.getDirection()+"]";
	}

}
