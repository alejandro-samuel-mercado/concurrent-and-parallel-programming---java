package tp6.punto_uno;


public class Van extends Vehicle {

	public Van(String brand, String model, String patent, int year, String color, CapacityParking parkingLot,
			 Entrance entrance1, Entrance entrance2, Exit exit1, Exit exit2) {
			super(brand, model, patent, year, color, parkingLot, entrance1,entrance2, exit1,exit2);
	}

	public String viewData() {
		return "Van [brand=" + this.getBrand() + ", model=" + this.getModel() + ", patent=" + this.getPatent() + "]";
	}

}
