package formula1;
import java.util.List;

public class PilotoTitular extends Piloto {
    private int puntos;
    public PilotoTitular(String nombre, int edad, String cargo, String nacionalidad, List<String> eventosPublicitarios, int puntos) {
        super(nombre, edad, cargo, nacionalidad, eventosPublicitarios);
        this.puntos = puntos;
    }
    public int getPuntos() { 
    	return puntos; 
    	}
    
    public void setPuntos(int puntos) {
    	this.puntos = puntos;
    	}
}
