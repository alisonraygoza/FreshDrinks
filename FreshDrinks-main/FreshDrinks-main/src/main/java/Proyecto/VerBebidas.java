/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Proyecto;

import POJO.Bebida;
import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;

public class VerBebidas extends JInternalFrame {

    private ListaBebidas listaBebidas;
    private DefaultTableModel modelo;

    public VerBebidas(ListaBebidas listaBebidas) {
        this.listaBebidas = listaBebidas;
        setTitle("Ver Bebidas");
        setSize(750, 420);
        setClosable(true);
        setResizable(true);

        JPanel fondo = fondoPanel(new BorderLayout(10, 10));
        fondo.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Título
        JLabel titulo = new JLabel("Catálogo de Bebidas", SwingConstants.CENTER);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titulo.setForeground(new Color(69, 21, 27));
        fondo.add(titulo, BorderLayout.NORTH);

        // Tabla — columnas según RQF10
        String[] cols = {"ID", "Nombre", "Precio ($)", "Mins.", "Tipo", "Ingredientes", "Barista"};
        modelo = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };
        JTable tabla = new JTable(modelo);
        estilizarTabla(tabla);

        // Ancho de columnas
        tabla.getColumnModel().getColumn(0).setPreferredWidth(30);
        tabla.getColumnModel().getColumn(3).setPreferredWidth(40);
        tabla.getColumnModel().getColumn(5).setPreferredWidth(200);

        fondo.add(new JScrollPane(tabla), BorderLayout.CENTER);

        // Botón actualizar
        JButton btnActualizar = crearBoton("↺  Actualizar");
        btnActualizar.addActionListener(e -> cargarDatos());
        JPanel sur = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        sur.setOpaque(false);
        sur.add(btnActualizar);
        fondo.add(sur, BorderLayout.SOUTH);

        setContentPane(fondo);
        cargarDatos();
    }

    private void cargarDatos() {
        modelo.setRowCount(0);
        for (Bebida b : listaBebidas.toArray()) {
            modelo.addRow(new Object[]{
                b.getIdBebida(),
                b.getNombre(),
                String.format("$%.2f", b.getPrecio()),
                b.getMinutosPreparacion() + " min",
                b.getTipo(),
                b.getIngredientesTexto(),
               b.getNombreBarista() != null ? b.getNombreBarista() : "—"
            });
        }
    }

    // ── Helpers de estilo ─────────────────────────────────────────
    private JPanel fondoPanel(LayoutManager layout) {
        return new JPanel(layout) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.setColor(new Color(251, 222, 156));
                g.fillRect(0, 0, getWidth(), getHeight());
            }
        };
    }

    private void estilizarTabla(JTable t) {
        t.setBackground(new Color(255, 245, 220));
        t.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        t.setRowHeight(28);
        t.setGridColor(new Color(69, 21, 27));
        t.setSelectionBackground(new Color(234, 157, 174));
        t.setSelectionForeground(Color.BLACK);
        JTableHeader h = t.getTableHeader();
        h.setBackground(new Color(69, 21, 27));
        h.setForeground(new Color(251, 222, 156));
        h.setFont(new Font("Segoe UI", Font.BOLD, 13));
    }

    private JButton crearBoton(String texto) {
        JButton btn = new JButton(texto);
        btn.setBackground(new Color(69, 21, 27));
        btn.setForeground(new Color(251, 222, 156));
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        return btn;
    }
}
