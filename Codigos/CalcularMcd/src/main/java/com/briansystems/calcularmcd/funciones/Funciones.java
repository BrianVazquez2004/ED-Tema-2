package com.briansystems.calcularmcd.funciones;

public class Funciones {


    public int MCD(int a, int b) {
        if (b == 0) {
            return Math.abs(a); // Retorna valor absoluto para asegurar positivo
        } else {
            return MCD(b, a % b);
        }
    }
}
