package mundo;
public class Gato extends Mascota{
	private int vidasRestantes;
	private boolean esCazador;
	
	public Gato(String edad, String nombre, int vidasRestantes, boolean esCazador) {
		super(nombre);
		this.vidasRestantes = vidasRestantes;
		this.esCazador = esCazador;
	}

	public int getVidasRestantes() {
		return vidasRestantes;
	}

	public void setVidasRestantes(int vidasRestantes) {
		this.vidasRestantes = vidasRestantes;
	}

	public boolean isEsCazador() {
		return esCazador;
	}

	public void setEsCazador(boolean esCazador) {
		this.esCazador = esCazador;
	}
	
	public void ronronear(){ 
	}
	
	public void hacerSonido(){ 
	}
	
	public void respirar() {
	}

	public void comer() {
	}

	public void reproducirse() {
	}
}
