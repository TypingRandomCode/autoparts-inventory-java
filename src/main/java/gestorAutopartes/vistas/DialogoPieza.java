package gestorAutopartes.vistas;

import gestorAutopartes.modelo.Categoria;
import gestorAutopartes.modelo.Pieza;

import javax.swing.*;
import java.awt.event.*;

public class DialogoPieza extends JDialog {
    private JPanel contentPane;
    private JButton btnConfirmar;
    private JButton BtnCancel;
    private JTextField CampoNombre;
    private JTextField CampoRef;
    private JTextField CampoMarca;
    private JTextField CampoModelo;
    private JTextField CampoStock;
    private JTextField CampoPrecio;
    private JComboBox Categoria;

    private Pieza resultado = null;

    public DialogoPieza(JFrame padre, Pieza pieza) {
        setTitle(pieza == null ? "Nueva pieza" : "Editar pieza");
        setContentPane(contentPane);
        setModal(true);
        setResizable(false);


        for (gestorAutopartes.modelo.Categoria c : gestorAutopartes.modelo.Categoria.values()) {
            Categoria.addItem(c);
        }

        if (pieza != null) {
            CampoNombre.setText(pieza.getNombre());
            CampoRef.setText(pieza.getReferencia());
            CampoMarca.setText(pieza.getMarca());
            CampoModelo.setText(pieza.getModeloCompatible());
            CampoStock.setText(String.valueOf(pieza.getStock()));
            CampoPrecio.setText(String.valueOf(pieza.getPrecio()));
            Categoria.setSelectedItem(pieza.getCateg());
        }

        btnConfirmar.addActionListener(e -> onConfirmar());
        BtnCancel.addActionListener(e -> onCancelar());

        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) { onCancelar(); }
        });

        contentPane.registerKeyboardAction(
                e -> onConfirmar(),
                KeyStroke.getKeyStroke(KeyEvent.VK_ENTER, 0),
                JComponent.WHEN_ANCESTOR_OF_FOCUSED_COMPONENT
        );
        contentPane.registerKeyboardAction(
                e -> onCancelar(),
                KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0),
                JComponent.WHEN_ANCESTOR_OF_FOCUSED_COMPONENT
        );

        pack();
        setLocationRelativeTo(padre);
        setVisible(true);
    }

    private void onConfirmar() {
        try {
            int stock = Integer.parseInt(CampoStock.getText().trim());
            double precio = Double.parseDouble(CampoPrecio.getText().trim().replace(",", "."));

            if (CampoNombre.getText().trim().isEmpty() ||
                    CampoRef.getText().trim().isEmpty()    ||
                    CampoMarca.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Nombre, referencia y marca son obligatorios.",
                        "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (stock < 0) {
                JOptionPane.showMessageDialog(this,
                        "El stock no puede ser negativo.",
                        "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (precio < 0) {
                JOptionPane.showMessageDialog(this,
                        "El precio no puede ser negativo.",
                        "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            resultado = new Pieza(0,
                    CampoNombre.getText().trim(),
                    CampoRef.getText().trim(),
                    CampoMarca.getText().trim(),
                    CampoModelo.getText().trim(),
                    stock,
                    (gestorAutopartes.modelo.Categoria) Categoria.getSelectedItem(),
                    precio
            );
            dispose();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Stock debe ser entero y precio debe ser decimal.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void onCancelar() {
        resultado = null;
        dispose();
    }

    public Pieza getPieza() {
        return resultado;
    }
}