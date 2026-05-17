package gestorAutopartes.modelo;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ModeloFichero implements IModelo {
    private static final String FICHERO_PIEZAS = "piezas.dat";
    private List<Pieza> piezas;
    private int nextId = 1;

    public ModeloFichero() {
        piezas = new ArrayList<>();
        leerFichero();
        piezas.stream().mapToInt(Pieza::getId).max().ifPresent(max -> nextId = max + 1);

    }

    private void leerFichero() {
        File fichero = new File(FICHERO_PIEZAS);
        if (!fichero.exists()) {
        return;
        }
            try (ObjectInputStream input = new ObjectInputStream(new FileInputStream(fichero))) {
                piezas = (List<Pieza>) input.readObject();
            } catch (IOException | ClassNotFoundException e) {
                System.err.println("Error al leer el fichero" +  e.getMessage());
            }
    }

    private void guardarFichero(){
        try(ObjectOutputStream stream = new ObjectOutputStream(new FileOutputStream(FICHERO_PIEZAS))){
            stream.writeObject(piezas);
        } catch (IOException e) {
            System.err.println("Error al guardar el fichero" + e.getMessage());
        }
    }


    /** {@inheritDoc} */
    @Override
    public void anyadirPieza(Pieza pieza) {
        pieza.setId(nextId++);
        piezas.add(pieza);
    }

    /** {@inheritDoc} */
    @Override
    public Pieza leerPieza(int id) {
        return piezas.stream().filter(p -> p.getId() == id).findFirst().orElse(null);
    }

    /** {@inheritDoc} */
    @Override
    public List<Pieza> leerTodo() {
        return new ArrayList<>(piezas);
    }

    /** {@inheritDoc} */
    @Override
    public void actualizarPieza(int id, Pieza pieza) {
        boolean encontrado = false;
        for (int i = 0; i <piezas.size() && !encontrado ; i++) {
            if (piezas.get(i).getId() == id) {
                pieza.setId(id);
                piezas.set(i, pieza);
                encontrado = true;
            }
        }
    }

    /** {@inheritDoc} */
    @Override
    public void eliminarPieza(int id) {
        piezas.removeIf(p -> p.getId() == id);
    }

    /** {@inheritDoc} */
    @Override
    public List<Pieza> buscarPiezas(String texto) {
        String t = texto.toLowerCase().trim();
        return piezas.stream()
                .filter(p -> p.getNombre().toLowerCase().contains(t)
                        || p.getReferencia().toLowerCase().contains(t)
                        || p.getMarca().toLowerCase().contains(t)
                        || p.getModeloCompatible().toLowerCase().contains(t)
                        || p.getCateg().name().toLowerCase().contains(t))
                .collect(Collectors.toList());
    }

    /** {@inheritDoc} */
    @Override
    public List<Pieza> PiezaPorCateg(Categoria categ) {
        return piezas.stream().filter(pieza -> pieza.getCateg()==categ).collect(Collectors.toList());
    }

    /** {@inheritDoc} */
    @Override
    public void actualizarStock(int id, int cantidad) {
        Pieza p = leerPieza(id);
        if (p != null) p.setStock(cantidad);
    }

    /** {@inheritDoc} */
    @Override
    public void guardarDatos() {
        guardarFichero();
        System.out.println("Datos guardados en fichero binario.");
    }
}
