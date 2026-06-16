/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Proyecto;

/**
 *
 * @author kira
 */
public class InventarioModelo {
    private Lista<Ingredientes> listaIngredientes;

    public InventarioModelo() {
        this.listaIngredientes = new Lista<>();
        cargarDatosDePrueba(); 
    }

    private void cargarDatosDePrueba() {
        // AÑADIMOS LAS UNIDADES ("g", "L", "ml", etc.) A LOS DATOS DE PRUEBA
        listaIngredientes.agregarNodo(new Ingredientes(1, "Café de especialidad", 5000.0, "g", 0.0, "g", "15/06/2026"));
        listaIngredientes.agregarNodo(new Ingredientes(2, "Leche deslactosada", 20.0, "L", 0.0, "ml", "15/06/2026"));
        listaIngredientes.agregarNodo(new Ingredientes(3, "Jarabe de vainilla", 5.0, "L", 0.0, "ml", "15/06/2026"));
    }

    public Lista<Ingredientes> getListaIngredientes() {
        return listaIngredientes;
    }

    public void agregarIngrediente(Ingredientes nuevo) {
        listaIngredientes.agregarNodo(nuevo);
    }
    
    public Ingredientes buscarIngrediente(String nombreABuscar) {
        Nodo<Ingredientes> actual = listaIngredientes.getLista(); 
        
        while(actual != null) {
            if(actual.getValor().getNombre().equalsIgnoreCase(nombreABuscar)) {
                return actual.getValor();
            }
            actual = actual.getSig();
        }
        
        return null;
    }

    public boolean editarIngrediente(String nombre, double nuevaCantDisponible, String nuevaFecha) {
        Ingredientes encontrado = buscarIngrediente(nombre);
        
        if (encontrado != null) {
            encontrado.setCantDisponible(nuevaCantDisponible);
            encontrado.setActualizado(nuevaFecha);
            return true;
        }
        return false;
    }

    public void eliminarIngrediente(String nombre) {
        Ingredientes aEliminar = buscarIngrediente(nombre);
        
        if(aEliminar != null) {
            listaIngredientes.borrarnodo(aEliminar);
        }
    }
}
