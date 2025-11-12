package uniandes.dpoo.hamburguesas.tests;

import uniandes.dpoo.hamburguesas.mundo.Combo;
import uniandes.dpoo.hamburguesas.mundo.*;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

import org.junit.jupiter.api.*;

public class ComboTest {
	
	private Combo combo;
	private ArrayList<ProductoMenu> items;
	
	@BeforeEach
	void setUp() throws Exception{
		items = new ArrayList<>();
        items.add(new ProductoMenu("corral", 14000));
        items.add(new ProductoMenu("papas medianas", 5500));
        items.add(new ProductoMenu("gaseosa", 5000));

        combo = new Combo("combo corral", 0.10, items);
        System.out.println(combo.generarTextoFactura());
	}
	
	
	
	@AfterEach
	void tearDown() {
		combo = null;
		items = null;
		
	}
	
	@Test
	void testGetNombre() {
        assertEquals("combo corral", combo.getNombre(),
            "El nombre del combo debe ser combo corral");
    }
	
	@Test
	void testPrecio() {
		int precio = combo.getPrecio();
		int esperado = (int) ((14000 + 5500 + 5000)*(1-0.10));
		assertEquals(esperado, precio);
	}
	
	@Test
	void testFactura() {
		String texto = combo.generarTextoFactura();
		assertTrue(texto.contains("combo corral"));
		assertTrue(texto.contains("0.1"));
		assertTrue(texto.contains(String.valueOf(combo.getPrecio())));
	}
	
}
