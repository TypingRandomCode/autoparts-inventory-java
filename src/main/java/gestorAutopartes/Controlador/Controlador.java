package gestorAutopartes.Controlador;
import gestorAutopartes.Modelo.Pieza;
import gestorAutopartes.Modelo.IModelo;
import gestorAutopartes.Modelo.Categoria;
import Vistas.VistaPrincipal;


public class Controlador {
    private IModelo modelo;
    private VistaPrincipal vistaPrincipal;
    public Controlador(IModelo modelo) {
        this.modelo = modelo;
        this.vistaPrincipal = new VistaPrincipal(this);
    }
    public void iniciar(){}

    public void onNavegar(String texto){}

    public void onNuevaPiza(Pieza pieza){
        modelo.anyadirPieza(pieza);
    }

    public void onEditar(int id, Pieza pieza){
        modelo.actualizarPieza(id,pieza);
    }

    public void onEliminar(int id){
        modelo.eliminarPieza(id);
    }

    public void onBuscar(int texto){
        //modelo.buscarPiezas(id);
    }

    public  void onFiltarCategoria(Categoria categ){}

    public void onActualizarStock(int id, int stock){
        modelo.actualizarStock(id, stock);
    }

    public void onGuardar(){
        modelo.guardarDatos();
    }

    private void actualizarInventario(){

    }
}
