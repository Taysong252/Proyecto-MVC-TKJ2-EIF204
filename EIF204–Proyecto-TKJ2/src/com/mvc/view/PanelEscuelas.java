package com.mvc.view;

import javax.swing.*;
import com.mvc.controller.Controlador;

public class PanelEscuelas extends JPanel {
 
    private static final long serialVersionUID = 1L;
    private Controlador controlador;
    public JTextField nombreEscuelaField;
    private JButton btnRegistrarEscuela,btnVerEscuelas;
    public PanelEscuelas(Controlador controlador) {
        this.controlador = controlador;
        initComponents();
    }

    private void initComponents() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        JLabel nombreEscuelaLabel = new JLabel("Nombre de la Escuela:");
        nombreEscuelaField = new JTextField(20);

        btnRegistrarEscuela = new JButton("Registrar Escuela");
        btnVerEscuelas = new JButton("Ver Escuelas");

        add(nombreEscuelaLabel);
        add(nombreEscuelaField);
        add(btnRegistrarEscuela);
        add(btnVerEscuelas);
    }

	public JButton getBtnRegistrarEscuela() {
		return btnRegistrarEscuela;
	}

	public void setBtnRegistrarEscuela(JButton btnRegistrarEscuela) {
		this.btnRegistrarEscuela = btnRegistrarEscuela;
	}

	public JButton getBtnVerEscuelas() {
		return btnVerEscuelas;
	}

	public void setBtnVerEscuelas(JButton btnVerEscuelas) {
		this.btnVerEscuelas = btnVerEscuelas;
	}
    
}