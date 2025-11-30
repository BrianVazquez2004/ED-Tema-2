package com.briansystems.calculopotencia.controller;

import com.briansystems.calculopotencia.funciones.Funciones;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class MainController {

    @FXML
    private TextField txtBase;

    @FXML
    private TextField txtExponente;

    @FXML
    private Label lblResultado;

    @FXML
    public void OnResultado(ActionEvent actionEvent) {
        try {
            int base = Integer.parseInt(txtBase.getText());
            int exponente = Integer.parseInt(txtExponente.getText());

            Funciones funciones = new Funciones();
            long resultado = funciones.Potencia(base, exponente);

            lblResultado.setText(base + " ^ " + exponente + " = " + resultado);

        } catch (NumberFormatException e) {
            lblResultado.setText("Por favor ingresa números válidos");
        }
    }
}
