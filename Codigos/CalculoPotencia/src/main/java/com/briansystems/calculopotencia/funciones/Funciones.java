package com.briansystems.calculopotencia.funciones;

public class Funciones {

    // Método recursivo para calcular potencia
    public long Potencia(int base, int exponente) {
        if (exponente < 0) {
            throw new IllegalArgumentException("El exponente no puede ser negativo");
        }
        if (exponente == 0) {
            return 1;
        } else {
            return base * Potencia(base, exponente - 1);
        }
    }
}
