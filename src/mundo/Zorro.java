package mundo;

public class Zorro extends Mascota {
	private String tipoPelaje;
	
	public Zorro(int edad, String nombre, String tipoPelaje) {
		super(nombre);
		this.tipoPelaje = tipoPelaje;
	}

	public String getTipoPelaje() {
		return tipoPelaje;
	}

	public void setTipoPelaje(String tipoPelaje) {
		this.tipoPelaje = tipoPelaje;
	}
	
	public void excavarMadriguera() { 
	}
	
	public void hacerSonido() { 
	}
	
	public void respirar() {
	}

	public void comer() {
	}

	public void reproducirse() {
	}
}
