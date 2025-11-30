package com.briansystems.torreshanoi.funciones;

import javafx.scene.control.TextArea;

public class Funciones {


    public void Hanoi(int n, String origen, String destino, String auxiliar, TextArea salida) {
        if (n == 1) {
            salida.appendText("Mover disco 1 de " + origen + " a " + destino + "\n");
        } else {
            Hanoi(n - 1, origen, auxiliar, destino, salida);
            salida.appendText("Mover disco " + n + " de " + origen + " a " + destino + "\n");
            Hanoi(n - 1, auxiliar, destino, origen, salida);
        }
    }
}
