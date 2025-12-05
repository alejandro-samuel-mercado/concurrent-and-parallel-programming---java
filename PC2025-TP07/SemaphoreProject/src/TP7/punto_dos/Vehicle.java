package TP7.punto_dos;

public abstract class Vehicle implements Runnable {

	private String brand;
	private String model;
	private String patent;
	private int year;
	private String color;
	private String direction;
	private Quadrant firstQuadrantUse;
	private Quadrant secondQuadrantUse;

	public Vehicle(String brand, String model, String patent, int year, String color, Quadrant firstQuadrant,
			Quadrant secondQuadrant, String direction) {
		this.direction = direction;
		this.firstQuadrantUse = firstQuadrant;
		this.secondQuadrantUse = secondQuadrant;
		this.brand = brand;
		this.model = model;
		this.patent = patent;
		this.year = year;
		this.color = color;
	}

	@Override
	public void run() {

		try {
			System.out.println("El vehiculo " + this.dataResume() + " se acerca desde el " + this.direction);
			Thread.sleep((long) (Math.random() * 1000));
			System.out.println("El vehiculo " + this.dataResume() + " quiere entrar al cruce desde el " + this.direction
					+ ". Necesita los cuadrantes " + this.firstQuadrantUse.getName() + " y "
					+ this.secondQuadrantUse.getName());

			while (true) {
				System.out.println("El vehiculo " + this.dataResume() + " intenta adquirir los cuadrantes "
						+ this.firstQuadrantUse.getName() + " y " + this.secondQuadrantUse.getName());

				if (this.firstQuadrantUse.tryAcquire()) {

					if (this.secondQuadrantUse.tryAcquire()) {

						System.out.println("El vehículo " + this.dataResume() + " adquirió ambos cuadrantes.");
						break;
					} else {

						System.out.println("El vehículo " + this.dataResume()+" no pudo adquirir el cuadrante " + this.secondQuadrantUse.getName()
						+ ". Espera y vuelve a intentar.");
						this.firstQuadrantUse.release();

						Thread.sleep((long) (Math.random() * 500));
					}
				} else {

					System.out.println("El vehículo " + this.dataResume()+" no pudo adquirir el cuadrante " + this.firstQuadrantUse.getName()
							+ ". Espera y vuelve a intentar.");
					Thread.sleep((long) (Math.random() * 500));
				}
			}

			System.out.println("El vehículo [" + this.dataResume() + " está cruzando");
			Thread.sleep(4000);
			System.out.println("El vehículo [" + this.dataResume() + " termino de cruzar");

		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		} finally {
			this.firstQuadrantUse.release();
			this.secondQuadrantUse.release();

		}

	}

	public abstract String viewData();

	public abstract String dataResume();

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

	public String getDirection() {
		return direction;
	}
}