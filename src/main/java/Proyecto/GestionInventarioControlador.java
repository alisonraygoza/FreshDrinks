/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Proyecto;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

/**
 *
 * @author kira
 */
public class GestionInventarioControlador implements ActionListener {
    
    private GestionInventario vista;
    private Inicio inicio; // Acceso al Modelo

    public GestionInventarioControlador(GestionInventario vista, Inicio inicio) {
        this.vista = vista;
        this.inicio = inicio;
        
        inicializarControlador();
    }
    
    private void inicializarControlador() {
        // 1. Configuramos las unidades en los ComboBox de la Vista
        String[] unidades = {"L", "ml", "kg", "g", "pz"};
        vista.getComboUniDispAgregar().setModel(new javax.swing.DefaultComboBoxModel<>(unidades));
        vista.getComboUniUsoAgregar().setModel(new javax.swing.DefaultComboBoxModel<>(unidades));
        vista.getComboUniDispMod().setModel(new javax.swing.DefaultComboBoxModel<>(unidades));
        vista.getComboUniUsoMod().setModel(new javax.swing.DefaultComboBoxModel<>(unidades));
        
        vista.getBtnGuardar().setText("Guardar");
        
        // 2. Cargamos los IDs existentes
        cargarIDs();
        
        // 3. Le decimos a los botones que este Controlador los va a "escuchar"
        vista.getBtnAgregar().addActionListener(this);
        vista.getBtnGuardar().addActionListener(this);
        vista.getBtnSiguiente().addActionListener(this);
        vista.getBtnAnterior().addActionListener(this);
        vista.getBtnBuscar().addActionListener(this);
        vista.getComboIdMod().addActionListener(this); // Para que busque automático al cambiar
    }

    // --- EL CEREBRO: DETECTA QUÉ BOTÓN SE PRESIONÓ ---
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == vista.getBtnAgregar()) {
            agregarIngrediente();
        } 
        else if (e.getSource() == vista.getBtnGuardar()) {
            modificarIngrediente();
        } 
        else if (e.getSource() == vista.getBtnBuscar() || e.getSource() == vista.getComboIdMod()) {
            buscarIngrediente();
        } 
        else if (e.getSource() == vista.getBtnSiguiente()) {
            siguiente();
        } 
        else if (e.getSource() == vista.getBtnAnterior()) {
            anterior();
        }
    }

    // --- MÉTODOS LÓGICOS ---

    private void agregarIngrediente() {
        try {
            int id = Integer.parseInt(vista.getTxtIdAgregar().getText().trim());
            String nombre = vista.getTxtNombreAgregar().getText().trim();
            double cantDisp = Double.parseDouble(vista.getTxtCantDispAgregar().getText().trim());
            String uniDisp = vista.getComboUniDispAgregar().getSelectedItem().toString();
            double cantUso = Double.parseDouble(vista.getTxtCantUsoAgregar().getText().trim());
            String uniUso = vista.getComboUniUsoAgregar().getSelectedItem().toString();
            String fecha = vista.getTxtFechaAgregar().getText().trim();
            
            Ingredientes nuevo = new Ingredientes(id, nombre, cantDisp, uniDisp, cantUso, uniUso, fecha);
            this.inicio.getModeloInventario().agregarIngrediente(nuevo);
            
            JOptionPane.showMessageDialog(vista, "Ingrediente registrado con éxito.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            
            // Limpiamos cajas
            vista.getTxtIdAgregar().setText(""); vista.getTxtNombreAgregar().setText(""); 
            vista.getTxtCantDispAgregar().setText(""); vista.getTxtCantUsoAgregar().setText(""); 
            vista.getTxtFechaAgregar().setText("");
            vista.getComboUniDispAgregar().setSelectedIndex(0); 
            vista.getComboUniUsoAgregar().setSelectedIndex(0);
            
            cargarIDs(); // Actualizamos la lista de IDs de la otra pestaña
            
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(vista, "Error: Verifica que los ID y cantidades sean números.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void buscarIngrediente() {
        if (vista.getComboIdMod().getSelectedItem() == null) return;
        
        int idBusqueda = Integer.parseInt(vista.getComboIdMod().getSelectedItem().toString());
        Nodo<Ingredientes> actual = this.inicio.getModeloInventario().getListaIngredientes().getLista();
        
        while (actual != null) {
            if (actual.getValor().getIdIngrediente() == idBusqueda) {
                vista.getTxtNombreMod().setText(actual.getValor().getNombre());
                vista.getTxtCantDispMod().setText(String.valueOf(actual.getValor().getCantDisponible()));
                vista.getTxtCantUsoMod().setText(String.valueOf(actual.getValor().getCantAUtilizar()));
                vista.getTxtFechaMod().setText(actual.getValor().getActualizado());
                
                vista.getComboUniDispMod().setSelectedItem(actual.getValor().getUnidadDisponible());
                vista.getComboUniUsoMod().setSelectedItem(actual.getValor().getUnidadUso());
                break;
            }
            actual = actual.getSig();
        }
    }

    private void modificarIngrediente() {
        if (vista.getComboIdMod().getSelectedItem() == null) return;
        
        try {
            int idMod = Integer.parseInt(vista.getComboIdMod().getSelectedItem().toString());
            Nodo<Ingredientes> actual = this.inicio.getModeloInventario().getListaIngredientes().getLista();
            
            while (actual != null) {
                if (actual.getValor().getIdIngrediente() == idMod) {
                    actual.getValor().setNombre(vista.getTxtNombreMod().getText().trim());
                    actual.getValor().setCantDisponible(Double.parseDouble(vista.getTxtCantDispMod().getText().trim()));
                    actual.getValor().setCantAUtilizar(Double.parseDouble(vista.getTxtCantUsoMod().getText().trim()));
                    actual.getValor().setActualizado(vista.getTxtFechaMod().getText().trim());
                    actual.getValor().setUnidadDisponible(vista.getComboUniDispMod().getSelectedItem().toString());
                    actual.getValor().setUnidadUso(vista.getComboUniUsoMod().getSelectedItem().toString());
                    
                    JOptionPane.showMessageDialog(vista, "Ingrediente actualizado con éxito.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                    break;
                }
                actual = actual.getSig();
            }
        } catch (Exception ex) {
             JOptionPane.showMessageDialog(vista, "Verifica los datos numéricos.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void siguiente() {
        int index = vista.getComboIdMod().getSelectedIndex();
        if (index < vista.getComboIdMod().getItemCount() - 1) {
            vista.getComboIdMod().setSelectedIndex(index + 1);
            buscarIngrediente(); 
        }
    }

    private void anterior() {
        int index = vista.getComboIdMod().getSelectedIndex();
        if (index > 0) {
            vista.getComboIdMod().setSelectedIndex(index - 1);
            buscarIngrediente(); 
        }
    }

    private void cargarIDs() {
        vista.getComboIdMod().removeAllItems();
        Nodo<Ingredientes> actual = this.inicio.getModeloInventario().getListaIngredientes().getLista();
        
        while (actual != null) {
            vista.getComboIdMod().addItem(String.valueOf(actual.getValor().getIdIngrediente()));
            actual = actual.getSig();
        }
        
        if (vista.getComboIdMod().getItemCount() > 0) {
            vista.getComboIdMod().setSelectedIndex(0);
            buscarIngrediente();
        } else {
            vista.getTxtNombreMod().setText(""); vista.getTxtCantDispMod().setText(""); 
            vista.getTxtCantUsoMod().setText(""); vista.getTxtFechaMod().setText("");
        }
    }
}
