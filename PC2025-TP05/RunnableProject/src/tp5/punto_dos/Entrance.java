package tp5.punto_dos;

public class Entrance {

	private int numberEntry;

	public Entrance(int numberEntry) {
		this.numberEntry = numberEntry;
	}

	public void entry(Object vehicle, ParkingLot parkingLot, int maxCapacity) {
		Vehicle v = (Vehicle) vehicle;

		if (vehicle instanceof Car) {
			v = (Car) vehicle;
		}

		else if (vehicle instanceof Van) {
			v = (Van) vehicle;
		}

		try {

			System.out.println( v.viewData() + " está entrando por la entrada(" + numberEntry + ")...");
			Thread.sleep(3000);
			 System.out.println(v.viewData() + " entró por la entrada (" + this.numberEntry + ") (" +
                     parkingLot.getCurrentCapacity() + "/" + maxCapacity + " ocupados)");
			
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
}
