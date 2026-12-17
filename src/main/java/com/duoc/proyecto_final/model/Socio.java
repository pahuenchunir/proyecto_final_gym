package com.duoc.proyecto_final.model;

public class Socio {

    private int idSocio;
    private String rut;
    private String nombre;
    private String telefono;

    public Socio() {
    }

    public Socio(String rut, String nombre, String telefono) {
        this(0, rut, nombre, telefono);
    }

    public Socio(int idSocio, String rut, String nombre, String telefono) {
        this.idSocio = idSocio;
        this.rut = rut;
        this.nombre = nombre;
        this.telefono = telefono;
    }

    public int getIdSocio() {
        return idSocio;
    }

    public void setIdSocio(int idSocio) {
        this.idSocio = idSocio;
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        this.rut = rut;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    @Override
    public String toString() {
        return rut + " - " + nombre;
    }
}
