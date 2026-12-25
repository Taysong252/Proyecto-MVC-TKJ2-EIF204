package com.mvc.init;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

import com.formdev.flatlaf.FlatLightLaf;
import com.mvc.controller.Controlador;

public class Main {

	public static void main(String[] args) {
	
		
		System.out.print(" hola Mundo");
		try {
              // Look & Feel moderno tipo Material Design
              UIManager.setLookAndFeel(new FlatLightLaf());
          } catch (Exception ex) {
              System.err.println("Error al aplicar FlatLaf");
          }
		 SwingUtilities.invokeLater(new Runnable() {
	            @Override
	            public void run() {
	                // Crear el controlador
	                Controlador controlador = new Controlador();
	                
	                // Crear y mostrar la ventana principal
	                controlador.mostrarPanelUniversidad();  // Mostramos la ventana de la universidad por defecto
	            }
	        });
}}

