package formula1;
import java.util.List;
public class Test {
    
	private List<String> objetivos;
    
	private List<String> resultados;
    
	private List<Sesion> sesiones;
    
	public Test(List<String> objetivos, List<String> resultados, List<Sesion> sesiones) {
        this.objetivos = objetivos;
        this.resultados = resultados;
        this.sesiones = sesiones;
    }
    
	public List<String> getObjetivos() { 
		return objetivos; 
		}
    
	public void setObjetivos(List<String> objetivos) { 
		this.objetivos = objetivos; 
		}
    
	public List<String> getResultados() { 
		return resultados; 
		}
    
	public void setResultados(List<String> resultados) { 
		this.resultados = resultados; 
		}
    
	public List<Sesion> getSesiones() { 
		return sesiones; 
		}
    
	public void setSesiones(List<Sesion> sesiones) { 
		this.sesiones = sesiones; 
		}
}
