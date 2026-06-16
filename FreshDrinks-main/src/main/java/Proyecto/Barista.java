/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Proyecto;

/**
 *
 * @author Uriel
 */
public class Barista extends Usuario{
    private int idBarista, bebidasTurno, edad;
    private String nombre, turno;

    public Barista() {
        super();
    }

    public Barista(int idBarista, int bebidasTurno, int edad, String nombre, String turno, 
            String usuario, String contraseña, String rol) {
        super(usuario, contraseña, rol);
        this.idBarista = idBarista;
        this.bebidasTurno = bebidasTurno;
        this.edad = edad;
        this.nombre = nombre;
        this.turno = turno;
    }

    public int getIdBarista() {
        return idBarista;
    }

    public void setIdBarista(int idBarista) {
        this.idBarista = idBarista;
    }

    public int getBebidasTurno() {
        return bebidasTurno;
    }

    public void setBebidasTurno(int bebidasTurno) {
        this.bebidasTurno = bebidasTurno;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTurno() {
        return turno;
    }

    public void setTurno(String turno) {
        this.turno = turno;
    }
    
    
    
    
    
}
