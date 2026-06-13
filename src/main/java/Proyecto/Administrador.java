/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Proyecto;

/**
 *
 * @author Uriel
 */
public class Administrador extends Usuario {
    private int idAdmin;

    public Administrador() {
        super();
    }

    public Administrador(int idAdmin) {
        this.idAdmin = idAdmin;
    }

    public Administrador(int idAdmin, String usuario, String contraseña, String rol) {
        super(usuario, contraseña, rol);
        this.idAdmin = idAdmin;
    }

    public int getIdAdmin() {
        return idAdmin;
    }

    public void setIdAdmin(int idAdmin) {
        this.idAdmin = idAdmin;
    }
    
    
    
}
