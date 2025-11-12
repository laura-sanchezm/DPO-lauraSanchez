package uniandes.dpoo.hamburguesas.tests;

import uniandes.dpoo.hamburguesas.mundo.*;

import static org.junit.jupiter.api.Assertions.*;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;


import org.junit.jupiter.api.*;

public class PedidoTest {
	
	private Pedido pedido;
	
	
	@BeforeEach
	void setUp() throws Exception {
		
		pedido = new Pedido("laura", "cra 15");
		pedido.agregarProducto(new ProductoMenu("corral", 14000));
		pedido.agregarProducto(new ProductoMenu("gaseosa", 5000));
	}
	
	@AfterEach
	void tearDown() {
		pedido = null;
	}
	
	@Test
	void testID() {
		// revisa que si incremente id por 1
		Pedido p1 = new Pedido("A", "cra A");
		Pedido p2 = new Pedido("B", "Cra B");
		assertTrue(p1.getIdPedido()>=0);
		assertEquals(p1.getIdPedido()+1, p2.getIdPedido());
	}
	
	@Test
	void testNombre() {
		assertEquals("laura", pedido.getNombreCliente());
	}
	
	@Test
	void precioTotal() {
		int precioEsperado = (14000 + 5000);
		precioEsperado = (int) (precioEsperado * 1.19);
		assertEquals(precioEsperado, pedido.getPrecioTotalPedido());
	}
	
	
	@Test
	// revisa si el precio se ajusta bien, al agregar producto
	void testAgregarProducto() {
		
		pedido.agregarProducto(new ProductoMenu("papas medianas", 5500));
		int suma = 14000 + 5000 + 5500;
        int iva  = (int) (suma * 0.19);
        int esperado = suma + iva;

        assertEquals(esperado, pedido.getPrecioTotalPedido());
		
        String factura = pedido.generarTextoFactura();
        assertTrue(factura.contains("papas medianas"));
	}
	
	
	@Test
	void testGenerarFactura() {
		String texto = pedido.generarTextoFactura();
		assertTrue(texto.contains("laura"));
		assertTrue(texto.contains("cra 15"));
		assertTrue(texto.contains("corral"));
		assertTrue(texto.contains("gaseosa"));
	}
	
	@Test
	void testGuardarFactura() throws Exception {
		File temporal = File.createTempFile("factura-", ".txt");
		String esperado = pedido.generarTextoFactura();
		pedido.guardarFactura(temporal);
		assertTrue(temporal.exists(), "El archivo no se creo");
	    assertTrue(temporal.length() > 0, "archivo vacio");
	    
	    String contenido = Files.readString(temporal.toPath(), StandardCharsets.UTF_8);
	    assertEquals(esperado, contenido);
	}

}
