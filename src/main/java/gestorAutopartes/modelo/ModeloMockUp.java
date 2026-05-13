package gestorAutopartes.modelo;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ModeloMockUp implements IModelo{
    private List <Pieza> piezas;
    private int nextInt = 1;

    public ModeloMockUp() {
        this.piezas = new ArrayList<>();
        datosEjemplo();
    }

    private void datosEjemplo(){
        piezas.add(new Pieza(nextInt++, "filtro de aceite", "FB-001", "Bosch", "Toyota Yaris GR", 10, Categoria.FILTROS, 15.99));
        piezas.add(new Pieza(nextInt++, "pastillas de freno", "FB-002", "Brembo", "Honda Civic", 5, Categoria.FRENOS,45.00));
        piezas.add(new Pieza(nextInt++, "amortiguador", "FB-003", "Monroe", "Ford Focus", 3, Categoria.SUSPENSION, 89.99));
    }
    @Override
    public void anyadirPieza(Pieza pieza) {
        pieza.setId(nextInt++);
        piezas.add(pieza);

    }

    @Override
    public Pieza leerPieza(int id) {
        return piezas.stream().filter(pieza -> pieza.getId() == id).findFirst().orElse(null);
    }

    @Override
    public List<Pieza> leerTodo() {
        return new ArrayList<>(piezas);
    }

    @Override
    public void actualizarPieza(int id, Pieza piezaActualizar) {
        boolean encontrado = false;
        for (int i = 0; i < piezas.size() && !encontrado; i++ ) {
            if (piezas.get(i).getId() == id) {
                piezaActualizar.setId(id);
                piezas.set(i, piezaActualizar);
                encontrado = true;
            }
        }
    }

    @Override
    public void eliminarPieza(int i) {
        piezas.removeIf(pieza -> pieza.getId() == i);
    }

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

    @Override
    public List<Pieza> PiezaPorCateg(Categoria categ) {
        return piezas.stream().filter(pieza -> pieza.getCateg()==categ).collect(Collectors.toList());
    }

    @Override
    public void actualizarStock(int id, int cantidad) {
        Pieza p = leerPieza(id);
        if (p != null) p.setStock(cantidad);
    }


    @Override
    public void guardarDatos() {
        // Al ser MockUp no deberia de guardarse algo, fue incluido para cumplir los requisitos de la interfaz
    }
}
