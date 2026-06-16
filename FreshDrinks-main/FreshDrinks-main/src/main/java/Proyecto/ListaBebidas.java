/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Proyecto;

import POJO.Bebida;

public class ListaBebidas {

    private NodoBebida lista;
    private int cantNodos;
    private int nextId = 1;

    public ListaBebidas() {
        lista = null;
        cantNodos = 0;
    }

    public void agregar(Bebida b) {
        b.setIdBebida(nextId++);
        NodoBebida nuevo = new NodoBebida(b, null);
        if (lista == null) {
            lista = nuevo;
        } else {
            NodoBebida aux = lista;
            while (aux.getSig() != null) {
                aux = aux.getSig();
            }
            aux.setSig(nuevo);
        }
        cantNodos++;
    }

    public Bebida buscarPorId(int id) {
        NodoBebida aux = lista;
        while (aux != null) {
            if (aux.getValor().getIdBebida() == id) {
                return aux.getValor();
            }
            aux = aux.getSig();
        }
        return null;
    }

   public boolean modificar(int id, String nombre, double precio,
                         int minutos, String tipo,
                         POJO.Ingrediente[] ingredientes,
                         String nombreBarista) {
    POJO.Bebida b = buscarPorId(id);
    if (b == null) return false;
    b.setNombre(nombre);
    b.setPrecio(precio);
    b.setMinutosPreparacion(minutos);
    b.setTipo(tipo);
    b.setIngredientes(ingredientes);
    b.setNombreBarista(nombreBarista);
    return true;
}
    public Bebida[] toArray() {
        Bebida[] arr = new Bebida[cantNodos];
        NodoBebida aux = lista;
        int i = 0;
        while (aux != null) {
            arr[i++] = aux.getValor();
            aux = aux.getSig();
        }
        return arr;
    }

    public int getCantNodos() {
        return cantNodos;
    }
}
