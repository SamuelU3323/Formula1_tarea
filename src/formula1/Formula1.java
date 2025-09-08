package formula1;
import java.util.List;

public class Formula1 {
   
	private List<Escuderia> escuderias;
    
	public Formula1(List<Escuderia> escuderias) {
        this.escuderias = escuderias;
    }
    
	public List<Escuderia> getEscuderias() { 
		return escuderias; 
		}
    
	public void setEscuderias(List<Escuderia> escuderias) { 
		this.escuderias = escuderias; 
		}
}
