package tp8.punto_cuatro;

public class File {
	String name;
	String size;

	public File(String name, long size) {
		this.name = name;
		this.size =String.valueOf(size);
	}
	
	public String viewInfo() {
		return "Name: "+this.name+"  -   Size: "+this.size;
	}
	
	public String getName() {
		return this.name;
	}
	public String getSize() {
		return this.size;
	}


}
