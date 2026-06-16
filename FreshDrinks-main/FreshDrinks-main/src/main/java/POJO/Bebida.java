/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package POJO;

public class Bebida {

    private int idBebida;
    private String nombre;
    private double precio;
    private int minutosPreparacion;
    private String tipo;
    private Ingrediente[] ingredientes;
    private String nombreBarista; // <-- solo el nombre, sin referencia a Barista

    public Bebida() {
    }

    public Bebida(int idBebida, String nombre, double precio,
            int minutosPreparacion, String tipo,
            Ingrediente[] ingredientes, String nombreBarista) {
        this.idBebida = idBebida;
        this.nombre = nombre;
        this.precio = precio;
        this.minutosPreparacion = minutosPreparacion;
        this.tipo = tipo;
        this.ingredientes = ingredientes;
        this.nombreBarista = nombreBarista;
    }

    public int getIdBebida() {
        return idBebida;
    }

    public void setIdBebida(int id) {
        this.idBebida = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getMinutosPreparacion() {
        return minutosPreparacion;
    }

    public void setMinutosPreparacion(int min) {
        this.minutosPreparacion = min;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Ingrediente[] getIngredientes() {
        return ingredientes;
    }

    public void setIngredientes(Ingrediente[] ing) {
        this.ingredientes = ing;
    }

    public String getNombreBarista() {
        return nombreBarista;
    }

    public void setNombreBarista(String nombreBarista) {
        this.nombreBarista = nombreBarista;
    }

    public String getIngredientesTexto() {
        if (ingredientes == null || ingredientes.length == 0) {
            return "—";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < ingredientes.length; i++) {
            sb.append(ingredientes[i].getNombre());
            if (i < ingredientes.length - 1) {
                sb.append(", ");
            }
        }
        return sb.toString();
    }

    @Override
    public String toString() {
        return nombre;
    }
}
