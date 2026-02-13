package mundo;

public class Cactus extends Planta{
	private double numeroDeEspinas;
	private double capacidadAlmacenamientoAgua;
	
	public Cactus(boolean tieneClorofila, double numeroDeEspinas, double capacidadAlmacenamientoAgua) {
		super(tieneClorofila);
		this.numeroDeEspinas = numeroDeEspinas;
		this.capacidadAlmacenamientoAgua = capacidadAlmacenamientoAgua;
		
	}

	public double getNumeroDeEspinas() {
		return numeroDeEspinas;
	}

	public void setNumeroDeEspinas(double numeroDeEspinas) {
		this.numeroDeEspinas = numeroDeEspinas;
	}

	public double getCapacidadAlmacenamientoAgua() {
		return capacidadAlmacenamientoAgua;
	}

	public void setCapacidadAlmacenamientoAgua(double capacidadAlmacenamientoAgua) {
		this.capacidadAlmacenamientoAgua = capacidadAlmacenamientoAgua;
	}
	
	public void retraerEspinas() {
	}
	
	public void desplegarEspinas() {
	}
	
	public void hacerFotosintesis() {
	}
	
	public void esparcirSemillas() {
	}
	
	public void respirar() {
	}

	public void comer() {
	}

	public void reproducirse() {
	}
}
