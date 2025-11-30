package com.briansystems.calcularmcd.controller;

import com.briansystems.calcularmcd.funciones.Funciones;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class MainController {

    @FXML
    private TextField txtNumero1;

    @FXML
    private TextField txtNumero2;

    @FXML
    private Label lblResultado;

    @FXML
    public void OnResultado(ActionEvent actionEvent) {
        try {
            int numero1 = Integer.parseInt(txtNumero1.getText());
            int numero2 = Integer.parseInt(txtNumero2.getText());

            Funciones funciones = new Funciones();
            int resultado = funciones.MCD(numero1, numero2);

            lblResultado.setText("MCD(" + numero1 + ", " + numero2 + ") = " + resultado);

        } catch (NumberFormatException e) {
            lblResultado.setText("Por favor ingresa números válidos");
        }
    }
}
