package com.mvc.view;

import javax.swing.*;
import com.mvc.controller.Controlador;
import java.awt.*;

public class VentanaPrincipal extends JFrame {

    private static final long serialVersionUID = 1L;
    private Controlador controlador;
    private JPanel panelContenido;

    public VentanaPrincipal(Controlador controlador, 
                            PanelUniversidad panelUniversidad, 
                            PanelEscuelas panelEscuelas, 
                            PanelCursos panelCursos) {
        this.controlador = controlador;
        setTitle("Sistema Universitario");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        initComponents(panelUniversidad, panelEscuelas, panelCursos);
    }

    private void initComponents(PanelUniversidad panelUniversidad, 
                                PanelEscuelas panelEscuelas, 
                                PanelCursos panelCursos) {
        // Panel con botones de navegación
        JPanel panelBotones = new JPanel(new FlowLayout());

        JButton btnUniversidad = new JButton("Gestionar Universidad");
        JButton btnEscuelas = new JButton("Gestionar Escuelas");
        JButton btnCursos = new JButton("Gestionar Cursos");

        panelBotones.add(btnUniversidad);
        panelBotones.add(btnEscuelas);
        panelBotones.add(btnCursos);

        // Panel de contenido con CardLayout
        panelContenido = new JPanel(new CardLayout());
        panelContenido.add(panelUniversidad, "Universidad ");
        panelContenido.add(panelEscuelas, "Escuelas ");
        panelContenido.add(panelCursos, "Cursos ");

        // Listeners para los botones
        btnUniversidad.addActionListener(e -> controlador.mostrarPanelUniversidad());
        btnEscuelas.addActionListener(e -> controlador.mostrarPanelEscuelas());
        btnCursos.addActionListener(e -> controlador.mostrarPanelCursos());

        // Layout principal
        setLayout(new BorderLayout());
        add(panelBotones, BorderLayout.NORTH);
        add(panelContenido, BorderLayout.CENTER);

        setVisible(true);
    }

    // Método para cambiar de panel
    public void mostrarPanel(String nombrePanel) {
        CardLayout cl = (CardLayout) panelContenido.getLayout();
        cl.show(panelContenido, nombrePanel);
    }
}