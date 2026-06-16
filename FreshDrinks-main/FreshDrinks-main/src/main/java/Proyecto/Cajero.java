/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Proyecto;

/**
 *
 * @author Uriel
 */
public class Cajero extends Usuario{
    int idCajero, ventasTurno, edad;
    String Nombre, Turno;

    public Cajero() {
        super();
    }

    public Cajero(int idCajero, int ventasTurno, int edad, String Nombre, String Turno, 
            String usuario, String contraseña, String rol) {
        super(usuario, contraseña, rol);
        this.idCajero = idCajero;
        this.ventasTurno = ventasTurno;
        this.edad = edad;
        this.Nombre = Nombre;
        this.Turno = Turno;
    }

    public int getIdCajero() {
        return idCajero;
    }

    public void setIdCajero(int idCajero) {
        this.idCajero = idCajero;
    }

    public int getVentasTurno() {
        return ventasTurno;
    }

    public void setVentasTurno(int ventasTurno) {
        this.ventasTurno = ventasTurno;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String Nombre) {
        this.Nombre = Nombre;
    }

    public String getTurno() {
        return Turno;
    }

    public void setTurno(String Turno) {
        this.Turno = Turno;
    }
    
    
    
}
