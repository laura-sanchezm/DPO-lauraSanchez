package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

import org.junit.jupiter.api.*;

import uniandes.dpoo.hamburguesas.excepciones.*;
import uniandes.dpoo.hamburguesas.mundo.*;

public class RestauranteTest {
	
	private Restaurante restaurante;
	
	private final File ingredientesReal = new File("data/ingredientes.txt");
    private final File menuReal = new File("data/menu.txt");
    private final File combosReal = new File("data/combos.txt");
    
    private final File ingredientesPrueba = new File("data/ingredientes-duplicados.txt");
    private final File menuPrueba = new File("data/menu-duplicado.txt");
    private final File combosPrueba = new File("data/combos-faltante.txt");
    
    private static final File FACTURAS_DIR = new File("./facturas/");
    
    @BeforeEach
    void setUp() {
        restaurante = new Restaurante();

        // Verificar que esten los archivos
        assertTrue(ingredientesReal.exists(), "Falta data/ingredientes.txt");
        assertTrue(menuReal.exists(), "Falta data/menu.txt");
        assertTrue(combosReal.exists(), "Falta data/combos.txt");

        if (!FACTURAS_DIR.exists()) {
            FACTURAS_DIR.mkdirs();
        }
    }

    @Test
    void testCargarInformacion_OK_yGenerarFactura() throws Exception {
        restaurante.cargarInformacionRestaurante(ingredientesReal, menuReal, combosReal);

        assertFalse(restaurante.getIngredientes().isEmpty());
        assertFalse(restaurante.getMenuBase().isEmpty());
        assertFalse(restaurante.getMenuCombos().isEmpty());

        restaurante.iniciarPedido("laura", "cra 15");
        Pedido p = restaurante.getPedidoEnCurso();

        ProductoMenu corral = restaurante.getMenuBase().stream()
                .filter(prod -> prod.getNombre().equals("corral"))
                .findFirst().orElseThrow();

        Combo combo = restaurante.getMenuCombos().get(0);

        p.agregarProducto(corral);
        p.agregarProducto(combo);

        int id = p.getIdPedido();
        restaurante.cerrarYGuardarPedido();

        File factura = new File(FACTURAS_DIR, "factura_" + id + ".txt");
        assertTrue(factura.exists(), "No se creó factura: " + factura.getAbsolutePath());

        String contenido = Files.readString(factura.toPath(), StandardCharsets.UTF_8);
        assertTrue(contenido.contains("laura"));
        assertTrue(contenido.contains("corral"));
        assertTrue(contenido.toLowerCase().contains("precio"));
    }


    @Test
    void testIngredienteRepetido() {
        assertThrows(HamburguesaException.class, () -> {
            restaurante.cargarInformacionRestaurante(ingredientesPrueba, menuReal, combosReal);
        });
    }

    @Test
    void testProductoRepetido() {
        assertThrows(HamburguesaException.class, () -> {
            restaurante.cargarInformacionRestaurante(ingredientesReal, menuPrueba, combosReal);
        });
    }

    @Test
    void testComboConProductoFaltante() {
        assertThrows(HamburguesaException.class, () -> {
            restaurante.cargarInformacionRestaurante(ingredientesReal, menuReal, combosPrueba);
        });
    }

    @Test
    void testIniciarPedido_Doble() throws Exception {
        restaurante.cargarInformacionRestaurante(ingredientesReal, menuReal, combosReal);
        restaurante.iniciarPedido("A", "X");

        assertThrows(YaHayUnPedidoEnCursoException.class, () -> {
            restaurante.iniciarPedido("B", "Y");
        });
    }

    @Test
    void testCerrarSinPedido() {
        assertThrows(NoHayPedidoEnCursoException.class, () -> {
            restaurante.cerrarYGuardarPedido();
        });
    }
}
