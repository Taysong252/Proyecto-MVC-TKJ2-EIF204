package com.mvc.modelo;


import java.util.ArrayList;
import java.util.List;

public class Universidad {
    private String nombre;
    private String direccion;
    private String telefono;
    private List<Escuela> escuelas;

    public Universidad(String nombre, String direccion, String telefono) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.telefono = telefono;
        this.escuelas = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public List<Escuela> getEscuelas() {
        return escuelas;
    }

    public void agregarEscuela(Escuela escuela) {
        escuelas.add(escuela);
    }

    public void eliminarEscuela(Escuela escuela) {
        escuelas.remove(escuela);
    }
}