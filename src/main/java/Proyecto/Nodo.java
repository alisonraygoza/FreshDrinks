/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Proyecto;



/**
 *
 * @author Uriel
 */
public class Nodo<T> {
    private T valor;
    private Nodo<T> sig;
    
    public Nodo(T n) {
        this.valor = n;
        this.sig   = null;
    }

    public Nodo(T v, Nodo<T> N) {
        this.valor = v;
        this.sig   = N;
    }

    public T getValor() {
        return valor;
    }

    public void setValor(T valor) {
        this.valor = valor;
    }

    public Nodo<T> getSig() {
        return sig;
    }

    public void setSig(Nodo<T> sig) {
        this.sig = sig;
    }
}
