package com.yazidsystems.sumadedigitos.controller;

import com.yazidsystems.sumadedigitos.funciones.SumaDigitos;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class MainController {

    @FXML
    private Label lblResultado;

    @FXML
    private TextField txtNumero;

    @FXML
    void OnSumar(ActionEvent event) {
        SumaDigitos suma1 = new SumaDigitos();
        suma1.sumaDigitos(Integer.parseInt(txtNumero.getText()));
        lblResultado.setText(String.valueOf(suma1.sumaDigitos(Integer.parseInt(txtNumero.getText()))));

    }

}
