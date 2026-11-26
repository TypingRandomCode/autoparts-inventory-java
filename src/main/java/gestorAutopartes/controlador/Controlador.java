package gestorAutopartes.controlador;
import gestorAutopartes.modelo.Pieza;
import gestorAutopartes.modelo.IModelo;
import gestorAutopartes.modelo.Categoria;

import java.util.List;

/**
 * Main application controller following the MVC pattern.
 * Acts as an intermediary between the views (Swing/CLI) and the data model,
 * delegating all persistence operations to {@link IModelo}.
 */
public class Controlador {
    private IModelo modelo;


    /**
     * Creates the controller with the specified persistence model.
     *
     * @param modelo {@link IModelo} implementation to use
     *               (e.g., {@code ModeloDB}, {@code ModeloFichero}, {@code ModeloMockUp})
     */
    public Controlador(IModelo modelo) {
        this.modelo = modelo;
    }

    public void nuevaPieza(Pieza pieza){
        modelo.anyadirPieza(pieza);
    }

    public List<Pieza> leerTodo() {
        return modelo.leerTodo();
    }

    public Pieza leerPieza(int id) {
        return modelo.leerPieza(id);
    }

    public void editar(int id, Pieza pieza){
        modelo.actualizarPieza(id,pieza);
    }

    public void eliminar(int id){
        modelo.eliminarPieza(id);
    }

    public List<Pieza> buscar(String texto){
        return modelo.buscarPiezas(texto);
    }

    public  List<Pieza> filtrarCategoria(Categoria categ){
        return modelo.PiezaPorCateg(categ);
    }

    public void actualizarStock(int id, int stock){
        modelo.actualizarStock(id, stock);
    }

    public void guardar(){
        modelo.guardarDatos();
    }

}
