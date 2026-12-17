package com.duoc.proyecto_final.model;

public class Musculacion extends Inscripcion {

    public static final String TIPO = "Musculación";
    public static final String PREFIJO = "MUS";
    public static final String[] HORARIOS = {"Mañana", "Tarde", "Libre"};
    public static final int DIAS_MINIMO = 2;
    public static final int DIAS_MAXIMO = 7;

    private static final int BASE = 20000;
    private static final int VALOR_DIA = 3000;

    private String horario;
    private int diasSemana;

    public Musculacion() {
    }

    public Musculacion(String codigo, Cliente cliente, int meses, String horario, int diasSemana) {
        super(codigo, cliente, meses);
        this.horario = horario;
        this.diasSemana = diasSemana;
    }

    public Musculacion(String codigo, Cliente cliente, int meses, String estado, String horario, int diasSemana) {
        super(codigo, cliente, meses, estado);
        this.horario = horario;
        this.diasSemana = diasSemana;
    }

    @Override
    public String getTipo() {
        return TIPO;
    }

    @Override
    public String getDetalle() {
        return "Horario " + horario + ", " + diasSemana + " días por semana";
    }

    @Override
    public int calcularMensualidad() {
        return BASE + VALOR_DIA * diasSemana;
    }

    public String getHorario() {
        return horario;
    }

    public void setHorario(String horario) {
        this.horario = horario;
    }

    public int getDiasSemana() {
        return diasSemana;
    }

    public void setDiasSemana(int diasSemana) {
        this.diasSemana = diasSemana;
    }
}
