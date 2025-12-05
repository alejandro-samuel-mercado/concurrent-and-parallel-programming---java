package tp5.punto_dos;

public class Car extends Vehicle  {

	public Car(String brand, String model, String patent, int year, String color,ParkingLot parkingLot,int maxCapacity, Entrance entrance1, Exit exit1, Entrance entrance2, Exit exit2) {
		super(brand, model, patent, year, color,parkingLot,maxCapacity, entrance1, exit1, entrance2, exit2);
	}
	
	

public String viewData() {
		return "Car [brand=" + this.getBrand() + ", model=" + this.getModel() + ", patent=" + this.getPatent()
				+  "]";
	}
	
	
}
