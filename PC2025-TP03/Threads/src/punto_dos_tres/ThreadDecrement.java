package punto_dos_tres;

public class ThreadDecrement extends Thread{
	private Contador count;
	
	public ThreadDecrement(Contador count) {
		this.count=count;
	}
	
	@Override
	public void run() {
		for(int i=0; i<=100; i++) {
			count.decrementCount();
			System.out.print(count.getCount()+" ");
		
		try {
			int numRandom=(int)(Math.random()*150)+50;
			Thread.sleep(numRandom);
		}catch(InterruptedException e) {
			e.printStackTrace();
		}
		}
	}
}
