package com.duoc.proyecto_final.model;

public abstract class Inscripcion {

    public static final String[] ESTADOS = {"Pendiente", "Activa", "Congelada", "Finalizada"};
    public static final int MESES_MINIMO = 1;
    public static final int MESES_MAXIMO = 12;

    private String codigo;
    private Cliente cliente;
    private int meses;
    private String estado;

    public Inscripcion() {
    }

    public Inscripcion(String codigo, Cliente cliente, int meses) {
        this(codigo, cliente, meses, ESTADOS[0]);
    }

    public Inscripcion(String codigo, Cliente cliente, int meses, String estado) {
        this.codigo = codigo;
        this.cliente = cliente;
        this.meses = meses;
        this.estado = estado;
    }

    public abstract String getTipo();

    public abstract String getDetalle();

    public abstract int calcularMensualidad();

    public int getMensualidad() {
        return calcularMensualidad();
    }

    public int getHorasEntrenador() {
        if (this instanceof ConEntrenador) {
            ConEntrenador conEntrenador = (ConEntrenador) this;
            return conEntrenador.calcularHorasEntrenador();
        }
        return 0;
    }

    public String getRutCliente() {
        return cliente.getRut();
    }

    public String getNombreCliente() {
        return cliente.getNombre();
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public int getMeses() {
        return meses;
    }

    public void setMeses(int meses) {
        this.meses = meses;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
