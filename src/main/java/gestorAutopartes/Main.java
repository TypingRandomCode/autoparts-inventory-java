package gestorAutopartes;

import gestorAutopartes.Modelo.ModeloDB;
import Vistas.SideBar.SideBar;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        ModeloDB modelo = new ModeloDB();
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Test SideBar");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(800, 600);

            SideBar sideBar = new SideBar();
            frame.add(sideBar.getSidebar());

            frame.setVisible(true);
        });
    }
}