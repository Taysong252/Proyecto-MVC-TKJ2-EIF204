package com.mvc.view;


import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import com.mvc.controller.Controlador;
import javax.swing.*;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;



public class PanelUniversidad extends JPanel {
	public JTable tablaUniversidad;
  
    private static final long serialVersionUID = 1L;
    private Controlador controlador;
    public JTextField nombreField, direccionField, telefonoField;
    JButton btnRegistrar,btnActualizar;
    public PanelUniversidad(Controlador controlador) {
        initComponents();
    }

    private void initComponents() {
    	 setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
         setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20)); // Márgenes internos

         // Panel Nombre
         JPanel panelNombre = new JPanel(new FlowLayout(FlowLayout.LEFT));
         JLabel nombreLabel = new JLabel("Nombre:  ");
         nombreField = new JTextField(20);
         panelNombre.add(nombreLabel);
         panelNombre.add(nombreField);

         // Panel Dirección
         JPanel panelDireccion = new JPanel(new FlowLayout(FlowLayout.LEFT));
         JLabel direccionLabel = new JLabel("Dirección:");
         direccionField = new JTextField(20);
         panelDireccion.add(direccionLabel);
         panelDireccion.add(direccionField);

         // Panel Teléfono
         JPanel panelTelefono = new JPanel(new FlowLayout(FlowLayout.LEFT));
         JLabel telefonoLabel = new JLabel("Teléfono:  ");
         telefonoField = new JTextField(20);
         panelTelefono.add(telefonoLabel);
         panelTelefono.add(telefonoField);

         // Panel Botones
         JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER));
         btnRegistrar = new JButton("Registrar Universidad");
         btnActualizar = new JButton("Actualizar Datos");
         panelBotones.add(btnRegistrar);
         panelBotones.add(btnActualizar);

         // Agregar todo al panel principal
         add(panelNombre);
         add(panelDireccion);
         add(panelTelefono);
         String[] columnas = {"ID", "Nombre", "Direccion"};
         DefaultTableModel modelo = new DefaultTableModel(columnas, 0);
         tablaUniversidad= new JTable(modelo);
         tablaUniversidad.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
         JPanel panelTabla = new JPanel(new BorderLayout());
         panelTabla.setBorder(BorderFactory.createTitledBorder("Lista de Universidades "));
         panelTabla.setPreferredSize(new Dimension(600, 200));

         JScrollPane scrollTabla = new JScrollPane(panelTabla);
         scrollTabla.setPreferredSize(new Dimension(580, 180));
         add(Box.createVerticalStrut(10)); // Espacio entre campos y botones
        
         add(panelTabla, BorderLayout.SOUTH);
         
       
         add(panelBotones);


    }

	public JButton getBtnRegistrar() {
		return btnRegistrar;
	}

	public void setBtnRegistrar(JButton btnRegistrar) {
		this.btnRegistrar = btnRegistrar;
	}

	public JButton getBtnActualizar() {
		return btnActualizar;
	}

	public void setBtnActualizar(JButton btnActualizar) {
		this.btnActualizar = btnActualizar;
	}

}