package com.mvc.view;

import javax.swing.*;
import com.mvc.controller.Controlador;


public class PanelCursos extends JPanel {
 
    private static final long serialVersionUID = 1L;
    private Controlador controlador;
    public JTextField siglaField, nombreCursoField;

    public PanelCursos(Controlador controlador) {
        this.controlador = controlador;
        initComponents();
    }

    private void initComponents() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        JLabel siglaLabel = new JLabel("Sigla del Curso:");
        siglaField = new JTextField(20);

        JLabel nombreLabel = new JLabel("Nombre del Curso:");
        nombreCursoField = new JTextField(20);

        JButton btnRegistrarCurso = new JButton("Registrar Curso");
        JButton btnVerCursos = new JButton("Ver Cursos");

        btnRegistrarCurso.addActionListener(e -> controlador.registrarCurso()); // Conectar el botón al controlador

        add(siglaLabel);
        add(siglaField);
        add(nombreLabel);
        add(nombreCursoField);
        add(btnRegistrarCurso);
        add(btnVerCursos);
    }
}