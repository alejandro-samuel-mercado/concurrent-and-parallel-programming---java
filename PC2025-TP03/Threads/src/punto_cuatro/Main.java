package punto_cuatro;

import java.util.Scanner;

public class Main {
	
	public static void main(String[] args) {
		Scanner input=new Scanner(System.in);		
		
		System.out.println("Ingrese una palabra: ");
		String texto= input.next();
		input.close();
		
		for(int i=0; i<10; i++) {
			ImprimirCaracter hiloX=new ImprimirCaracter(texto,i);
			hiloX.start();
			//System.out.println("Hilo"+(i+1)+ ": ");
			 try {
				 hiloX.join();
				 Thread.sleep(50);
			 }catch(InterruptedException e) {
				 e.printStackTrace();
			 }
		}		
	}
}
