package tp8.punto_cuatro;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.stream.Stream;

public class Main {
	static List<File> previousListDirectory = new ArrayList<File>();

	public static void main(String[] args) {

		String path = "C:\\Users\\alesa\\Downloads";
		loadFilesList(path);
		ScheduledExecutorService service = Executors.newSingleThreadScheduledExecutor();

		System.out.println("Monitoreo iniciado. Estado inicial con " + previousListDirectory.size() + " archivos.");

		// previousListDirectory.stream().forEach(file->System.out.println(file.viewInfo()));
		CheckFolderTask task = new CheckFolderTask(previousListDirectory, path);
		service.scheduleAtFixedRate(task, 0, 5, TimeUnit.SECONDS);
		
	}

	public static void loadFilesList(String path) {
		Path directoryPath = Path.of(path);

		try (Stream<Path> stream = Files.list(directoryPath)) {
			stream.forEach(filePath -> {
				if (Files.isRegularFile(filePath)) {
					try {
						String name = filePath.getFileName().toString();
						Long sizeLong = Files.size(filePath);
						File file = new File(name, sizeLong);
						previousListDirectory.add(file);

					} catch (Exception e) {
						e.getMessage();
					}
				}
			});
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}
