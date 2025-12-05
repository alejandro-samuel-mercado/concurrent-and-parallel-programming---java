package tp5.punto_tres;

public class Main {

	public static void main(String[] args) {
		String[] urls= {
				"https://eltribunodejujuy.com/policiales/2025-9-29-16-13-0-una-camioneta-blanca-volco-sobre-ruta-9",
				"https://eltribunodejujuy.com/policiales/2025-9-29-12-34-0-comienza-el-juicio-por-el-femicidio",
				"https://eltribunodejujuy.com/policiales/2025-9-29-0-0-0-caso-rosita-aliaga-diez-anos-buscando-justicia",
				"https://eltribunodejujuy.com/policiales/2025-9-29-0-0-0-quizas-cuando-me-muera-podran-estar-tranquilos",
				"https://eltribunodejujuy.com/policiales/2025-9-29-0-0-0-victor-sotacuro-aporto-informacion-clave",
				"https://eltribunodejujuy.com/policiales/2025-9-29-0-0-0-coloco-camara-oculta-en-un-departamento-y-fue-detenido",
				"https://eltribunodejujuy.com/policiales/2025-9-29-0-0-0-conducian-a-alta-velocidad-y-amenazaron-con-un-arma",
				"https://eltribunodejujuy.com/policiales/2025-9-28-0-0-0-sustrajo-mas-de-3-millones-a-su-amigo-y-lo-descubrieron",
				"https://eltribunodejujuy.com/policiales/2025-9-28-0-0-0-robaron-de-nuevo-el-jin-32-de-barrio-la-merced",
				"https://eltribunodejujuy.com/policiales/2025-9-29-0-0-0-monterrico-hombre-murio-tras-protagonizar-una-pelea"
		};
		
		int timeStart=(int) System.currentTimeMillis();
		
		
		/** Uno por uno - ordenado**/
		/*for(int i=0;i<urls.length;i++) {
		ClientRequest client=new ClientRequest(urls[i], i+1);
		Thread threadClient=new Thread(client);
		threadClient.start();
		try {
			threadClient.join();
		} catch (InterruptedException e) {
			
			e.printStackTrace();
		}
	}*/
	
		
		/** Todos juntos **/
		Thread[] threads = new Thread[urls.length];
        ClientRequest[] clients = new ClientRequest[urls.length];
        
        for (int i = 0; i < urls.length; i++) {
			clients[i] = new ClientRequest(urls[i], i + 1);
			threads[i] = new Thread(clients[i]);
			threads[i].start();
		}
        
        for (int i = 0; i < urls.length; i++) {
			
        	try {
				threads[i].join();
				  System.out.println(clients[i].getResult()); 
			} catch (InterruptedException e) {
				
				e.printStackTrace();
			}
		}
	
		int timeEnd=(int) System.currentTimeMillis();
		System.out.println("Tiempo total de ejecucion: "+(timeEnd-timeStart)+" ms");

	}
	
}
