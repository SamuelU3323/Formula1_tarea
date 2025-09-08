package formula1;
import java.util.List;

public class Piloto extends Trabajador {

	private List<String> eventosPublicitarios;
    
	public Piloto(String nombre, int edad, String cargo, String nacionalidad, List<String> eventosPublicitarios) {
        super(nombre, edad, cargo, nacionalidad);
        this.eventosPublicitarios = eventosPublicitarios;
    }
    
	public List<String> getEventosPublicitarios() { 
		return eventosPublicitarios; 
		}
    
	public void setEventosPublicitarios(List<String> eventosPublicitarios) { 
		this.eventosPublicitarios = eventosPublicitarios; 
		}
}
