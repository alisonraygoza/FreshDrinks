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
    
    
}
