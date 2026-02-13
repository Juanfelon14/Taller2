package mundo;

public class Perro extends Mascota{
	private int nivelDeEnergia;
	private boolean esLazarillo;
	
	public Perro(int edad, String nombre, int nivelDeEnergia, boolean esLazarillo) {
		super(nombre);
		this.nivelDeEnergia = nivelDeEnergia;
		this.esLazarillo = esLazarillo;
	}

	public int getNivelDeEnergia() {
		return nivelDeEnergia;
	}

	public void setNivelDeEnergia(int nivelDeEnergia) {
		this.nivelDeEnergia = nivelDeEnergia;
	}

	public boolean isEsLazarillo() {
		return esLazarillo;
	}

	public void setEsLazarillo(boolean esLazarillo) {
		this.esLazarillo = esLazarillo;
	}
	
	public void traerObjeto(String objeto) {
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
