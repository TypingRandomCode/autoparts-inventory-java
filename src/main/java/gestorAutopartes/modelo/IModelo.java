package gestorAutopartes.modelo;

import java.util.List;
/**
 * Interfaz que define las operaciones de persistencia para el gestor de autopartes.
 * Cualquier implementación (fichero, base de datos, mock) debe cumplir este contrato.
 */
public interface IModelo {
    /**
     * Añade una nueva pieza al sistema de persistencia.
     *
     * @param pieza objeto {@link Pieza} a guardar. El id puede ser 0,
     *              la implementación asignará uno válido.
     */
     void anyadirPieza(Pieza pieza);

    /**
     * Busca y devuelve una pieza por su identificador único.
     *
     * @param id identificador de la pieza a buscar
     * @return la {@link Pieza} encontrada, o {@code null} si no existe
     */
     Pieza leerPieza(int id);

    /**
     * Devuelve todas las piezas almacenadas.
     *
     * @return lista con todas las piezas; vacía si no hay ninguna
     */
     List<Pieza> leerTodo();

    /**
     * Reemplaza los datos de una pieza existente.
     *
     * @param id    identificador de la pieza a modificar
     * @param pieza objeto con los nuevos datos
     */
     void actualizarPieza(int id, Pieza pieza);

    /**
     * Elimina la pieza con el identificador dado.
     *
     * @param id identificador de la pieza a eliminar
     */
     void eliminarPieza(int id);

    /**
     * Busca piezas cuyo nombre, referencia o marca contengan el texto indicado.
     *
     * @param texto cadena a buscar (no distingue mayúsculas)
     * @return lista de piezas que coinciden; vacía si no hay resultados
     */
     List<Pieza> buscarPiezas(String texto);

    /**
     * Filtra las piezas por categoría.
     *
     * @param categ categoría por la que filtrar
     * @return lista de piezas de esa categoría
     */
     List<Pieza> PiezaPorCateg(Categoria categ);

    /**
     * Modifica el stock de una pieza sumando la cantidad indicada.
     * Usa valores negativos para reducir stock.
     *
     * @param id      identificador de la pieza
     * @param cantidad cantidad a sumar (puede ser negativa)
     */
     void actualizarStock(int id, int cantidad);

    /**
     * Persiste los datos y libera los recursos (cierra conexión o fichero).
     * Debe llamarse siempre antes de cerrar la aplicación.
     */
     void guardarDatos();
}
