/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Proyecto;



/**
 *
 * @author Uriel
 */
public class Nodo {
    private int valor;
    private Nodo sig;
    
    public Nodo(int n) {
    this.valor = n;
    this.sig   = null;
}

    public Nodo(int v, Nodo N) {
        this.valor = v;
        this.sig   = N;
    }

    public int getValor() {
        return valor;
    }

    public void setValor(int valor) {
        this.valor = valor;
    }

    public Nodo getSig() {
        return sig;
    }

    public void setSig(Nodo sig) {
        this.sig = sig;
    }
    
    
    
    
}
