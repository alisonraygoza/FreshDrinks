/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Proyecto;



/**
 *
 * @author Uriel
 */
public class Cola {
    
    private Nodo cola;
    
    public Cola(){
        cola = null;
    }
    
    public void encolar(int v){
        Nodo nuevo = new Nodo(v);
        
        if(cola == null){
            cola = nuevo;
        }
        else{
            Nodo aux = cola;
            
            while(aux.getSig() != null){
                aux = aux.getSig();
            }
            
            aux.setSig(nuevo);
        }
    }
    
    public String buscar(int valorBuscado){
        
        if(cola == null){
            return "La cola está vacía";
        }
        
        Nodo aux = cola;
        String encontrados = "";
        boolean existe = false;
        
        while(aux != null){
            
            if(aux.getValor()==valorBuscado){
                encontrados += aux.getValor() + " ";
                existe = true;
            }
            
            aux = aux.getSig();
        }
        
        if(existe){
            return "Valor encontrado: " + encontrados;
        }
        else{
            return "El valor no se encontró en la cola";
        }
    }
    
    public String desencolar(){
        
        if(cola == null){
            return "La cola está vacía";
        }
        
        int eliminado = cola.getValor();
        cola = cola.getSig();
        
        return "Elemento eliminado";
    }
    
    public String recorrer(){
        
        if(cola == null){
            return "La cola está vacía";
        }
        
        Nodo aux = cola;
        String datos = "";
        
        while(aux != null){
            datos += aux.getValor() + " , ";
            aux = aux.getSig();
        }
        
       
        
        return datos;
    }
    
    
}