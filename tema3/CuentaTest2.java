package tema3;

import static org.junit.Assert.*;


import org.junit.BeforeClass;
import org.junit.Test;

public class CuentaTest2 {
	private static Cuenta c1;
	
	@BeforeClass
	public static void nuevaCuenta() {
		c1 = new Cuenta  ("ES24111111111111111111", 100);
	}
	@Test
	public void testGetSaldo() {
		assertEquals(300, c1.getSaldo(), 0.001);
	}

	@Test
	public void testSetSaldo() {
		c1.setSaldo(200);
		assertEquals(200, c1.getSaldo(), 0.001);
	}

	@Test
	public void testIngresarDinero() {
		c1.ingresarDinero(200);
		assertEquals(300, c1.getSaldo(), 0.001);	
	}

	@Test
	public void testExtraerDinero() {
		
		try {
			c1 = new Cuenta  ("ES24111111111111111111", 100);
			c1.extraerDinero(120);
			fail("ERROR. se deberia haber generado la excepcion porque el saldo es negativo");
		} catch(ArithmeticException e)
		{
		
		}
	}

}
