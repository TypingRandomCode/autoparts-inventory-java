package gestorAutopartes;

import gestorAutopartes.Modelo.*;
import Vistas.SideBar.SideBar;

import java.util.List;
import java.util.Scanner;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        /*ModeloDB modelo = new ModeloDB();
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Test SideBar");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(800, 600);

            SideBar sideBar = new SideBar();
            frame.add(sideBar.getSidebar());

            frame.setVisible(true);
        });*/
        IModelo modelo = new ModeloDB();
        Scanner sc = new Scanner(System.in);
        int opcion = -1;

        System.out.println("¡Conexión establecida con el modelo!");

        while (opcion != 0) {
            System.out.println("\n=== MENÚ AUTOPARTES (CONSOLA) ===");
            System.out.println("1. Leer listado de todas las piezas");
            System.out.println("2. Consultar datos de una pieza (por ID)");
            System.out.println("3. Guardar una pieza nueva");
            System.out.println("4. Eliminar una pieza");
            System.out.println("0. Guardar datos y Salir");
            System.out.print("Elige una opción: ");

            try {
                opcion = Integer.parseInt(sc.nextLine()); // Usamos parseInt para evitar el bug del salto de línea del Scanner
            } catch (NumberFormatException e) {
                System.out.println("Por favor, introduce un número válido.");
                continue;
            }

            switch (opcion) {
                case 1 -> {
                    List<Pieza> piezas = modelo.leerTodo();
                    if (piezas.isEmpty()) {
                        System.out.println("El inventario está vacío.");
                    } else {
                        System.out.println("\n--- LISTADO DE PIEZAS ---");
                        for (Pieza p : piezas) {
                            System.out.println("[" + p.getId() + "] " + p.getNombre() + " | Ref: " + p.getReferencia() + " | Stock: " + p.getStock() + " | " + p.getPrecio() + "€");
                        }
                    }
                }

                case 2 -> {
                    System.out.print("Introduce el ID de la pieza a buscar: ");
                    int idBuscar = Integer.parseInt(sc.nextLine());
                    Pieza encontrada = modelo.leerPieza(idBuscar);
                    if (encontrada != null) {
                        System.out.println("Encontrada: " + encontrada.getNombre() + " - Marca: " + encontrada.getMarca() + " - Categoría: " + encontrada.getCateg());
                    } else {
                        System.out.println("No existe ninguna pieza con ese ID.");
                    }
                }

                case 3 -> {
                    System.out.println("\n--- NUEVA PIEZA ---");
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();
                    System.out.print("Referencia (SKU único): ");
                    String ref = sc.nextLine();
                    System.out.print("Marca: ");
                    String marca = sc.nextLine();
                    System.out.print("Modelo Compatible: ");
                    String modeloComp = sc.nextLine();
                    System.out.print("Stock inicial: ");
                    int stock = Integer.parseInt(sc.nextLine());
                    System.out.print("Precio: ");
                    double precio = Double.parseDouble(sc.nextLine());

                    System.out.println("\n--- Selecciona la Categoría ---");
                    Categoria[] arrayCategorias = Categoria.values();
                    for (int i = 0; i < arrayCategorias.length; i++) {
                        System.out.println((i + 1) + ". " + arrayCategorias[i].name());
                    }

                    System.out.print("Elige el número de la categoría: ");
                    int catOpcion = Integer.parseInt(sc.nextLine());
                    Categoria categoriaSeleccionada;

                    if (catOpcion >= 1 && catOpcion <= arrayCategorias.length) {
                        categoriaSeleccionada = arrayCategorias[catOpcion - 1];
                    } else {
                        System.out.println("Opción inválida. Se asignará AFTERMARKET por defecto.");
                        categoriaSeleccionada = Categoria.AFTERMARKET;
                    }

                    Pieza nueva = new Pieza(0, nombre, ref, marca, modeloComp, stock, categoriaSeleccionada, precio);
                    modelo.anyadirPieza(nueva);
                    System.out.println("¡Pieza insertada correctamente en la categoría " + categoriaSeleccionada.name() + "!");
                }

                case 4 -> {
                    System.out.print("Introduce el ID de la pieza a eliminar: ");
                    int idEliminar = Integer.parseInt(sc.nextLine());
                    modelo.eliminarPieza(idEliminar);
                    System.out.println("Orden de eliminación enviada.");
                }

                case 0 -> System.out.println("Guardando datos y cerrando sistema...");

                default -> System.out.println("Opción no válida.");
            }
        }
        sc.close();
    }
}