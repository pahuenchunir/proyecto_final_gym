package com.duoc.proyecto_final.model;

public class ClaseGrupal extends Inscripcion implements ConEntrenador {

    public static final String TIPO = "Clase grupal";
    public static final String PREFIJO = "GRU";
    public static final String[] DISCIPLINAS = {"Spinning", "Yoga", "Zumba", "Pilates"};
    public static final int CLASES_MINIMO = 1;
    public static final int CLASES_MAXIMO = 5;

    private static final int BASE = 15000;
    private static final int VALOR_CLASE = 6000;
    private static final int HORAS_POR_CLASE = 1;

    private String disciplina;
    private int clasesSemana;

    public ClaseGrupal() {
    }

    public ClaseGrupal(String codigo, Cliente cliente, int meses, String disciplina, int clasesSemana) {
        super(codigo, cliente, meses);
        this.disciplina = disciplina;
        this.clasesSemana = clasesSemana;
    }

    public ClaseGrupal(String codigo, Cliente cliente, int meses, String estado, String disciplina, int clasesSemana) {
        super(codigo, cliente, meses, estado);
        this.disciplina = disciplina;
        this.clasesSemana = clasesSemana;
    }

    @Override
    public String getTipo() {
        return TIPO;
    }

    @Override
    public String getDetalle() {
        return disciplina + ", " + clasesSemana + " clases por semana";
    }

    @Override
    public int calcularMensualidad() {
        return BASE + VALOR_CLASE * clasesSemana;
    }

    @Override
    public int calcularHorasEntrenador() {
        return clasesSemana * HORAS_POR_CLASE;
    }

    public String getDisciplina() {
        return disciplina;
    }

    public void setDisciplina(String disciplina) {
        this.disciplina = disciplina;
    }

    public int getClasesSemana() {
        return clasesSemana;
    }

    public void setClasesSemana(int clasesSemana) {
        this.clasesSemana = clasesSemana;
    }
}
