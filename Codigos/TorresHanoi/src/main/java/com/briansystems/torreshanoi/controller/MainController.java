package com.briansystems.torreshanoi.controller;

import com.briansystems.torreshanoi.funciones.Funciones;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class MainController {

    @FXML
    private TextField txtDiscos;

    @FXML
    private TextArea txtResultado;

    @FXML
    public void OnResultado(ActionEvent actionEvent) {
        try {
            int discos = Integer.parseInt(txtDiscos.getText());

            Funciones funciones = new Funciones();
            txtResultado.clear();
            funciones.Hanoi(discos, "A", "C", "B", txtResultado);

        } catch (NumberFormatException e) {
            txtResultado.setText("Por favor ingresa un número válido");
        }
    }
}
