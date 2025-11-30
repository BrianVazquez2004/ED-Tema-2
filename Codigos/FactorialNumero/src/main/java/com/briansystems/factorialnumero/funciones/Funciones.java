package com.briansystems.factorialnumero.funciones;

public class Funciones {
    public int Factorial(int n) {
        if (n < 0) {
            return -1; // Número negativo no tiene factorial
        }
        int factorial = 1;
        for (int i = 2; i <= n; i++) {
            factorial *= i;
        }
        return factorial;
    }
}
