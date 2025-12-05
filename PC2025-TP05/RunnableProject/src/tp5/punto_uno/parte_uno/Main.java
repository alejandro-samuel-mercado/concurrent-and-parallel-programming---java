package tp5.punto_uno.parte_uno;

import java.util.ArrayList;
import java.util.Random;

public class Main {

	public static void main(String[] args) {	
		
		/** Punto 1.a de TP4 con Runnable **/
		ArrayList <Integer> list=new ArrayList<Integer>();
		int MAX_SIZE=5;
		Random random=new Random();
		int startTime=100;
		int finalTime=200;	
		int consumers=0;
		int productors=0;
		
		while(true) {
			int delayTime=random.nextInt((finalTime-startTime)+1)+startTime;
			int prodCons=random.nextInt(2); // 0 o 1
			
			try {
				Thread.sleep(delayTime);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			if(prodCons==0 ) { 
			
				Consumer consumerX=new Consumer(list,consumers);
				Thread threadConsumer=new Thread(consumerX);
				threadConsumer.start();
				consumers++;
			}
			else if(prodCons==1 ) {

				Productor productorX=new Productor(list,productors,MAX_SIZE);
				Thread threadProductor= new Thread(productorX);
				threadProductor.start();
				productors++;
			}
		}
		
	
		
		
		
	}

}
