package gestorAutopartes.controlador;

import gestorAutopartes.modelo.Categoria;
import gestorAutopartes.modelo.ModeloMockUp;
import gestorAutopartes.modelo.Pieza;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ControladorTest {

    private Controlador controlador;

    @BeforeEach
    void setUp() {
        controlador = new Controlador(new ModeloMockUp());
    }

    @Test
    void leerTodoDevuelveDatosIniciales() {
        List<Pieza> piezas = controlador.leerTodo();
        assertEquals(3, piezas.size());
    }

    @Test
    void nuevaPiezaAsignaIdYSePuedeLeer() {
        Pieza nueva = new Pieza(0, "Bujía", "BJ-100", "NGK", "Mazda MX-5", 12, Categoria.MOTOR, 9.50);
        controlador.nuevaPieza(nueva);

        assertTrue(nueva.getId() > 0);
        Pieza encontrada = controlador.leerPieza(nueva.getId());
        assertNotNull(encontrada);
        assertEquals("Bujía", encontrada.getNombre());
    }

    @Test
    void editarActualizaDatosDePieza() {
        Pieza actualizada = new Pieza(1, "Filtro de aceite Pro", "FB-001", "Bosch", "Toyota Yaris GR", 15, Categoria.FILTROS, 19.99);
        controlador.editar(1, actualizada);

        Pieza leida = controlador.leerPieza(1);
        assertNotNull(leida);
        assertEquals("Filtro de aceite Pro", leida.getNombre());
        assertEquals(15, leida.getStock());
    }

    @Test
    void actualizarStockCambiaCantidad() {
        controlador.actualizarStock(1, 25);
        Pieza leida = controlador.leerPieza(1);
        assertNotNull(leida);
        assertEquals(25, leida.getStock());
    }

    @Test
    void buscarYFiltrarPorCategoriaFuncionan() {
        List<Pieza> porTexto = controlador.buscar("brembo");
        assertEquals(1, porTexto.size());
        assertEquals("FB-002", porTexto.get(0).getReferencia());

        List<Pieza> frenos = controlador.filtrarCategoria(Categoria.FRENOS);
        assertEquals(1, frenos.size());
    }

    @Test
    void eliminarBorraPieza() {
        controlador.eliminar(1);
        assertNull(controlador.leerPieza(1));
        assertEquals(2, controlador.leerTodo().size());
    }
}
