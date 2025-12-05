package tp8.punto_cuatro;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class CheckFolderTask implements Runnable {
	private List<File> previousListDirectory;
	private List<File> currentListDirectory;
	private List<File> newFiles;
	private String path;

	public CheckFolderTask(List<File> previousListDirectory, String path) {
		this.previousListDirectory = previousListDirectory;
		this.path = path;
		this.currentListDirectory = new ArrayList<>();
		this.newFiles = new ArrayList<File>();
	}

	public void run() {
		System.out.println("Revisando ....");
		this.newFiles.clear();
		
		loadCurrentList();

		if (currentListDirectory.isEmpty()) {
			System.out.println("No se encontraron nuevos archivos.");
			return;
		} else {
			
			for (File fileC : currentListDirectory) {
				boolean isNew = true;
				for (File fileP : previousListDirectory) {
					if (fileC.getName().equals(fileP.getName()) && fileC.getSize().equals(fileP.getSize() )) {
						
						isNew = false;
						break;
					}
				}
				if (isNew) {
					newFiles.add(fileC);
					previousListDirectory.add(fileC);
				}
			}

			if (newFiles.isEmpty()) {
				System.out.println("No se encontraron nuevos archivos.");
			} else {
				System.out.println(viewList(newFiles));
			}
		}
	}

	public void loadCurrentList() {
		Path directoryPath = Path.of(path);
		this.currentListDirectory.clear();

		try (Stream<Path> stream = Files.list(directoryPath)) {
			stream.filter(Files::isRegularFile).forEach(filePath -> {
				try {
					String name = filePath.getFileName().toString();
					Long sizeLong = Files.size(filePath);
					File file = new File(name, sizeLong);

					currentListDirectory.add(file);
				} catch (Exception e) {

					System.err.println("Error al obtener info del archivo: " + e.getMessage());
				}
			});
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public String viewList(List<File> newFiles) {
		String result = "--- Nuevos archivos:{ \n";
		for (File file : newFiles) {
			result += "[Nombre: " + file.getName() + " ; " + " Tamaño: " + file.getSize() + "] \n";
		}

		result += "} ----";
		return result;

	}

}
