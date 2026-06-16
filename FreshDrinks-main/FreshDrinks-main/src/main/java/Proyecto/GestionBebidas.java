/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Proyecto;

import Proyecto.Barista;
import POJO.Bebida;
import POJO.Ingrediente;
import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.util.ArrayList;

public class GestionBebidas extends JInternalFrame {

    private ListaBebidas listaBebidas;
    private Ingrediente[] todosIngredientes; // del inventario
    private Proyecto.Barista baristaActual;

    private DefaultTableModel modeloTabla;
    private JTable tabla;
    private JTextField txtNombre, txtPrecio, txtMinutos;
    private JComboBox<String> cbTipo;
    private JList<Ingrediente> listIngredientes;
    private JLabel lblMensaje;
    private int idSeleccionado = -1;

    /**
     * @param listaBebidas lista compartida de bebidas
     * @param ingredientes arreglo de ingredientes del inventario
     * @param baristaActual barista que inició sesión
     */
    public GestionBebidas(ListaBebidas listaBebidas,
            Ingrediente[] ingredientes,
            Barista baristaActual) {
        this.listaBebidas = listaBebidas;
        this.todosIngredientes = ingredientes;
        this.baristaActual = baristaActual;

        setTitle("Gestión de Bebidas");
        setSize(800, 520);
        setClosable(true);
        setResizable(true);

        JPanel fondo = fondoPanel(new BorderLayout(10, 10));
        fondo.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Título
        JLabel titulo = new JLabel("Agregar / Modificar Bebidas", SwingConstants.CENTER);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titulo.setForeground(new Color(69, 21, 27));
        fondo.add(titulo, BorderLayout.NORTH);

        // Centro
        JPanel centro = new JPanel(new GridLayout(1, 2, 15, 0));
        centro.setOpaque(false);
        centro.add(panelFormulario());
        centro.add(panelTabla());
        fondo.add(centro, BorderLayout.CENTER);

        // Mensaje
        lblMensaje = new JLabel(" ", SwingConstants.CENTER);
        lblMensaje.setFont(new Font("Segoe UI", Font.ITALIC, 13));
        lblMensaje.setForeground(new Color(69, 21, 27));
        fondo.add(lblMensaje, BorderLayout.SOUTH);

        setContentPane(fondo);
        cargarTabla();
    }

    // ── Formulario ────────────────────────────────────────────────
    private JPanel panelFormulario() {
        JPanel p = new JPanel(new GridBagLayout());
        p.setOpaque(false);
        p.setBorder(titledBorder("Datos de la Bebida"));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 10, 6, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        gbc.gridx = 0;

        // Nombre
        gbc.gridy = 0;
        p.add(etiqueta("Nombre:"), gbc);
        gbc.gridy = 1;
        txtNombre = campo();
        p.add(txtNombre, gbc);

        // Tipo
        gbc.gridy = 2;
        p.add(etiqueta("Tipo:"), gbc);
        gbc.gridy = 3;
        cbTipo = new JComboBox<>(new String[]{"Caliente", "Fría", "Especial"});
        cbTipo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        p.add(cbTipo, gbc);

        // Precio
        gbc.gridy = 4;
        p.add(etiqueta("Precio ($):"), gbc);
        gbc.gridy = 5;
        txtPrecio = campo();
        p.add(txtPrecio, gbc);

        // Minutos
        gbc.gridy = 6;
        p.add(etiqueta("Mins. preparación:"), gbc);
        gbc.gridy = 7;
        txtMinutos = campo();
        p.add(txtMinutos, gbc);

        // Ingredientes (selección múltiple)
        gbc.gridy = 8;
        p.add(etiqueta("Ingredientes (Ctrl+clic):"), gbc);
        gbc.gridy = 9;
        listIngredientes = new JList<>(todosIngredientes);
        listIngredientes.setSelectionMode(
                ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        listIngredientes.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        listIngredientes.setBackground(new Color(255, 245, 220));
        listIngredientes.setVisibleRowCount(4);
        p.add(new JScrollPane(listIngredientes), gbc);

        // Botones
        gbc.gridy = 10;
        JPanel btnPanel = new JPanel(new GridLayout(1, 2, 8, 0));
        btnPanel.setOpaque(false);
        JButton btnAgregar = crearBoton("Agregar", new Color(69, 21, 27));
        JButton btnModificar = crearBoton("Modificar", new Color(139, 60, 74));
        btnAgregar.addActionListener(e -> agregarBebida());
        btnModificar.addActionListener(e -> modificarBebida());
        btnPanel.add(btnAgregar);
        btnPanel.add(btnModificar);
        p.add(btnPanel, gbc);

        // Limpiar
        gbc.gridy = 11;
        JButton btnLimpiar = crearBoton("Limpiar", new Color(150, 150, 150));
        btnLimpiar.addActionListener(e -> limpiar());
        p.add(btnLimpiar, gbc);

        return p;
    }

    // ── Tabla ─────────────────────────────────────────────────────
    private JPanel panelTabla() {
        JPanel p = new JPanel(new BorderLayout(0, 8));
        p.setOpaque(false);
        p.setBorder(titledBorder("Lista de Bebidas"));

        String[] cols = {"ID", "Nombre", "Tipo", "Precio", "Mins.", "Barista"};
        modeloTabla = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };
        tabla = new JTable(modeloTabla);
        estilizarTabla(tabla);

        // Clic en fila → cargar en formulario
        tabla.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tabla.getSelectedRow() != -1) {
                cargarEnFormulario(tabla.getSelectedRow());
            }
        });

        p.add(new JScrollPane(tabla), BorderLayout.CENTER);
        return p;
    }

    // ── Lógica ────────────────────────────────────────────────────
    private void agregarBebida() {
        if (!validar()) {
            return;
        }
        Bebida b = new Bebida(
                0,
                txtNombre.getText().trim(),
                Double.parseDouble(txtPrecio.getText().trim()),
                Integer.parseInt(txtMinutos.getText().trim()),
                (String) cbTipo.getSelectedItem(),
                getIngredientesSeleccionados(),
                baristaActual.getNombre() // <-- solo el nombre
        );
        listaBebidas.agregar(b);
        lblMensaje.setText("✓ Bebida agregada correctamente.");
        limpiar();
        cargarTabla();
    }

    private void modificarBebida() {
        if (idSeleccionado == -1) {
            lblMensaje.setText("⚠ Selecciona una bebida de la tabla primero.");
            return;
        }
        if (!validar()) {
            return;
        }
        boolean ok = listaBebidas.modificar(
                idSeleccionado,
                txtNombre.getText().trim(),
                Double.parseDouble(txtPrecio.getText().trim()),
                Integer.parseInt(txtMinutos.getText().trim()),
                (String) cbTipo.getSelectedItem(),
                getIngredientesSeleccionados(),
                baristaActual.getNombre() // <-- solo el nombre
        );
        lblMensaje.setText(ok ? "✓ Bebida modificada." : "✗ Error: ID no encontrado.");
        limpiar();
        cargarTabla();
    }

    private void cargarEnFormulario(int fila) {
        idSeleccionado = (int) modeloTabla.getValueAt(fila, 0);
        Bebida b = listaBebidas.buscarPorId(idSeleccionado);
        if (b == null) {
            return;
        }
        txtNombre.setText(b.getNombre());
        txtPrecio.setText(String.valueOf(b.getPrecio()));
        txtMinutos.setText(String.valueOf(b.getMinutosPreparacion()));
        cbTipo.setSelectedItem(b.getTipo());

        // Reseleccionar ingredientes en el JList
        if (b.getIngredientes() != null) {
            java.util.List<Integer> indices = new ArrayList<>();
            for (int i = 0; i < todosIngredientes.length; i++) {
                for (Ingrediente ing : b.getIngredientes()) {
                    if (todosIngredientes[i].getIdIngrediente()
                            == ing.getIdIngrediente()) {
                        indices.add(i);
                    }
                }
            }
            int[] arr = indices.stream().mapToInt(Integer::intValue).toArray();
            listIngredientes.setSelectedIndices(arr);
        }
        lblMensaje.setText("Editando ID: " + idSeleccionado);
    }

    private void cargarTabla() {
        modeloTabla.setRowCount(0);
        for (Bebida b : listaBebidas.toArray()) {
            modeloTabla.addRow(new Object[]{
                b.getIdBebida(),
                b.getNombre(),
                b.getTipo(),
                String.format("$%.2f", b.getPrecio()),
                b.getMinutosPreparacion() + " min",
               b.getNombreBarista() != null ? b.getNombreBarista() : "—"
            });
        }
    }

    private Ingrediente[] getIngredientesSeleccionados() {
        java.util.List<Ingrediente> sel = listIngredientes.getSelectedValuesList();
        return sel.toArray(new Ingrediente[0]);
    }

    private void limpiar() {
        idSeleccionado = -1;
        txtNombre.setText("");
        txtPrecio.setText("");
        txtMinutos.setText("");
        cbTipo.setSelectedIndex(0);
        listIngredientes.clearSelection();
        tabla.clearSelection();
        lblMensaje.setText(" ");
    }

    private boolean validar() {
        if (txtNombre.getText().trim().isEmpty()) {
            lblMensaje.setText("⚠ El nombre no puede estar vacío.");
            return false;
        }
        try {
            double p = Double.parseDouble(txtPrecio.getText().trim());
            if (p < 0) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException ex) {
            lblMensaje.setText("⚠ Precio inválido.");
            return false;
        }
        try {
            int m = Integer.parseInt(txtMinutos.getText().trim());
            if (m < 0) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException ex) {
            lblMensaje.setText("⚠ Minutos inválidos.");
            return false;
        }
        return true;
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
        t.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        t.setRowHeight(26);
        t.setGridColor(new Color(69, 21, 27));
        t.setSelectionBackground(new Color(234, 157, 174));
        t.setSelectionForeground(Color.BLACK);
        JTableHeader h = t.getTableHeader();
        h.setBackground(new Color(69, 21, 27));
        h.setForeground(new Color(251, 222, 156));
        h.setFont(new Font("Segoe UI", Font.BOLD, 12));
    }

    private javax.swing.border.TitledBorder titledBorder(String texto) {
        return BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(69, 21, 27), 2),
                texto,
                javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION,
                javax.swing.border.TitledBorder.DEFAULT_POSITION,
                new Font("Segoe UI", Font.BOLD, 13),
                new Color(69, 21, 27)
        );
    }

    private JLabel etiqueta(String txt) {
        JLabel l = new JLabel(txt);
        l.setFont(new Font("Segoe UI", Font.BOLD, 13));
        l.setForeground(new Color(69, 21, 27));
        return l;
    }

    private JTextField campo() {
        JTextField tf = new JTextField();
        tf.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tf.setBackground(new Color(255, 245, 220));
        tf.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(69, 21, 27)),
                BorderFactory.createEmptyBorder(4, 8, 4, 8)
        ));
        return tf;
    }

    private JButton crearBoton(String txt, Color bg) {
        JButton btn = new JButton(txt);
        btn.setBackground(bg);
        btn.setForeground(new Color(251, 222, 156));
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        return btn;
    }
}
