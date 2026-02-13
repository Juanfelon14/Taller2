package mundo;
import java.util.ArrayList;

public class Santuario {
	private ArrayList<SerVivo> seres;
	
	public Santuario(){
		seres = new ArrayList<>();
	}

	public ArrayList<SerVivo> getSeres() {
		return seres;
	}

	public void setSeres(ArrayList<SerVivo> seres) {
		this.seres = seres;
	}
}
