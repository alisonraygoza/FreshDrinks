/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Proyecto;

import javax.swing.*;
import java.awt.*;

public class GestionBebidas extends javax.swing.JInternalFrame {
    private Inicio inicio;
    private Barista barista;
    private Administrador admin;

    // Campos del formulario
    private JTextField txtNombre, txtPrecio, txtMinutos, txtIngredientes, txtBarista;
    private JComboBox<String> cmbTipo;
    private JButton btnGuardar, btnNuevo, btnEliminar, btnRegresar;
    private JTable tablaB;
    private JScrollPane scroll;
    private javax.swing.table.DefaultTableModel modeloTabla;

    // Constructor Barista
    public GestionBebidas(Inicio inicio, Barista b) {
        this.inicio = inicio;
        this.barista = b;
        construir("Barista");
    }

    // Constructor Admin
    public GestionBebidas(Inicio inicio, Administrador a) {
        this.inicio = inicio;
        this.admin = a;
        construir("Administrador");
    }

    private void construir(String rol) {
        setTitle("Gestión de Bebidas");
        setClosable(true);
        setResizable(true);
        setBorder(javax.swing.BorderFactory.createEmptyBorder());

        // Panel principal
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(new Color(251, 222, 156));
        panel.setBorder(javax.swing.BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // ── Formulario ──
        JPanel form = new JPanel(new GridLayout(7, 2, 8, 8));
        form.setBackground(new Color(251, 222, 156));

        txtNombre      = campo(); txtPrecio    = campo();
        txtMinutos     = campo(); txtIngredientes = campo();
        txtBarista     = campo();
        cmbTipo        = new JComboBox<>(new String[]{"Caliente", "Fría", "Natural"});
        cmbTipo.setBackground(new Color(255, 245, 225));

        // Si es barista, poner su nombre automáticamente
        if (barista != null) {
            txtBarista.setText(barista.getNombre());
            txtBarista.setEditable(false);
        }

        form.add(lbl("Nombre:"));        form.add(txtNombre);
        form.add(lbl("Precio ($):"));    form.add(txtPrecio);
        form.add(lbl("Tipo:"));          form.add(cmbTipo);
        form.add(lbl("Minutos Prep:"));  form.add(txtMinutos);
        form.add(lbl("Ingredientes:"));  form.add(txtIngredientes);
        form.add(lbl("Barista:"));       form.add(txtBarista);

        // ── Botones ──
        JPanel botones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        botones.setBackground(new Color(251, 222, 156));

        btnNuevo    = boton("Nuevo");
        btnGuardar  = boton("Guardar");
        btnEliminar = boton("Eliminar");
        btnRegresar = boton("Regresar");

        botones.add(btnNuevo);
        botones.add(btnGuardar);
        botones.add(btnEliminar);
        botones.add(btnRegresar);

        form.add(new JLabel()); // espacio
        form.add(botones);

        // ── Tabla ──
        modeloTabla = new javax.swing.table.DefaultTableModel(
            new String[]{"ID","Nombre","Precio","Tipo","Min.","Ingredientes","Barista"}, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        tablaB = new JTable(modeloTabla);
        Diseño.formatearTabla(tablaB);
        tablaB.setOpaque(false);
        scroll = new JScrollPane(tablaB);
        scroll.setOpaque(false);
        scroll.getViewport().setOpaque(false);
        scroll.setBorder(javax.swing.BorderFactory.createEmptyBorder());

        panel.add(form,   BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);

        
        javax.swing.JMenuBar menuBar = new javax.swing.JMenuBar();
Diseño.inicializarmenubar(menuBar, getClass(), 
    barista != null ? "Barista" : "Administrador");
setJMenuBar(menuBar);
        setContentPane(panel);
        pack();
        setSize(700, 500);

        cargarTabla();
        eventoTabla();
        eventosBotones();
    }

    // ── Helpers visuales ──
    private JTextField campo() {
        JTextField t = new JTextField();
        t.setBackground(new Color(255, 245, 225));
        t.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        t.setBorder(javax.swing.BorderFactory.createCompoundBorder(
            javax.swing.BorderFactory.createLineBorder(new Color(69, 21, 27), 1),
            javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        return t;
    }
    private JLabel lbl(String texto) {
        JLabel l = new JLabel(texto);
        l.setFont(new Font("Segoe UI", Font.BOLD, 13));
        l.setForeground(new Color(69, 21, 27));
        return l;
    }
    private JButton boton(String texto) {
        JButton b = new JButton(texto);
        b.setBackground(new Color(69, 21, 27));
        b.setForeground(Color.WHITE);
        b.setFont(new Font("Segoe UI", Font.BOLD, 13));
        b.setBorderPainted(false);
        b.setFocusPainted(false);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return b;
    }

    // ── Cargar tabla ──
    private void cargarTabla() {
        modeloTabla.setRowCount(0);
        Nodo<Bebida> actual = inicio.getModeloBebidas().getListaBebidas().getLista();
        while (actual != null) {
            Bebida b = actual.getValor();
            modeloTabla.addRow(new Object[]{
                b.getIdBebida(), b.getNombre(), "$"+b.getPrecio(),
                b.getTipo(), b.getMinutosPreparacion(),
                b.getIngredientes(), b.getNombreBarista()
            });
            actual = actual.getSig();
        }
    }

    // ── Al hacer clic en una fila, llena el formulario ──
    private void eventoTabla() {
        tablaB.getSelectionModel().addListSelectionListener(e -> {
            int fila = tablaB.getSelectedRow();
            if (fila < 0) return;
            txtNombre.setText(modeloTabla.getValueAt(fila, 1).toString());
            txtPrecio.setText(modeloTabla.getValueAt(fila, 2).toString().replace("$",""));
            cmbTipo.setSelectedItem(modeloTabla.getValueAt(fila, 3).toString());
            txtMinutos.setText(modeloTabla.getValueAt(fila, 4).toString());
            txtIngredientes.setText(modeloTabla.getValueAt(fila, 5).toString());
            txtBarista.setText(modeloTabla.getValueAt(fila, 6).toString());
        });
    }

    // ── Lógica de botones ──
    private void eventosBotones() {

        // Limpiar campos
        btnNuevo.addActionListener(e -> limpiar());

        // Guardar (agregar o editar)
        btnGuardar.addActionListener(e -> {
            try {
                String nombre = txtNombre.getText().trim();
                double precio = Double.parseDouble(txtPrecio.getText().trim());
                int minutos   = Integer.parseInt(txtMinutos.getText().trim());
                String tipo   = cmbTipo.getSelectedItem().toString();
                String ing    = txtIngredientes.getText().trim();
                String bar    = txtBarista.getText().trim();

                if (nombre.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "El nombre no puede estar vacío");
                    return;
                }

                int fila = tablaB.getSelectedRow();
                if (fila >= 0) {
                    // Editar existente
                    int id = (int) modeloTabla.getValueAt(fila, 0);
                    inicio.getModeloBebidas().editar(id, nombre, precio, minutos, tipo, ing, bar);
                    JOptionPane.showMessageDialog(this, "Bebida actualizada ✓");
                } else {
                    // Agregar nueva
                    inicio.getModeloBebidas().agregar(
                        new Bebida(0, nombre, precio, minutos, tipo, ing, bar));
                    JOptionPane.showMessageDialog(this, "Bebida agregada ✓");
                }
                cargarTabla();
                limpiar();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Precio y minutos deben ser números");
            }
        });

        // Eliminar seleccionada
        btnEliminar.addActionListener(e -> {
            int fila = tablaB.getSelectedRow();
            if (fila < 0) {
                JOptionPane.showMessageDialog(this, "Selecciona una bebida para eliminar");
                return;
            }
            String nombre = modeloTabla.getValueAt(fila, 1).toString();
            int confirm = JOptionPane.showConfirmDialog(this,
                "¿Eliminar \"" + nombre + "\"?", "Confirmar", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                inicio.getModeloBebidas().eliminar(nombre);
                cargarTabla();
                limpiar();
            }
        });

        // Regresar al menú
        btnRegresar.addActionListener(e -> {
            if (barista != null) inicio.MenuBarista(barista);
            else if (admin != null) inicio.MenuAdmin(admin);
            this.dispose();
        });
    }

    private void limpiar() {
        txtNombre.setText(""); txtPrecio.setText("");
        txtMinutos.setText(""); txtIngredientes.setText("");
        if (barista == null) txtBarista.setText("");
        cmbTipo.setSelectedIndex(0);
        tablaB.clearSelection();
    }
}
