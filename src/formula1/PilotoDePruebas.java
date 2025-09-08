package formula1;
import java.util.List;
public class PilotoDePruebas extends Piloto {
   
	private List<Test> tests;
    
	public PilotoDePruebas(String nombre, int edad, String cargo, String nacionalidad, List<String> eventosPublicitarios, List<Test> tests) {
        super(nombre, edad, cargo, nacionalidad, eventosPublicitarios);
        this.tests = tests;
    }
    
	public List<Test> getTests() { 
		return tests;
		}
    
	public void setTests(List<Test> tests) { 
		this.tests = tests; 
		}
}
