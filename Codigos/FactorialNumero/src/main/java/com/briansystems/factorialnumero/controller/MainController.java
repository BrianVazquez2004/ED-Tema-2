package com.briansystems.factorialnumero.controller;

import com.briansystems.factorialnumero.funciones.Funciones;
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
    public void OnResultado(ActionEvent actionEvent) {
        try {
            // Obtener número del TextField
            int numero = Integer.parseInt(txtNumero.getText());

            // Crear objeto de la clase Funciones
            Funciones funciones = new Funciones();

            // Llamar método factorial
            int resultado = funciones.Factorial(numero);

            // Validar si era negativo
            if (resultado == -1) {
                lblResultado.setText("️ No existe factorial para números negativos");
            } else {
                lblResultado.setText("El factorial de " + numero + " es: " + resultado);
            }

        } catch (NumberFormatException e) {
            lblResultado.setText("️ Ingresa un número válido");
        }
    }
}
