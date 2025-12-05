package punto_tres;

public class Pasillo extends Thread {
	
	
public void entry(int idPersona) {
	try {
System.out.println("Persona " + idPersona + " está entrando por el pasillo...");
	Thread.sleep(50);
	System.out.println("Persona " + idPersona + " cruzó el pasillo...");	
	
	}catch(InterruptedException e) {
		e.printStackTrace();
	}
	}

public void exit(int idPersona) {
	try {
		System.out.println("Persona " + idPersona + " está saliendo por el pasillo...");
    Thread.sleep(50);
    System.out.println("Persona " + idPersona + " terminó de salir.");
	}catch(InterruptedException e) {
		e.printStackTrace();
	}
}


}
