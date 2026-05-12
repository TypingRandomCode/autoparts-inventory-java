package gestorAutopartes.modelo;

import java.io.Serial;
import java.io.Serializable;
/**
 * Representa una pieza de automóvil en el inventario.
 * Implementa {@link Serializable} para permitir persistencia en fichero binario.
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
     * Crea una nueva pieza con todos sus datos.
     *
     * @param id               identificador único (usar 0 si aún no está persistida)
     * @param nombre           nombre descriptivo de la pieza
     * @param referencia       código SKU único de la pieza
     * @param marca            fabricante de la pieza
     * @param modeloCompatible vehículo con el que es compatible
     * @param stock            unidades disponibles en inventario
     * @param categ            categoría de la pieza
     * @param precio           precio de venta en euros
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
