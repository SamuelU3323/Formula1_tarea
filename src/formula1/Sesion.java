package formula1;

public class Sesion {
   
	protected String ubicacion;
    
	protected int duracion;
    
	public Sesion(String ubicacion, int duracion) {
        this.ubicacion = ubicacion;
        this.duracion = duracion;
    }
    
	public String getUbicacion() { 
		return ubicacion; 
		}
    
	public void setUbicacion(String ubicacion) { 
		this.ubicacion = ubicacion; 
		}
    
	public int getDuracion() { 
		return duracion; 
		}
    
	public void setDuracion(int duracion) { 
		this.duracion = duracion; 
		}
}
