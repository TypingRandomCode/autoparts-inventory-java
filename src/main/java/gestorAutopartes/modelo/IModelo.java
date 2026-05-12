package gestorAutopartes.modelo;

import java.util.List;

public interface IModelo {
    public void anyadirPieza(Pieza pieza);
    public Pieza leerPieza(int id);
    public List<Pieza> leerTodo();
    public void actualizarPieza(int id, Pieza pieza);
    public void eliminarPieza(int i);
    public List<Pieza> buscarPiezas(String texto);
    public List<Pieza> PiezaPorCateg(Categoria categ);
    public void actualizarStock(int i, int cantidad);
    public void guardarDatos();
}
