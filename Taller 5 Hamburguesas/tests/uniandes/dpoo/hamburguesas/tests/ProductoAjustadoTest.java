package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.*;
import org.junit.jupiter.api.Test;


import uniandes.dpoo.hamburguesas.mundo.ProductoAjustado;
import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;

public class ProductoAjustadoTest {

private ProductoMenu base;
private ProductoAjustado productoAjustado1;
	
	@BeforeEach
	void setUp( ) throws Exception{
		base = new ProductoMenu("corral", 14000);
		productoAjustado1 = new ProductoAjustado(base);
	}
	
	@AfterEach
	void tearDown() {
		base = null;
		productoAjustado1 = null;
	}
	
	@Test
	void testNombre() {
		assertEquals("corral", productoAjustado1.getNombre(), "nombre debe ser igual");		
	}
	
	@Test
	void testPrecio() {
		int precio = productoAjustado1.getPrecio();
		assertEquals(14000, precio, "precio debe ser igual");
	}
	
	@Test
	void testGenerarFactura() {
		String texto = productoAjustado1.generarTextoFactura();
		assertTrue(texto.startsWith("corral"), "Factura debe inciar con nombre");
		assertTrue(texto.contains("14000"), "No coincide con precio esperado");
	}

}
