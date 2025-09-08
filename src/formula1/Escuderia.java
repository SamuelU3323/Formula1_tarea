package formula1;
import java.util.List;

public class Escuderia {

	private String nombre;
    
	private String nacionalidad;
    
	private List<Trabajador> ingenieros;
    
	private Trabajador teamPrincipal;
    
	private List<Piloto> pilotos;
    
	private List<Patrocinador> patrocinadores;
    
	public Escuderia(String nombre, String nacionalidad) {
        this.nombre = nombre;
        this.nacionalidad = nacionalidad;
    }
    
	public String getNombre() { 
		return nombre; 
		}
    
	public void setNombre(String nombre) { 
		this.nombre = nombre; 
		}
    
	public String getNacionalidad() { 
		return nacionalidad; 
		}
    
	public void setNacionalidad(String nacionalidad) { 
		this.nacionalidad = nacionalidad; 
		}
    
	public List<Trabajador> getIngenieros() { 
		return ingenieros; 
		}
    
	public void setIngenieros(List<Trabajador> ingenieros) { 
		this.ingenieros = ingenieros; 
		}
    
	public Trabajador getTeamPrincipal() { 
		return teamPrincipal; 
		}
    
	public void setTeamPrincipal(Trabajador teamPrincipal) { 
		this.teamPrincipal = teamPrincipal; 
		}
    
	public List<Piloto> getPilotos() { 
		return pilotos; 
		}
    
	public void setPilotos(List<Piloto> pilotos) { 
		this.pilotos = pilotos; 
		}
    
	public List<Patrocinador> getPatrocinadores() { 
		return patrocinadores; 
		}
    
	public void setPatrocinadores(List<Patrocinador> patrocinadores) { 
		this.patrocinadores = patrocinadores; 
		}
}

