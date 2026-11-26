package gestorAutopartes.modelo;

import java.util.List;
/**
 * Interface defining the persistence contract for the auto parts inventory manager.
 * Any storage implementation (file, database, mock) must fulfill this contract.
 * @author David Espinal
 */
public interface IModelo {
    /**
     * Adds a new part to the persistence layer.
     *
     * @param pieza {@link Pieza} object to save. If the ID is 0,
     *              the implementation will assign a valid one.
     */
     void anyadirPieza(Pieza pieza);

    /**
     * Finds and returns a part by its unique identifier.
     *
     * @param id identifier of the part to retrieve
     * @return the matching {@link Pieza}, or {@code null} if not found
     */
     Pieza leerPieza(int id);

    /**
     * Returns all stored parts.
     *
     * @return list of all parts; empty if none exist
     */
     List<Pieza> leerTodo();

    /**
     * Replaces the data of an existing part.
     *
     * @param id    identifier of the part to update
     * @param pieza object containing the updated data
     */
     void actualizarPieza(int id, Pieza pieza);

    /**
     * Deletes the part with the given identifier.
     *
     * @param id identifier of the part to delete
     */
     void eliminarPieza(int id);

    /**
     * Searches for parts whose name, SKU reference, brand, compatible model, or category
     * contain the given text.
     *
     * @param texto search query (case-insensitive)
     * @return list of matching parts; empty if no results are found
     */
     List<Pieza> buscarPiezas(String texto);

    /**
     * Filters parts by category.
     *
     * @param categ category to filter by
     * @return list of parts belonging to that category
     */
     List<Pieza> PiezaPorCateg(Categoria categ);

    /**
     * Updates the stock of a part to the given value.
     *
     * @param id       identifier of the part
     * @param cantidad new total stock for the part (must be >= 0)
     */
     void actualizarStock(int id, int cantidad);

    /**
     * Persists data and releases resources (closes DB connection or writes file).
     * Must always be called before closing the application.
     */
     void guardarDatos();
}
