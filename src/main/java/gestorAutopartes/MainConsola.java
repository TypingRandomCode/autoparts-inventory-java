package gestorAutopartes;

import gestorAutopartes.controlador.Controlador;
import gestorAutopartes.modelo.Categoria;
import gestorAutopartes.modelo.ModeloFichero;
import gestorAutopartes.modelo.Pieza;

import java.util.List;
import java.util.Scanner;

public class MainConsola {
    public static void main(String[] args) {
        Controlador modelo = new Controlador(new ModeloFichero());
        Scanner sc = new Scanner(System.in);
        int opcion = -1;

        while (opcion != 0) {
            System.out.println("\nQué quieres hacer?");
            System.out.println("1. Ver todas las piezas");
            System.out.println("2. Buscar pieza por ID");
            System.out.println("3. Añadir pieza");
            System.out.println("4. Eliminar pieza");
            System.out.println("0. Salir");
            System.out.print("> ");

            try {
                opcion = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Eso no es un número.");
                continue;
            }

            switch (opcion) {
                case 1 -> {
                    List<Pieza> piezas = modelo.leerTodo();
                    if (piezas.isEmpty()) {
                        System.out.println("No hay nada en el inventario.");
                    } else {
                        for (Pieza p : piezas) {
                            System.out.printf("[%d] %s | %s | stock: %d | %.2f€%n",
                                    p.getId(), p.getNombre(), p.getReferencia(),
                                    p.getStock(), p.getPrecio());
                        }
                    }
                }

                case 2 -> {
                    System.out.print("ID: ");
                    Pieza p = modelo.leerPieza(Integer.parseInt(sc.nextLine()));
                    if (p != null) {
                        System.out.println(p.getNombre() + " - " + p.getMarca() + " (" + p.getCateg() + ")");
                    } else {
                        System.out.println("No existe.");
                    }
                }

                case 3 -> {
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();
                    System.out.print("Referencia: ");
                    String ref = sc.nextLine();
                    System.out.print("Marca: ");
                    String marca = sc.nextLine();
                    System.out.print("Modelo compatible: ");
                    String modeloComp = sc.nextLine();
                    System.out.print("Stock: ");
                    int stock = Integer.parseInt(sc.nextLine());
                    System.out.print("Precio: ");
                    double precio = Double.parseDouble(sc.nextLine());

                    Categoria[] cats = Categoria.values();
                    for (int i = 0; i < cats.length; i++) {
                        System.out.println((i + 1) + ". " + cats[i].name());
                    }
                    System.out.print("Categoría: ");
                    int catIdx = Integer.parseInt(sc.nextLine()) - 1;

                    // si meten algo raro, AFTERMARKET y ya
                    Categoria cat = (catIdx >= 0 && catIdx < cats.length) ? cats[catIdx] : Categoria.AFTERMARKET;

                    modelo.nuevaPieza(new Pieza(0, nombre, ref, marca, modeloComp, stock, cat, precio));
                    System.out.println("Pieza añadida.");
                }

                case 4 -> {
                    System.out.print("ID a eliminar: ");
                    modelo.eliminar(Integer.parseInt(sc.nextLine()));
                    System.out.println("Listo.");
                }

                case 0 -> {
                    modelo.guardar();
                    System.out.println("Hasta luego.");
                }

                default -> System.out.println("Opción no válida.");
            }
        }

        sc.close();
    }
}
