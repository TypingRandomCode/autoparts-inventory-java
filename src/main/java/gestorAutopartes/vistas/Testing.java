package gestorAutopartes.vistas;

import gestorAutopartes.controlador.Controlador;
import gestorAutopartes.modelo.Categoria;
import gestorAutopartes.modelo.Pieza;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class Testing extends JFrame {
    private JPanel panel1;
    private JButton btnLimpiar;
    private JTextField Busqueda;
    private JComboBox busquedaCateg;
    private JTable tablaPiezas;
    private JButton anyadirButton;
    private JButton btnStock;
    private JButton eliminarButton;
    private JButton editarButton;
    private JButton btnBuscar;

    private final Controlador controlador;
    private final DefaultTableModel modeloTabla;

    private static final String[] COLUMNAS = {
            "ID", "Nombre", "Referencia", "Marca", "Modelo Compatible", "Categoría", "Stock", "Precio"
    };

    public Testing(Controlador controlador) {
        this.controlador = controlador;

        setTitle("Gestor de Autopartes");
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(900, 550));


        modeloTabla = new DefaultTableModel(COLUMNAS, 0) {
            @Override
            public boolean isCellEditable(int row, int col) { return false; }
        };
        tablaPiezas.setModel(modeloTabla);
        tablaPiezas.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        configurarRendererTabla();


        busquedaCateg.addItem("Todas");
        for (Categoria c : Categoria.values()) {
            busquedaCateg.addItem(c.name());
        }

        registrarEventos();
        cargarTabla(controlador.leerTodo());


        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                controlador.guardar();
                dispose();
            }
        });

        setContentPane(panel1);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }



    private void registrarEventos() {


        Busqueda.getDocument().addDocumentListener(new DocumentListener() {
            @Override public void insertUpdate(DocumentEvent e)  { buscar(); }
            @Override public void removeUpdate(DocumentEvent e)  { buscar(); }
            @Override public void changedUpdate(DocumentEvent e) { buscar(); }
        });

        btnBuscar.addActionListener(e -> buscar());


        btnLimpiar.addActionListener(e -> {
            Busqueda.setText("");
            busquedaCateg.setSelectedIndex(0);
            cargarTabla(controlador.leerTodo());
        });


        busquedaCateg.addActionListener(e -> filtrarCategoria());


        anyadirButton.addActionListener(e  -> abrirDialogoNueva());
        editarButton.addActionListener(e  -> abrirDialogoEditar());
        eliminarButton.addActionListener(e -> eliminarSeleccionada());
        btnStock.addActionListener(e      -> actualizarStock());
    }


    private void buscar() {
        String texto = Busqueda.getText().trim();
        if (texto.isEmpty()) {
            cargarTabla(controlador.leerTodo());
        } else {
            cargarTabla(controlador.buscar(texto));
        }
    }

    private void filtrarCategoria() {
        String seleccion = (String) busquedaCateg.getSelectedItem();
        if ("Todas".equals(seleccion)) {
            cargarTabla(controlador.leerTodo());
        } else {
            cargarTabla(controlador.filtrarCategoria(Categoria.valueOf(seleccion)));
        }
    }

    private void abrirDialogoNueva() {
        DialogoPieza dialogo = new DialogoPieza(this, null);
        Pieza nueva = dialogo.getPieza();
        if (nueva != null) {
            controlador.nuevaPieza(nueva);
            cargarTabla(controlador.leerTodo());
        }
    }

    private void abrirDialogoEditar() {
        int fila = tablaPiezas.getSelectedRow();
        if (fila < 0) { mostrarAviso("Selecciona una pieza primero."); return; }

        int id = (int) modeloTabla.getValueAt(fila, 0);
        Pieza actual = controlador.leerPieza(id);

        DialogoPieza dialogo = new DialogoPieza(this, actual);
        Pieza editada = dialogo.getPieza();
        if (editada != null) {
            controlador.editar(id, editada);
            cargarTabla(controlador.leerTodo());
        }
    }

    private void eliminarSeleccionada() {
        int fila = tablaPiezas.getSelectedRow();
        if (fila < 0) { mostrarAviso("Selecciona una pieza primero."); return; }

        int id = (int) modeloTabla.getValueAt(fila, 0);
        int confirm = JOptionPane.showConfirmDialog(
                this, "¿Eliminar la pieza con ID " + id + "?",
                "Confirmar eliminación", JOptionPane.YES_NO_OPTION
        );
        if (confirm == JOptionPane.YES_OPTION) {
            controlador.eliminar(id);
            cargarTabla(controlador.leerTodo());
        }
    }

    private void actualizarStock() {
        int fila = tablaPiezas.getSelectedRow();
        if (fila < 0) { mostrarAviso("Selecciona una pieza primero."); return; }

        int id = (int) modeloTabla.getValueAt(fila, 0);
        String input = JOptionPane.showInputDialog(
                this, "Nuevo stock:", "Actualizar stock", JOptionPane.QUESTION_MESSAGE
        );
        if (input == null) return;

        try {
            int nuevoStock = Integer.parseInt(input.trim());

            if (nuevoStock < 0) {                          // ← validación añadida
                mostrarAviso("El stock no puede ser negativo.");
                return;
            }

            controlador.actualizarStock(id, nuevoStock);
            cargarTabla(controlador.leerTodo());
        } catch (NumberFormatException ex) {
            mostrarAviso("Introduce un número válido.");
        }
    }


    private void cargarTabla(List<Pieza> lista) {
        modeloTabla.setRowCount(0);
        for (Pieza p : lista) {
            modeloTabla.addRow(new Object[]{
                    p.getId(),
                    p.getNombre(),
                    p.getReferencia(),
                    p.getMarca(),
                    p.getModeloCompatible(),
                    p.getCateg().name(),
                    p.getStock(),
                    String.format("%.2f €", p.getPrecio())
            });
        }
    }

    private void mostrarAviso(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Aviso", JOptionPane.WARNING_MESSAGE);
    }


    private void configurarRendererTabla() {
        tablaPiezas.setDefaultRenderer(Object.class, new javax.swing.table.DefaultTableCellRenderer() {
            @Override
            public java.awt.Component getTableCellRendererComponent(
                    JTable table, Object value, boolean isSelected,
                    boolean hasFocus, int row, int col) {

                super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, col);

                int stock = (int) table.getValueAt(row, 6); // columna 6 = Stock

                if (!isSelected) {
                    if (stock == 0) {
                        setBackground(new java.awt.Color(255, 150, 150)); // rojo — sin stock
                    } else if (stock < 5) {
                        setBackground(new java.awt.Color(255, 220, 100)); // amarillo — stock bajo
                    } else {
                        setBackground(java.awt.Color.WHITE); // normal
                    }
                }
                return this;
            }
        });
    }

}
