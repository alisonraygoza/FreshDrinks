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
    private String unidadDisponible; // <-- NUEVO: Para guardar "L", "kg", etc.
    private double cantAUtilizar;
    private String unidadUso;        // <-- NUEVO: Para guardar "ml", "g", etc.
    private String actualizado;

    public Ingredientes() {
    }

    // <-- CONSTRUCTOR ACTUALIZADO -->
    public Ingredientes(int idIngrediente, String nombre, double cantDisponible, String unidadDisponible, double cantAUtilizar, String unidadUso, String actualizado) {
        this.idIngrediente = idIngrediente;
        this.nombre = nombre;
        this.cantDisponible = cantDisponible;
        this.unidadDisponible = unidadDisponible;
        this.cantAUtilizar = cantAUtilizar;
        this.unidadUso = unidadUso;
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

    // --- NUEVO GETTER Y SETTER ---
    public String getUnidadDisponible() {
        return unidadDisponible;
    }

    public void setUnidadDisponible(String unidadDisponible) {
        this.unidadDisponible = unidadDisponible;
    }
    // -----------------------------

    public double getCantAUtilizar() {
        return cantAUtilizar;
    }

    public void setCantAUtilizar(double cantAUtilizar) {
        this.cantAUtilizar = cantAUtilizar;
    }

    // --- NUEVO GETTER Y SETTER ---
    public String getUnidadUso() {
        return unidadUso;
    }

    public void setUnidadUso(String unidadUso) {
        this.unidadUso = unidadUso;
    }
    // -----------------------------

    public String getActualizado() {
        return actualizado;
    }

    public void setActualizado(String actualizado) {
        this.actualizado = actualizado;
    }
}
