/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Proyecto;


/**
 *
 * @author Uriel
 */
public class Lista<T> {
    private Nodo<T> lista;
    private int cantNodos;
    
    public Lista(){
        lista = null;
        cantNodos = 0;
    }
    
    public void agregarNodo(T v){
        Nodo<T> nuevo = new Nodo<>(v, null);
        
        if(lista == null){
            lista = nuevo;
        } else {
            Nodo<T> aux = lista;
            while(aux.getSig() != null){
                aux = aux.getSig();
            }
            aux.setSig(nuevo);
        }
        cantNodos++;
    }
    
    public void borrarnodo(T v){
        Nodo<T> aux = lista;
        Nodo<T> ant = null;
        
        while(aux != null && !aux.getValor().equals(v)){
            ant = aux;
            aux = aux.getSig();
        }
        
        if(aux != null){
            if(ant != null){
                ant.setSig(aux.getSig());
            } else {
                lista = aux.getSig();
            }
            System.out.println("El valor ha sido borrado de la lista");
            cantNodos--;
        } else {
            System.out.println("El valor a eliminar no está en la lista");
        }
    }
    
    public String recorrer(){
        if(lista == null){
            return "La lista está vacía";
        }
        
        Nodo<T> aux = lista;
        String datos = "";
        
        while(aux != null){
            datos += aux.getValor().toString() + " , ";
            aux = aux.getSig();
        }
        
        return datos;
    }

    public Nodo<T> getLista() {
        return lista;
    }

    public void setLista(Nodo<T> lista) {
        this.lista = lista;
    }

    public int getCantNodos() {
        return cantNodos;
    }

    public void setCantNodos(int cantNodos) {
        this.cantNodos = cantNodos;
    }
}
