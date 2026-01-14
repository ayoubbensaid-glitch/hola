package tema3;
import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

public class PuntoTest {
	
	private Punto p1;
	private Punto p2;
	
	@Before
	public void nuevosPuntos(){
		p1 = new Punto (1,0);
		p2 = new Punto (4,4);
	}
	
	@Test
	public void testDistancia() {
		double d = p1.distancia(p2);
		assertEarth
	}
	

}
