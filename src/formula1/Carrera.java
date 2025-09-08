package formula1;

public class Carrera extends Sesion {

	private PilotoTitular pilotoTitular;
    
	public Carrera(String ubicacion, int duracion, PilotoTitular pilotoTitular) {
        super(ubicacion, duracion);
        this.pilotoTitular = pilotoTitular;
    }
    
	public PilotoTitular getPilotoTitular() { 
		return pilotoTitular; 
		}
    
	public void setPilotoTitular(PilotoTitular pilotoTitular) { 
		this.pilotoTitular = pilotoTitular; 
		}
}
