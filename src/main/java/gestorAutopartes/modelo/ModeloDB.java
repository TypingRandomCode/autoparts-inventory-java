package gestorAutopartes.modelo;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * {@link IModelo} implementation that persists data in an embedded
 * Apache Derby database. The database is automatically created in the
 * project directory if it does not exist.
 */
public class ModeloDB implements IModelo{
    private static final String URL = "jdbc:derby:autopartes;create=true";
    private Connection conexion;

    public ModeloDB(){
        conectar();
    }

    /**
     * Opens the connection with Derby and initializes the table if needed.
     * Called automatically when instantiating this class.
     */
    private void conectar() {
        try {
            conexion = DriverManager.getConnection(URL);
            inicializarBD();
            System.out.println("Conexión exitosa!");
            System.out.println("Tablas creadas correctamente");
        } catch (SQLException ex) {
            System.err.println("Error al conectar: " + ex.getMessage());
        }
    }
    /**
     * Closes the database connection.
     * Equivalent to {@link #guardarDatos()}.
     */
    private void desconectar(){
        try{
            if(conexion!=null && !conexion.isClosed()){
                conexion.close();
                System.out.println("Conexión cerrada!");
            }
        }catch(SQLException ex){
            System.err.println("Error al desconectar conexion! " + ex.getMessage());
        }
    }

    /** {@inheritDoc} */
    @Override
    public void anyadirPieza(Pieza pieza) {
        String sql = "INSERT INTO piezas (nombre, referencia, marca, modeloCompatible, categoria, precio, stock) VALUES (?, ?, ?, ?, ?, ?, ?)";
    try(PreparedStatement ps = conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){
        ps.setString(1, pieza.getNombre());
        ps.setString(2, pieza.getReferencia());
        ps.setString(3, pieza.getMarca());
        ps.setString(4, pieza.getModeloCompatible());
        ps.setString(5, pieza.getCateg().name());
        ps.setDouble(6, pieza.getPrecio());
        ps.setInt(7, pieza.getStock());

        ps.executeUpdate();
        try (ResultSet rs = ps.getGeneratedKeys()) {
            if (rs.next()) {
                pieza.setId(rs.getInt(1));
            }
        }
    } catch (SQLException e) {
        System.err.println("Error al insertar el pieza: " + e.getMessage());
    }

    }

    /** {@inheritDoc} */
    @Override
    public Pieza leerPieza(int id) {
        String sql = "SELECT * FROM piezas WHERE id = ?";
        try(PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1,id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return ormPieza(rs);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al leer el pieza: " + e.getMessage());
        }
        return null;
    }

    /** {@inheritDoc} */
    @Override
    public List<Pieza> leerTodo() {
        String sql = "SELECT * FROM piezas";
        List<Pieza> listaPiezas = new ArrayList<>();

        try(Statement st = conexion.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()){
                listaPiezas.add(ormPieza(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error al las piezas: " + e.getMessage());
        }
        return listaPiezas;
    }

    /** {@inheritDoc} */
    @Override
    public void actualizarPieza(int id, Pieza pieza) {
        String sql = "UPDATE piezas SET nombre=?, referencia=?, marca=?, modeloCompatible=?, categoria=?, precio=?, stock=? WHERE id=?";
        try(PreparedStatement ps = conexion.prepareStatement(sql)){
            ps.setString(1, pieza.getNombre());
            ps.setString(2, pieza.getReferencia());
            ps.setString(3, pieza.getMarca());
            ps.setString(4, pieza.getModeloCompatible());
            ps.setString(5, pieza.getCateg().name());
            ps.setDouble(6, pieza.getPrecio());
            ps.setInt(7, pieza.getStock());
            ps.setInt(8, id);

            ps.executeUpdate();


        }catch(SQLException ex){
            System.err.println("Error al actualizar el pieza: " + ex.getMessage());
        }
    }

    /** {@inheritDoc} */
    @Override
    public void eliminarPieza(int id) {
        String sql = "DELETE FROM piezas WHERE id = ?";
        try(PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error al eliminar el pieza: " + e.getMessage());
        }
    }

    /** {@inheritDoc} */
    @Override
    public List<Pieza> buscarPiezas(String texto) {
        List<Pieza> listaPiezas = new ArrayList<>();
        String sql = "SELECT * FROM piezas WHERE UPPER(nombre) LIKE ? OR  UPPER(referencia) LIKE ? OR UPPER(marca) LIKE ?  OR UPPER(modeloCompatible) LIKE ? OR UPPER(categoria) LIKE ?";
        String busquedaSQL = "%" + texto + "%";
        busquedaSQL = busquedaSQL.toUpperCase();
        try(PreparedStatement ps = conexion.prepareStatement(sql)){
            ps.setString(1, busquedaSQL);
            ps.setString(2, busquedaSQL);
            ps.setString(3, busquedaSQL);
            ps.setString(4, busquedaSQL);
            ps.setString(5, busquedaSQL);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    listaPiezas.add(ormPieza(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al buscar el pieza: " + e.getMessage());
        }
        return listaPiezas;
    }

    @Override
    public List<Pieza> PiezaPorCateg(Categoria categ) {
        List<Pieza> piezasCateg = new ArrayList<>();
        String sql = "SELECT * FROM piezas WHERE categoria = ?";
        try(PreparedStatement ps = conexion.prepareStatement(sql)){
            ps.setString(1, categ.name());
            try (ResultSet rs = ps.executeQuery()) {
                while(rs.next()) piezasCateg.add(ormPieza(rs));
            }
        } catch(SQLException e){
            System.err.println("Error al filtrar por categoría: " + e.getMessage());
        }
        return piezasCateg;
    }

    /** {@inheritDoc} */
    @Override
    public void actualizarStock(int id, int cantidad) {
        String sql = "UPDATE piezas SET stock=? WHERE id=?";
        try(PreparedStatement ps = conexion.prepareStatement(sql)){
            ps.setInt(1, cantidad);
            ps.setInt(2, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error al actualizar el stock de la pieza: " + e.getMessage());
        }
    }

    /** {@inheritDoc} */
    @Override
    public void guardarDatos() {
        desconectar();
    }

    /**
     * Maps a {@link ResultSet} row to a {@link Pieza} object.
     * Centralizes ORM mapping to avoid code duplication.
     *
     * @param rs ResultSet positioned at the row to read
     * @return {@link Pieza} populated with the row's data
     * @throws SQLException if a column is missing or a read error occurs
     */
    private Pieza ormPieza(ResultSet rs) throws SQLException {
        return new Pieza(
                rs.getInt("id"),
                rs.getString("nombre"),
                rs.getString("referencia"),
                rs.getString("marca"),
                rs.getString("modeloCompatible"),
                rs.getInt("stock"),
                Categoria.valueOf(rs.getString("categoria")),
                rs.getDouble("precio")
        );
    }

    /**
     * Creates the {@code piezas} table if it does not exist yet.
     * If it already exists (SQLState {@code X0Y32}), does nothing.
     *
     * @throws SQLException if an error other than table-already-exists occurs
     */
    private void inicializarBD() throws SQLException {
        String sql = "CREATE TABLE piezas (" +
                "  id               INT GENERATED BY DEFAULT AS IDENTITY PRIMARY KEY," +
                "  referencia       VARCHAR(50)   NOT NULL UNIQUE," +
                "  nombre           VARCHAR(100)  NOT NULL," +
                "  marca            VARCHAR(50)   NOT NULL," +
                "  modeloCompatible VARCHAR(100)," +
                "  precio           DECIMAL(10,2) NOT NULL," +
                "  stock            INT           DEFAULT 0," +
                "  categoria        VARCHAR(20)   NOT NULL" +
                ")";
        try (Statement st = conexion.createStatement()) {
            st.executeUpdate(sql);
        } catch (SQLException e) {
            if (e.getSQLState().equals("X0Y32")) {
                System.out.println("Tabla ya existente");
            } else {
                System.err.println("Error al crear tabla: " + e.getMessage());
            }
        }
    }
}
