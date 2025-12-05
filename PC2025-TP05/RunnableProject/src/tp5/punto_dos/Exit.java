package tp5.punto_dos;

public class Exit  {

	
	private int numberExit;

	public Exit(int numberExit) {
		this.numberExit= numberExit;
	}

	public void finish(Object vehicle, ParkingLot parkingLot, int maxCapacity) {
		Vehicle v = (Vehicle) vehicle;

		if (vehicle instanceof Car) {
			v = (Car) vehicle;
		}

		else if (vehicle instanceof Van) {
			v = (Van) vehicle;
		}

		try {

			System.out.println( v.viewData() + " está saliendo por la salida(" + numberExit + ")...");
			Thread.sleep(3000);
		     System.out.println(v.viewData() + " salió por la salida(" + numberExit+ ") ("+parkingLot.getCurrentCapacity() + "/" + maxCapacity + " ocupados)");
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

}
