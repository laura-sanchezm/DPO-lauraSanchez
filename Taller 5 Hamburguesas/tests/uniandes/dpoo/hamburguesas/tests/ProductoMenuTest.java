package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;

public class ProductoMenuTest {
	
	private ProductoMenu productoMenu1;
	
	@BeforeEach
	void setUp( ) throws Exception{
		productoMenu1 = new ProductoMenu("corral", 14000);
	}
	
	
	
	@Test
	void testGetNombre() {
		assertEquals("corral", productoMenu1.getNombre(), "El nombre no es el esperado");
	}
	
	@Test
	void testGetPrecio() {
		assertEquals(14000, productoMenu1.getPrecio(), "El precio no es el esperado");
	}
	
	@Test
	void testGenerarTextoFactura() {
		String textoEsperado = productoMenu1.generarTextoFactura(); 
		assertTrue(textoEsperado.startsWith("corral"), "Factura debe inciar con nombre");
		assertTrue(textoEsperado.contains("14000"), "No coincide con precio esperado");
	}
	
	@AfterEach
    void tearDown( ) throws Exception
    {
		productoMenu1 = null;
    }

}
