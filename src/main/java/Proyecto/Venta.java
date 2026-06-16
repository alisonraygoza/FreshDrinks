/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Proyecto;

/**
 *
 * @author aliso
 */

public class Venta {
    private int id; 
    private String nombre;
    private float total; 
    private String metodoPago; 
    private Cajero c; 
    
    // Puntero al primer nodo de la lista de pedidos
    private Pedido primerPedido; 

    public Venta(int id, String nombre, String metodoPago, Cajero c) {
        this.id = id;
        this.nombre = nombre;
        this.metodoPago = metodoPago;
        this.c = c;
        this.primerPedido = null; // Al principio la lista está vacía
        this.total = 0.0f;
    }

    public Venta(Cajero c) {
        this.id = 0;
        this.nombre = "";
        this.metodoPago = "";
        this.c = c;
        this.primerPedido = null; // Al principio la lista está vacía
        this.total = 0.0f;
    }

    
    public void agregarPedido(Pedido nuevoPedido) {
        nuevoPedido.setSig(null); 

        if (primerPedido == null) {
            primerPedido = nuevoPedido;
        } 
        else {
            Pedido actual = primerPedido;
            
            while (actual.getSig() != null) { 
                actual = actual.getSig();
            }
            
            actual.setSig(nuevoPedido); 
        }
    }

    
    public Pedido getPrimerPedido() {
        return primerPedido;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public float getTotal() {
        return total;
    }

    public void setTotal(float total) {
        this.total = total;
    }

    public String getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(String metodoPago) {
        this.metodoPago = metodoPago;
    }

    public Cajero getC() {
        return c;
    }

    public void setC(Cajero c) {
        this.c = c;
    }


}
