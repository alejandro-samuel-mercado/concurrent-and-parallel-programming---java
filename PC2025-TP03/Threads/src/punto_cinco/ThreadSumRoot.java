package punto_cinco;

public class ThreadSumRoot extends Thread {
	private int root;
	private double result;

	public ThreadSumRoot(int root) {
		this.root=root;
		this.result=0;
	}
	
	public void run() {
		for (int i=0; i<10000000; i++) {
			this.result += Math.exp(Math.log(i) / this.root);
		}
		System.out.println("Hilo"+this.root+":"+this.result);
	}
	
}
