package tp5.punto_cuatro;

public abstract class Operaciones {
	
	public static double SumRootN(int root) {
		double sum = 0.0;
		for (int i =0; i < 10000000; i++) {
			sum += Math.exp(Math.log(i) / root);
		}
		return sum;
	}
}
