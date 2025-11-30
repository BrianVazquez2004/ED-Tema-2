package com.briansystems.cuentaregresiva.controller;

import com.briansystems.cuentaregresiva.funciones.Funciones;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class MainController {

    @FXML
    private TextField txtNumero;

    @FXML
    private Label lblResultado;

    @FXML
    public void OnIniciar(ActionEvent event) {
        try {
            int numero = Integer.parseInt(txtNumero.getText());

            Funciones funciones = new Funciones();
            String resultado = funciones.cuentaRegresiva(numero);

            lblResultado.setText(resultado);

        } catch (NumberFormatException e) {
            lblResultado.setText("⚠️ Ingresa un número válido");
        }
    }
}
