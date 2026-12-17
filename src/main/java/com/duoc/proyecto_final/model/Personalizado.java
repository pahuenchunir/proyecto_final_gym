package com.duoc.proyecto_final.model;

public class Personalizado extends Inscripcion implements ConEntrenador {

    public static final String TIPO = "Personalizado";
    public static final String PREFIJO = "PER";
    public static final String[] NIVELES = {"Principiante", "Intermedio", "Avanzado"};
    public static final int SESIONES_MINIMO = 1;
    public static final int SESIONES_MAXIMO = 5;

    private static final int BASE = 35000;
    private static final int VALOR_SESION = 12000;
    private static final int RECARGO_AVANZADO = 20;
    private static final int HORAS_POR_SESION = 1;

    private String nivel;
    private int sesionesSemana;

    public Personalizado() {
    }

    public Personalizado(String codigo, Cliente cliente, int meses, String nivel, int sesionesSemana) {
        super(codigo, cliente, meses);
        this.nivel = nivel;
        this.sesionesSemana = sesionesSemana;
    }

    public Personalizado(String codigo, Cliente cliente, int meses, String estado, String nivel, int sesionesSemana) {
        super(codigo, cliente, meses, estado);
        this.nivel = nivel;
        this.sesionesSemana = sesionesSemana;
    }

    @Override
    public String getTipo() {
        return TIPO;
    }

    @Override
    public String getDetalle() {
        return "Nivel " + nivel + ", " + sesionesSemana + " sesiones por semana";
    }

    @Override
    public int calcularMensualidad() {
        int mensualidad = BASE + VALOR_SESION * sesionesSemana;
        if (nivel.equals("Avanzado")) {
            mensualidad = mensualidad + mensualidad * RECARGO_AVANZADO / 100;
        }
        return mensualidad;
    }

    @Override
    public int calcularHorasEntrenador() {
        return sesionesSemana * HORAS_POR_SESION;
    }

    public String getNivel() {
        return nivel;
    }

    public void setNivel(String nivel) {
        this.nivel = nivel;
    }

    public int getSesionesSemana() {
        return sesionesSemana;
    }

    public void setSesionesSemana(int sesionesSemana) {
        this.sesionesSemana = sesionesSemana;
    }
}
