/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Proyecto;

public class BebidasModelo {
    private Lista<Bebida> listaBebidas;
    private int nextId = 1;

    public BebidasModelo() {
        this.listaBebidas = new Lista<>();
        cargarDatosDePrueba();
    }

    private void cargarDatosDePrueba() {
        agregar(new Bebida(0, "Café Americano", 35.0, 3, "Caliente", "Café", "Tung"));
        agregar(new Bebida(0, "Latte de Vainilla", 55.0, 5, "Caliente", "Café, Leche, Jarabe de vainilla", "Tung"));
        agregar(new Bebida(0, "Frappé", 65.0, 7, "Fría", "Café, Leche, Hielo", "Tung"));
    }

    public void agregar(Bebida b) {
        b.setIdBebida(nextId++);
        listaBebidas.agregarNodo(b);
    }

    public Bebida buscarPorNombre(String nombre) {
        Nodo<Bebida> actual = listaBebidas.getLista();
        while (actual != null) {
            if (actual.getValor().getNombre().equalsIgnoreCase(nombre))
                return actual.getValor();
            actual = actual.getSig();
        }
        return null;
    }

    public Bebida buscarPorId(int id) {
        Nodo<Bebida> actual = listaBebidas.getLista();
        while (actual != null) {
            if (actual.getValor().getIdBebida() == id)
                return actual.getValor();
            actual = actual.getSig();
        }
        return null;
    }

    public boolean editar(int id, String nombre, double precio,
                          int minutos, String tipo,
                          String ingredientes, String nombreBarista) {
        Bebida b = buscarPorId(id);
        if (b == null) return false;
        b.setNombre(nombre);
        b.setPrecio(precio);
        b.setMinutosPreparacion(minutos);
        b.setTipo(tipo);
        b.setIngredientes(ingredientes);
        b.setNombreBarista(nombreBarista);
        return true;
    }

    public void eliminar(String nombre) {
        Bebida b = buscarPorNombre(nombre);
        if (b != null) listaBebidas.borrarnodo(b);
    }

    public Lista<Bebida> getListaBebidas() { return listaBebidas; }
}
