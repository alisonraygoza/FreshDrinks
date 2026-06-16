/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Proyecto;



/**
 *
 * @author Uriel
 */
public class Cola<T> {
    
    private Nodo<T> cola;
    
    public Cola(){
        cola = null;
    }
    
    public void encolar(T v){
        Nodo<T> nuevo = new Nodo<>(v);
        
        if(cola == null){
            cola = nuevo;
        } else {
            Nodo<T> aux = cola;
            while(aux.getSig() != null){
                aux = aux.getSig();
            }
            aux.setSig(nuevo);
        }
    }
    
    public String buscar(T valorBuscado){
        if(cola == null){
            return "La cola está vacía";
        }
        
        Nodo<T> aux = cola;
        String encontrados = "";
        boolean existe = false;
        
        while(aux != null){
            if(aux.getValor().equals(valorBuscado)){
                encontrados += aux.getValor().toString() + " ";
                existe = true;
            }
            aux = aux.getSig();
        }
        
        if(existe){
            return "Valor encontrado: " + encontrados;
        } else {
            return "El valor no se encontró en la cola";
        }
    }
    
    public String desencolar(){
        if(cola == null){
            return "La cola está vacía";
        }
        
        T eliminado = cola.getValor();
        cola = cola.getSig();
        
        return "Elemento eliminado: " + eliminado.toString();
    }
    
    public String recorrer(){
        if(cola == null){
            return "La cola está vacía";
        }
        
        Nodo<T> aux = cola;
        String datos = "";
        
        while(aux != null){
            datos += aux.getValor().toString() + " , ";
            aux = aux.getSig();
        }
        
        return datos;
    }
}