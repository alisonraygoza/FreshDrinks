/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Proyecto;

/**
 *
 * @author kira
 */
public class Ingredientes {
    private int idIngrediente;
    private String nombre;
    private double cantDisponible;
    private double cantAUtilizar;
    private String actualizado;

    public Ingredientes() {
    }

    public Ingredientes(int idIngrediente, String nombre, double cantDisponible, double cantAUtilizar, String actualizado) {
        this.idIngrediente = idIngrediente;
        this.nombre = nombre;
        this.cantDisponible = cantDisponible;
        this.cantAUtilizar = cantAUtilizar;
        this.actualizado = actualizado;
    }

    public int getIdIngrediente() {
        return idIngrediente;
    }

    public void setIdIngrediente(int idIngrediente) {
        this.idIngrediente = idIngrediente;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getCantDisponible() {
        return cantDisponible;
    }

    public void setCantDisponible(double cantDisponible) {
        this.cantDisponible = cantDisponible;
    }

    public double getCantAUtilizar() {
        return cantAUtilizar;
    }

    public void setCantAUtilizar(double cantAUtilizar) {
        this.cantAUtilizar = cantAUtilizar;
    }

    public String getActualizado() {
        return actualizado;
    }

    public void setActualizado(String actualizado) {
        this.actualizado = actualizado;
    }
}
