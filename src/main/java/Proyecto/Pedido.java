/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Proyecto;

/**
 *
 * @author aliso
 */

public class Pedido {
    private String bebida;
    private double precio; 
    private Pedido sig; 
    private int cantidad; 

    public Pedido(String bebida, double precio,  int cantidad) {
        this.bebida = bebida;
        this.precio = precio;
        this.sig = null;
        this.cantidad = cantidad;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public String getBebida() {
        return bebida;
    }

    public void setBebida(String bebida) {
        this.bebida = bebida;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public Pedido() {
        this.sig = null; // Por defecto no apunta a nada
    }

    public Pedido getSig() {
        return sig;
    }

    public void setSig(Pedido sig) {
        this.sig = sig;
    }
}