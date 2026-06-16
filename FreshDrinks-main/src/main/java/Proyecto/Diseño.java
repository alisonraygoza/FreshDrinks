/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Proyecto;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import javax.swing.BorderFactory;
import javax.swing.JDesktopPane;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.RootPaneContainer;
import javax.swing.SwingUtilities;
import javax.swing.plaf.basic.BasicInternalFrameUI;

/**
 *
 * @author Uriel
 */
public class Diseño {
    
    private static final Color fondo  = new Color(251, 222, 156);
    private static final Color borde   = new Color(69, 21, 27);
    private static final int grosor  = 5;
    private static java.awt.GridBagConstraints gbc;
    private static int filaActual = 0;

    public static void inicializar(RootPaneContainer ventana) {
        ventana.getContentPane().setBackground(fondo);
        ventana.getRootPane().setBorder(
            BorderFactory.createLineBorder(borde, grosor)
        );
    }
    
    public static void inicializarmenubar(JMenuBar jmenubar, Class<?> clase, 
            String texto){
        
        jmenubar.setOpaque(true);
        jmenubar.setBackground(new java.awt.Color(69, 21, 27));
        jmenubar.setBorder(javax.swing.BorderFactory.createEmptyBorder());
        
        jmenubar.setUI(new javax.swing.plaf.basic.BasicMenuBarUI() {
        @Override
        public void paint(java.awt.Graphics g, javax.swing.JComponent c) {
            g.setColor(new java.awt.Color(69, 21, 27));
            g.fillRect(0, 0, c.getWidth(), c.getHeight());
        }
        });
        
        jmenubar.setPreferredSize(new java.awt.Dimension(0, 40));
        
        java.awt.Image img = new javax.swing.ImageIcon(
        clase.getResource("/Proyecto/imgsproy/logo.png"))
        .getImage().getScaledInstance(45, 45, java.awt.Image.SCALE_SMOOTH);
        JLabel lbl = new JLabel(new javax.swing.ImageIcon(img));
        lbl.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 5));
        
        JLabel lbltipo = new JLabel(texto);
        lbltipo.setForeground(new java.awt.Color(251, 222, 156));
        lbltipo.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 15, 0, 15));
        lbltipo.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 15));
        
        
        jmenubar.add(lbl,0);
        jmenubar.add(lbltipo,1);
    }
    
    public static void inicializarmenus(JMenu... jmenus){
        for(JMenu menu : jmenus){
            menu.setForeground(new java.awt.Color(251, 222, 156));
            menu.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 15));
            menu.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 15, 0, 15));
        }   
    }
    
    public static void inicializarmenuitems(JMenuItem... items) {
        for (JMenuItem item : items) {
            item.setBackground(new java.awt.Color(234, 157, 174));
            item.setForeground(java.awt.Color.BLACK);
            item.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 13));
            item.setOpaque(true);
        }
    }
    
    public static void inicializarInternal(JFrame frame, JDesktopPane jdesk, JInternalFrame ventana) {
        frame.setLayout(new BorderLayout());
        frame.add(jdesk, BorderLayout.CENTER);
        frame.setSize(900, 600);       
        frame.setLocationRelativeTo(null);

        SwingUtilities.invokeLater(() -> {
            BasicInternalFrameUI ui = (BasicInternalFrameUI) ventana.getUI();
            ui.getNorthPane().setPreferredSize(new Dimension(0, 0));
            ui.getNorthPane().setVisible(false);

            ventana.setSize(jdesk.getSize());
            ventana.setLocation(0, 0);
        });

        frame.addComponentListener(new java.awt.event.ComponentAdapter() {
            @Override
            public void componentResized(java.awt.event.ComponentEvent e) {
                ventana.setSize(jdesk.getSize());
                ventana.setLocation(0, 0);
            }
        });
    }
    
    public static void ImagenFondo(JInternalFrame ventana) {
        JPanel fondo = new JPanel() {
        java.awt.Image imgFondo = new javax.swing.ImageIcon(
            ventana.getClass().getResource("/Proyecto/imgsproy/logo.png")).getImage();
        
        @Override
        protected void paintComponent(java.awt.Graphics g) {
            super.paintComponent(g);
            g.setColor(new java.awt.Color(251, 222, 156));
            g.fillRect(0, 0, getWidth(), getHeight());
          
            int tamano = Math.min(getWidth(), getHeight()) / 2;
            int x = (getWidth()  - tamano) / 2;
            int y = (getHeight() - tamano) / 2;
            g.drawImage(imgFondo, x, y, tamano, tamano, this);
        }
    };
        fondo.setOpaque(false);
        fondo.setLayout(new java.awt.GridBagLayout());
        ventana.setContentPane(fondo);
    
    }
    
    public static JPanel inicializarPanel(RootPaneContainer ventana) {
        filaActual = 0;
        
        javax.swing.JPanel panel = new javax.swing.JPanel(new java.awt.GridBagLayout());
        panel.setBackground(fondo);
        
        gbc = new java.awt.GridBagConstraints();
        gbc.gridx = 0;
        gbc.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gbc.insets = new java.awt.Insets(5, 40, 5, 40);
        
        ventana.getContentPane().setLayout(new java.awt.GridBagLayout());
        ventana.getContentPane().setBackground(fondo);
        java.awt.GridBagConstraints gbcOuter = new java.awt.GridBagConstraints();
        gbcOuter.anchor = java.awt.GridBagConstraints.NORTH;
        gbcOuter.weightx = 1.0;
        gbcOuter.weighty = 1.0;
        gbcOuter.fill = java.awt.GridBagConstraints.HORIZONTAL;
        ventana.getContentPane().add(panel, gbcOuter);
        
        return panel;
    }

    public static void agregar(javax.swing.JPanel panel, java.awt.Component componente) {
        gbc.gridy = filaActual++;
        panel.add(componente, gbc);
    }
    public static void formatearBarraBusqueda(javax.swing.JPanel panel, javax.swing.JLabel lbl, javax.swing.JTextField txt, javax.swing.JButton btn) {
        java.awt.Color colorVino = new java.awt.Color(69, 21, 27);
        java.awt.Color colorCrema = new java.awt.Color(251, 222, 156);
        java.awt.Font fuente = new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 15);

        if (panel != null) {
            panel.setOpaque(false);
            panel.setUI(new javax.swing.plaf.basic.BasicPanelUI() {
                @Override
                public void paint(java.awt.Graphics g, javax.swing.JComponent c) {
                    java.awt.Graphics2D g2 = (java.awt.Graphics2D) g.create();
                    g2.setRenderingHint(java.awt.RenderingHints.KEY_ANTIALIASING, java.awt.RenderingHints.VALUE_ANTIALIAS_ON);
                    g2.setColor(colorVino);
                    g2.fillRoundRect(0, 0, c.getWidth(), c.getHeight(), 30, 30);
                    g2.dispose();
                    super.paint(g, c);
                }
            });
        }

        if (lbl != null) {
            lbl.setForeground(colorCrema);
            lbl.setFont(fuente);
        }

        if (txt != null) {
            txt.setOpaque(false); 
            txt.setBackground(new java.awt.Color(0, 0, 0, 0));
            txt.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, colorCrema)); 
            txt.setForeground(colorCrema);
            txt.setFont(fuente);
            txt.setCaretColor(colorCrema);
        }

        if (btn != null) {
            btn.setOpaque(false);
            btn.setBackground(new java.awt.Color(0, 0, 0, 0));
            btn.setContentAreaFilled(false);
            btn.setBorderPainted(false);
            btn.setFocusPainted(false);
            btn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
            
            btn.setForeground(colorCrema);
            btn.setFont(new java.awt.Font("Segoe UI Emoji", java.awt.Font.PLAIN, 18));
            btn.setText("🔍");
        }
    }
    public static void formatearPestañas(javax.swing.JTabbedPane tab, String rutaImagen, javax.swing.JPanel... paneles) {
        java.awt.Color colorRosa = new java.awt.Color(234, 157, 174);
        
        // 1. EL TRUCO DE CRISTAL: Hacemos los paneles transparentes
        // Al ser transparentes, dejarán ver el diseño de burbujas y el rosa que pondremos de fondo
        for (javax.swing.JPanel panel : paneles) {
            panel.setOpaque(false);
        }

        tab.setOpaque(false); 
        
        // 2. Control total del lienzo
        tab.setUI(new javax.swing.plaf.basic.BasicTabbedPaneUI() {
            java.net.URL url = Diseño.class.getResource(rutaImagen);
            java.awt.Image imagen = (url != null) ? new javax.swing.ImageIcon(url).getImage() : null;

            @Override
            public void paint(java.awt.Graphics g, javax.swing.JComponent c) {
                // A) Pintamos TODO el recuadro de rosa primero
                g.setColor(colorRosa);
                g.fillRect(0, 0, c.getWidth(), c.getHeight());

                // B) Pintamos las burbujas desde arriba hasta donde queramos (ej. 180 píxeles)
                // Esto cubrirá la zona de las pestañas Y el inicio del formulario
                if (imagen != null) {
                    g.drawImage(imagen, 0, 0, c.getWidth(), 180, c);
                }
                
                // C) Dejamos que Java dibuje las pestañas y los campos de texto encima del fondo
                super.paint(g, c);
            }

            // D) Pestañas de color BLANCO SÓLIDO para que destaquen
            @Override
            protected void paintTabBackground(java.awt.Graphics g, int tabPlacement, int tabIndex, int x, int y, int w, int h, boolean isSelected) {
                // Si la seleccionas es blanca, si no, un blanco muy ligerito
                g.setColor(isSelected ? java.awt.Color.WHITE : new java.awt.Color(245, 245, 245));
                g.fillRect(x, y, w, h);
            }

            // E) Borde cuadrado negro (como tu diseño)
            @Override
            protected void paintTabBorder(java.awt.Graphics g, int tabPlacement, int tabIndex, int x, int y, int w, int h, boolean isSelected) {
                g.setColor(java.awt.Color.BLACK);
                g.drawRect(x, y, w, h);
            }

            // F) Borramos la línea que rodea el formulario
            @Override
            protected void paintContentBorder(java.awt.Graphics g, int tabPlacement, int selectedIndex) {
                // Vacío para que quede limpio
            }

            // G) Letras Negras y en Negrita para las pestañas
            @Override
            protected void paintText(java.awt.Graphics g, int tabPlacement, java.awt.Font font, java.awt.FontMetrics metrics, int tabIndex, String title, java.awt.Rectangle textRect, boolean isSelected) {
                g.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 14));
                g.setColor(java.awt.Color.BLACK);
                super.paintText(g, tabPlacement, font, metrics, tabIndex, title, textRect, isSelected);
            }
            
            // H) Tamaño de las pestañas (Margen interno para hacerlas más anchas)
            @Override
            protected java.awt.Insets getTabInsets(int tabPlacement, int tabIndex) {
                return new java.awt.Insets(8, 25, 8, 25);
            }
        });
    }
    public static void formatearEtiquetasFormulario(javax.swing.JLabel titulo, javax.swing.JLabel... campos) {
        java.awt.Color colorVino = new java.awt.Color(69, 21, 27);
        
        if (titulo != null) {
            titulo.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 26));
            titulo.setForeground(colorVino);
        }
        
        for (javax.swing.JLabel label : campos) {
            label.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 16));
            label.setForeground(colorVino);
        }
    }

    public static void formatearEntradasFormulario(java.awt.Component... componentes) {
        java.awt.Color colorGrisInput = new java.awt.Color(215, 215, 215);
        java.awt.Color colorVino = new java.awt.Color(69, 21, 27);
        java.awt.Font fuente = new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 14);

        for (java.awt.Component comp : componentes) {
            comp.setBackground(colorGrisInput);
            comp.setForeground(colorVino);
            comp.setFont(fuente);

            if (comp instanceof javax.swing.JTextField) {
                javax.swing.JTextField txt = (javax.swing.JTextField) comp;
                txt.setBorder(javax.swing.BorderFactory.createCompoundBorder(
                    new javax.swing.border.LineBorder(colorGrisInput, 6, true),
                    javax.swing.BorderFactory.createEmptyBorder(0, 5, 0, 5)
                ));
            }
            
            if (comp instanceof javax.swing.JComboBox) {
                javax.swing.JComboBox<?> combo = (javax.swing.JComboBox<?>) comp;
                combo.setBorder(javax.swing.BorderFactory.createLineBorder(colorGrisInput, 1));
            }
        }
    }

    public static void formatearBotonFormulario(javax.swing.JButton boton) {
        java.awt.Color colorVino = new java.awt.Color(69, 21, 27);
        java.awt.Color colorCrema = new java.awt.Color(251, 222, 156);

        boton.setBackground(colorVino);
        boton.setForeground(colorCrema);
        boton.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 16));
        boton.setFocusPainted(false);
        boton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        
        boton.setBorder(javax.swing.BorderFactory.createCompoundBorder(
            new javax.swing.border.LineBorder(colorVino, 4, true),
            javax.swing.BorderFactory.createEmptyBorder(5, 20, 5, 20)
        ));
    }
    
    public static void formatearTabla(javax.swing.JTable tabla) {
        Color colorCabeceraBG = new Color(69, 21, 27);   // #45151B (Vino)
        Color colorCabeceraFG = new Color(251, 222, 156); // #FBDE9C (Crema para texto del header)
        Color colorFilaPar    = new Color(251, 222, 156); // #FBDE9C (Crema)
        Color colorFilaImpar  = new Color(249, 146, 86);  // #F99256 (Naranja)
        Color colorSeleccion  = new Color(234, 157, 174); // #EA9DAE (Rosa)
        
        tabla.setRowHeight(35);
        tabla.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 13));
        tabla.setForeground(Color.BLACK);
        tabla.setSelectionBackground(colorSeleccion);
        tabla.setSelectionForeground(Color.BLACK);
        tabla.setShowGrid(true);
        tabla.setGridColor(colorCabeceraBG);

        tabla.getTableHeader().setDefaultRenderer(new javax.swing.table.DefaultTableCellRenderer() {
            @Override
            public java.awt.Component getTableCellRendererComponent(javax.swing.JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                java.awt.Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                c.setBackground(colorCabeceraBG);
                c.setForeground(colorCabeceraFG);
                c.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 15));
                ((javax.swing.JLabel) c).setHorizontalAlignment(javax.swing.JLabel.CENTER);
                return c;
            }
        });

        tabla.setDefaultRenderer(Object.class, new javax.swing.table.DefaultTableCellRenderer() {
            @Override
            public java.awt.Component getTableCellRendererComponent(javax.swing.JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                java.awt.Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                ((javax.swing.JLabel) c).setHorizontalAlignment(javax.swing.JLabel.CENTER);
                if (!isSelected) {
                    if (row % 2 == 0) {
                        c.setBackground(colorFilaPar);
                    } else {
                        c.setBackground(colorFilaImpar);
                    }
                }
                return c;
            }
        });
    }
}
