/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Proyecto;

import POJO.Bebida;

public class NodoBebida {

    private Bebida valor;
    private NodoBebida sig;

    public NodoBebida(Bebida valor, NodoBebida sig) {
        this.valor = valor;
        this.sig = sig;
    }

    public Bebida getValor() {
        return valor;
    }

    public void setValor(Bebida v) {
        this.valor = v;
    }

    public NodoBebida getSig() {
        return sig;
    }

    public void setSig(NodoBebida sig) {
        this.sig = sig;
    }
}
