package com.duoc.proyecto_final.model;

public class Cliente {

    private int idCliente;
    private String rut;
    private String nombre;
    private String telefono;
    private int cantidadInscripciones;

    public Cliente() {
    }

    public Cliente(String rut, String nombre, String telefono) {
        this(0, rut, nombre, telefono);
    }

    public Cliente(int idCliente, String rut, String nombre, String telefono) {
        this.idCliente = idCliente;
        this.rut = rut;
        this.nombre = nombre;
        this.telefono = telefono;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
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

    public int getCantidadInscripciones() {
        return cantidadInscripciones;
    }

    public void setCantidadInscripciones(int cantidadInscripciones) {
        this.cantidadInscripciones = cantidadInscripciones;
    }

    @Override
    public String toString() {
        return rut + " - " + nombre;
    }
}
