package mundo;

public abstract class Mascota extends Animal{
	private String nombre;
	
	public Mascota(String nombre) {
		super(nombre);
		this.nombre = nombre;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
}
