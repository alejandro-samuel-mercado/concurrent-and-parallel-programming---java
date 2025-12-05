package tp5.punto_tres;

import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.URI;
import java.time.Duration;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

public class ClientRequest implements Runnable {

	private int id;
	private final HttpClient client;
	private String url;
	private String htmlContent;
	private String result = "";
	
	public ClientRequest(String url, int id) {
		this.client = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(20))
				.followRedirects(HttpClient.Redirect.NORMAL).version(HttpClient.Version.HTTP_2).build();
		this.id = id;
		this.url = url;
		this.htmlContent = "";

	}

	@Override
	public void run() {
		try {
			HttpRequest request = HttpRequest.newBuilder().uri(URI.create(url))
					.header("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36")
					.header("Accept", "text/html,application/xhtml+xml,application/xml;q=0.9,*/*;q=0.8")
					.header("Accept-Language", "es-ES,es;q=0.9,en;q=0.8").timeout(Duration.ofSeconds(20)).GET().build();

			HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

			if (response.statusCode() == 200) {
				this.htmlContent = response.body();
				System.out.println("Página(" + this.id + ") obtenida correctamente.");
				showInfo(this.htmlContent);
			} else {
				System.err.println("Página(" + this.id + ") Error HTTP: " + response.statusCode());
			}

		} catch (Exception e) {
			System.err.println("Error al obtener la página(" + this.id + ") : " + e.getMessage());

		}

	}

	public void showInfo(String htmlContent) {
		StringBuilder sb = new StringBuilder();
		//synchronized(System.out) { //Para que no se mezclen las salidas por consola de los distintos hilos
			System.out.println("=================================");
		
		if (htmlContent != null && !htmlContent.isEmpty()) {

			Document contentDocument = Jsoup.parse(htmlContent);

			Element divArticle = contentDocument.getElementsByClass("articulo__cuerpo").first();

			if (divArticle != null) {
				/** Título del artículo **/
				Element titleElement = contentDocument.selectFirst("h1");
				if (titleElement != null) {
					sb.append("--------- ").append(titleElement.text()).append(" ---------\n");
					//System.out.println("--------- " + titleElement.text()+" ---------");
				} else {
					 sb.append("--------- Título sin nombre ---------\n");
					//System.out.println("--------- Título sin nombre ---------");
				}
				
				/** Párrafos del artículo **/
				Elements paragraphs = divArticle.select("p");

				for (Element p : paragraphs) {
					sb.append(p.text().trim()).append("\n\n");
					//System.out.println(p.text());
					//System.out.println();
				}
			} else {
				System.out.println("No se encontró el artículo");
			}
	        sb.append("=================================\n");
			//System.out.println("=================================");
		} else {
			System.out.println("No se ha podido obtener el contenido para la página(" + this.id + ").");
		}
		//}
		
		this.result = sb.toString();
	}
	
	public String getResult() {
	    return result;
	}

}
