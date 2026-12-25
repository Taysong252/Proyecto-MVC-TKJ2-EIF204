package com.mvc.controller;

import javax.swing.JOptionPane;
import com.mvc.modelo.Curso;
import com.mvc.modelo.Escuela;
import com.mvc.modelo.Universidad;
import com.mvc.view.PanelCursos;
import com.mvc.view.PanelEscuelas;
import com.mvc.view.PanelUniversidad;
import com.mvc.view.VentanaPrincipal;

public class Controlador {
    private Universidad universidad;
    private VentanaPrincipal ventanaPrincipal;
    private PanelUniversidad panelUniversidad;
    private PanelEscuelas panelEscuelas;
    private PanelCursos panelCursos;

    public Controlador() {
        // Crear la ventana y los paneles
        panelUniversidad = new PanelUniversidad(this);
        panelEscuelas = new PanelEscuelas(this);
        panelCursos = new PanelCursos(this);
        ventanaPrincipal = new VentanaPrincipal(this, panelUniversidad, panelEscuelas, panelCursos);
        agregarControladorUni();
        agregarControladorEscuelas();
    }

    public void mostrarPanelUniversidad() {
        ventanaPrincipal.mostrarPanel("Universidad");
    }

    public void mostrarPanelEscuelas() {
        ventanaPrincipal.mostrarPanel("Escuelas");
    }

    public void mostrarPanelCursos() {
        ventanaPrincipal.mostrarPanel("Cursos");
    }
  public void agregarControladorUni() {
	  panelUniversidad.getBtnRegistrar().addActionListener(e->{
		  registrarUniversidad();
		  limpiarDatosUni();
		  
	  });
	  panelUniversidad.getBtnActualizar().addActionListener(e->{
		  actualizarUniversidad();
		  limpiarDatosUni();
	  });
  }
  public void agregarControladorEscuelas() {
	  panelEscuelas.getBtnRegistrarEscuela().addActionListener(e->{
		  if(this.universidad == null) {
			  JOptionPane.showMessageDialog(null,"NO SE HA REGISTRADO UNA UNIVERSIDAD");
		  }
		  else {
		  registrarEscuelas();
		  limpiarDatosEscuelas();
		  }
	  });
	  panelEscuelas.getBtnVerEscuelas().addActionListener(e->{
		  mostrarEscuelas();
	  });
  }
    // Registrar Universidad
    public void registrarUniversidad() {
        String varNombre = panelUniversidad.nombreField.getText().trim();
        String varDireccion = panelUniversidad.direccionField.getText().trim();
        String varTelefono = panelUniversidad.telefonoField.getText().trim();

        // Validaciones
        if (varNombre.isEmpty() || varDireccion.isEmpty() || varTelefono.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Todos los campos son obligatorios.");
            return;
        }

        try {
            this.universidad = new Universidad(varNombre, varDireccion, varTelefono); // Usar telefono como int
            JOptionPane.showMessageDialog(null, "Universidad registrada correctamente.");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "El teléfono debe ser un número.");
        }
    }
    //ACTUALIZAR UNIVERSIDAD
    public void actualizarUniversidad() {
    	if(this.universidad == null) {
    	JOptionPane.showMessageDialog(null, "NO SE PUEDE ACTUALIZAR SI NO SE HA REGISTRADO"
    			+ " UNA UNIVERSIDAD.");
    	}
    	else {
    	if (panelUniversidad.nombreField.getText().trim().isEmpty()) {
 
        String varDireccion = panelUniversidad.direccionField.getText().trim();
        String varTelefono = panelUniversidad.telefonoField.getText().trim();
        
        universidad.setDireccion(varDireccion);
        universidad.setTelefono(varTelefono);
        
    	JOptionPane.showMessageDialog(null, "SE HA ACTUALIZADO CORRECTAMENTE");
    	}
    	else {
    		JOptionPane.showMessageDialog(null, "EL NOMBRE NO SE PUEDE CAMBIAR,"
    				+ "SIMPLEMENTE NO PONER NADA");
    	}
    	}
    }
    public void limpiarDatosUni() {
    	panelUniversidad.nombreField.setText("");
    	panelUniversidad.direccionField.setText("");
    	panelUniversidad.telefonoField.setText("");
    }
    public void limpiarDatosEscuelas() {
     	panelEscuelas.nombreEscuelaField.setText("");
    }
    public void limpiarDatosCursos() {
    	panelCursos.nombreCursoField.setText("");
    	panelCursos.siglaField.setText("");
    }
    


    // Registrar Escuelas
    public void registrarEscuelas() {
        String varNombre = panelEscuelas.nombreEscuelaField.getText().trim();
        if (varNombre.isEmpty()) {
            JOptionPane.showMessageDialog(null, "El nombre de la escuela es obligatorio.");
            return;
        }

        Escuela escuela = new Escuela(varNombre);
        this.universidad.agregarEscuela(escuela);
        JOptionPane.showMessageDialog(null, "Escuela registrada correctamente.");
    }

    // Mostrar Escuelas
    public void mostrarEscuelas() {
        if (this.universidad == null) {
            JOptionPane.showMessageDialog(null, "NO SE HA REGISTRADO UNA ESCUELA");
            return;
        }

        StringBuilder sb = new StringBuilder();
        for (Escuela escuela : universidad.getEscuelas()) {
            sb.append(escuela.getNombre()).append("\n");
        }

        JOptionPane.showMessageDialog(null, sb.toString(), "Escuelas Registradas "+universidad.getNombre()
        		, JOptionPane.INFORMATION_MESSAGE);
    }

    // Registrar Curso
    public void registrarCurso() {
        String sigla = panelCursos.siglaField.getText().trim();
        String nombreCurso = panelCursos.nombreCursoField.getText().trim();

        if (sigla.isEmpty() || nombreCurso.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Ambos campos son obligatorios.");
            return;
        }

        Curso curso = new Curso(sigla, nombreCurso);
        // Aquí agregar lógica para añadir el curso a la universidad o escuela si es necesario.
        JOptionPane.showMessageDialog(null, "Curso registrado correctamente.");
    }
}