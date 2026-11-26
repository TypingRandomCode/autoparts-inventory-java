package gestorAutopartes.modelo;

import java.io.Serial;
import java.io.Serializable;
/**
 * Represents an automotive part in the inventory.
 * Implements {@link Serializable} to support binary file persistence.
 */
public class Pieza implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    private int id;
    private String nombre;
    private String referencia;
    private String marca;
    private String modeloCompatible;
    private Categoria categ;
    private double precio;
    private int stock;

    /**
     * Creates a new part with all its attributes.
     *
     * @param id               unique identifier (use 0 if not yet persisted)
     * @param nombre           descriptive name of the part
     * @param referencia       unique SKU reference code
     * @param marca            part manufacturer/brand
     * @param modeloCompatible compatible vehicle model
     * @param stock            available units in inventory
     * @param categ            part category
     * @param precio           unit price in euros
     */
    public Pieza(int id, String nombre, String referencia, String marca, String modeloCompatible, int stock, Categoria categ, double precio) {
        this.id = id;
        this.nombre = nombre;
        this.referencia = referencia;
        this.marca = marca;
        this.modeloCompatible = modeloCompatible;
        this.categ = categ;
        this.precio = precio;
        this.stock = stock;
    }

    public int getId(){
        return this.id;
    }
    public String getNombre(){
        return this.nombre;
    }

    public Categoria getCateg(){
        return this.categ;
    }

    public String getReferencia() {
        return referencia;
    }

    public String getMarca() {
        return marca;
    }

    public String getModeloCompatible() {
        return modeloCompatible;
    }

    public double getPrecio() {
        return precio;
    }

    public int getStock() {
        return stock;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setReferencia(String referencia) {
        this.referencia = referencia;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setModeloCompatible(String modeloCompatible) {
        this.modeloCompatible = modeloCompatible;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public void setCateg(Categoria categ) {
        this.categ = categ;
    }
}
