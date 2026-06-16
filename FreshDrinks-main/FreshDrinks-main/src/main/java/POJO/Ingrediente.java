/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package POJO;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Ingrediente {

    private int idIngrediente;
    private String nombre;
    private double cantDisponible;
    private double cantAUtilizar;
    private LocalDateTime actualizado;

    public Ingrediente() {
    }

    public Ingrediente(int idIngrediente, String nombre,
            double cantDisponible, double cantAUtilizar) {
        this.idIngrediente = idIngrediente;
        this.nombre = nombre;
        this.cantDisponible = cantDisponible;
        this.cantAUtilizar = cantAUtilizar;
        this.actualizado = LocalDateTime.now();
    }

    // Getters y Setters
    public int getIdIngrediente() {
        return idIngrediente;
    }

    public void setIdIngrediente(int id) {
        this.idIngrediente = id;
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

    public void setCantDisponible(double c) {
        this.cantDisponible = c;
    }

    public double getCantAUtilizar() {
        return cantAUtilizar;
    }

    public void setCantAUtilizar(double c) {
        this.cantAUtilizar = c;
    }

    public LocalDateTime getActualizado() {
        return actualizado;
    }

    public void setActualizado(LocalDateTime d) {
        this.actualizado = d;
    }

    public String getActualizadoFormato() {
        if (actualizado == null) {
            return "—";
        }
        return actualizado.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
    }

    @Override
    public String toString() {
        return nombre;
    }
}
