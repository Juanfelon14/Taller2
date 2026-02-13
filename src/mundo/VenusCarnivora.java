package mundo;

public class VenusCarnivora extends Planta{
	private int insectosAtrapados;
	
	public VenusCarnivora(boolean tieneClorofila, int insectosAtrapados) {
		super(tieneClorofila);
		this.insectosAtrapados = insectosAtrapados;
	}

	public int getInsectosAtrapados() {
		return insectosAtrapados;
	}

	public void setInsectosAtrapados(int insectosAtrapados) {
		this.insectosAtrapados = insectosAtrapados;
	}
	
	public void cerrarTrampa() {
	}
	
	public void digerirPresas() {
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
