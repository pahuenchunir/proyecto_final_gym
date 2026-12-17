package com.duoc.proyecto_final.validacion;

import com.duoc.proyecto_final.exception.ValidacionException;

public class Validador {

    public static final String FORMATO_RUT = "\\d{7,8}-[0-9kK]";
    public static final String FORMATO_TELEFONO = "\\d{9}";
    public static final String FORMATO_NUMERO_CODIGO = "-\\d{4}";
    public static final int LARGO_MAXIMO_NOMBRE = 80;

    public static String validarObligatorio(String valor, String campo) throws ValidacionException {
        if (valor == null || valor.trim().isEmpty()) {
            throw new ValidacionException("El campo " + campo + " es obligatorio.");
        }
        return valor.trim();
    }

    public static int validarRango(String texto, String campo, int minimo, int maximo) throws ValidacionException {
        String valor = validarObligatorio(texto, campo);
        int numero;
        try {
            numero = Integer.parseInt(valor);
        } catch (NumberFormatException e) {
            throw new ValidacionException("El campo " + campo + " debe ser un número entero.");
        }
        return validarRango(numero, campo, minimo, maximo);
    }

    public static int validarRango(int numero, String campo, int minimo, int maximo) throws ValidacionException {
        if (numero < minimo || numero > maximo) {
            throw new ValidacionException("El campo " + campo + " debe estar entre " + minimo + " y " + maximo + ".");
        }
        return numero;
    }

    public static String validarFormato(String texto, String formato, String campo, String ejemplo) throws ValidacionException {
        String valor = validarObligatorio(texto, campo);
        if (!valor.matches(formato)) {
            throw new ValidacionException("El campo " + campo + " no tiene un formato válido. Ejemplo: " + ejemplo + ".");
        }
        return valor;
    }

    public static String validarLargo(String texto, String campo, int largoMaximo) throws ValidacionException {
        String valor = validarObligatorio(texto, campo);
        if (valor.length() > largoMaximo) {
            throw new ValidacionException("El campo " + campo + " admite como máximo " + largoMaximo + " caracteres.");
        }
        return valor;
    }

    public static String validarOpcion(String valor, String[] opciones, String campo) throws ValidacionException {
        if (valor != null) {
            for (String opcion : opciones) {
                if (opcion.equals(valor)) {
                    return valor;
                }
            }
        }
        throw new ValidacionException("Selecciona una opción en el campo " + campo + ".");
    }

    public static String validarCodigo(String texto, String prefijo) throws ValidacionException {
        String valor = validarObligatorio(texto, "Código").toUpperCase();
        if (!valor.matches(prefijo + FORMATO_NUMERO_CODIGO)) {
            throw new ValidacionException("El código de este tipo debe tener el formato " + prefijo + "-0001 (prefijo " + prefijo + ", guion y cuatro dígitos).");
        }
        return valor;
    }
}
