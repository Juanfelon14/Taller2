package mundo;

public abstract class Animal implements SerVivo{
	private String edad;
	
	public Animal(String edad) {
		this.edad = edad;
	}
	
	public String getEdad() {
		return edad;
	}

	public void setEdad(String edad) {
		this.edad = edad;
	}

	public abstract void hacerSonido();
}
