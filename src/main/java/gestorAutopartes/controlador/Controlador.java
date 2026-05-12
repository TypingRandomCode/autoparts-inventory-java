package gestorAutopartes.controlador;
import gestorAutopartes.modelo.Pieza;
import gestorAutopartes.modelo.IModelo;
import gestorAutopartes.modelo.Categoria;
import gestorAutopartes.vistas.VistaPrincipal;

import java.util.List;

/**
 * Controlador principal de la aplicación siguiendo el patrón MVC.
 * Actúa como intermediario entre la vista (consola) y el modelo de datos,
 * delegando todas las operaciones de persistencia a {@link IModelo}.
 */
public class Controlador {
    private IModelo modelo;
    private VistaPrincipal vistaPrincipal;


    /**
     * Crea el controlador con el modelo de persistencia indicado.
     *
     * @param modelo implementación de {@link IModelo} a utilizar
     *               (puede ser {@code ModeloDB}, {@code ModeloFichero}, etc.)
     */
    public Controlador(IModelo modelo) {
        this.modelo = modelo;
        this.vistaPrincipal = new VistaPrincipal(this);
    }
    public void iniciar(){

    }

    public void navegar(String texto){

    }

    public void nuevaPiza(Pieza pieza){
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

    public void buscar(String texto){
        List<Pieza> busqueda = modelo.buscarPiezas(texto);
    }

    public  void filtarCategoria(Categoria categ){
        List<Pieza> busqueda = modelo.PiezaPorCateg(categ);
    }

    public void atualizarStock(int id, int stock){
        modelo.actualizarStock(id, stock);
    }

    public void guardar(){
        modelo.guardarDatos();
    }

    private void actualizarInventario(){
        List<Pieza> actualizar = modelo.leerTodo();
    }
}
