package mundo;

public abstract class Planta implements SerVivo{
	private boolean tieneClorofila; 
	
	public Planta(boolean tieneClorofila) {
		this.tieneClorofila = tieneClorofila;
	}

	public boolean isTieneClorofila() {
		return tieneClorofila;
	}

	public void setTieneClorofila(boolean tieneClorofila) {
		this.tieneClorofila = tieneClorofila;
	}
	
	public abstract void hacerFotosintesis();
	
	public abstract void esparcirSemillas();
}
