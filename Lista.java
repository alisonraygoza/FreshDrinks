/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Proyecto;


/**
 *
 * @author Uriel
 */
public class Lista {
    private Nodo lista;
    private int cantNodos;
    
    public Lista(){
        lista = null;
        cantNodos = 0;
    }
    
    public void agregarNodo(int v){
        Nodo nuevo = new Nodo(v,null);
        
        if(lista == null){
            lista = nuevo;
        }
        else{
            Nodo aux = lista;
            
            while(aux.getSig() != null){
                aux = aux.getSig();
            }
            
            aux.setSig(nuevo);
        }
        cantNodos++;
    }
    
    public void borrarnodo(int v){
        Nodo aux = lista;
        Nodo ant = null;
        
        while(aux != null && aux.getValor() != v){
            ant = aux;
            aux = aux.getSig();
        }
        
        if(aux != null){
            if(ant != null){
                ant.setSig(aux.getSig());
            }
            else{
                lista = aux.getSig();
            }
            System.out.println("El valor "+aux.getValor()+" ha sido borrado de la lista");
        }
        else{
            System.out.println("El valor a eliminar: "+v+" No está en la lista");
        }
        
    }
    
    public String recorrer(){
    
    if(lista == null){
        return "La lista está vacía";
    }
    
    Nodo aux = lista;
    String datos = "";
    
    while(aux != null){
        datos += aux.getValor() + " , ";
        aux = aux.getSig();
    }
    
    return datos;
    
    }
    

    public Nodo getLista() {
        return lista;
    }

    public void setLista(Nodo lista) {
        this.lista = lista;
    }

    public int getCantNodos() {
        return cantNodos;
    }

    public void setCantNodos(int cantNodos) {
        this.cantNodos = cantNodos;
    }
    
    
}
