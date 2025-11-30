package com.briansystems.cuentaregresiva.funciones;

public class Funciones {

    public String cuentaRegresiva(int n) {

        if (n < 0) {
            return "⚠️ No se aceptan números negativos";
        }

        StringBuilder resultado = new StringBuilder();
        for (int i = n; i >= 0; i--) {
            resultado.append(i).append(" ");
        }

        return resultado.toString();
    }
}
