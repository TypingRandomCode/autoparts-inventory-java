package gestorAutopartes;

import gestorAutopartes.controlador.Controlador;
import gestorAutopartes.modelo.*;
import gestorAutopartes.vistas.VentanaPrincipal;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        Controlador controlador = new Controlador(new ModeloDB());
        SwingUtilities.invokeLater(() -> new VentanaPrincipal(controlador));
    }
}
