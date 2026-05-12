package gestorAutopartes.vistas;

import gestorAutopartes.controlador.Controlador;
import Vistas.SideBar.SideBar;
import gestorAutopartes.vistas.ContentPanel.Inventario;

import javax.swing.*;
import java.awt.*;

public class VistaPrincipal {
    private Controlador controlador;
    private CardLayout layout;
    private JPanel panelPrincipal;

    private SideBar sideBar;
    private Inventario inventario;
    public VistaPrincipal(Controlador controlador) {
        this.controlador = controlador;
    }
}
