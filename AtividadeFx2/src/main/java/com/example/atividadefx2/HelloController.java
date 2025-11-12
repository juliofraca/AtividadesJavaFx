package com.example.atividadefx2;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class HelloController {
    @FXML
    private Label welcomeText;

    @FXML
    private TextField numeroDigitado;

    @FXML
    private Label resultadoFinal;


    @FXML
    protected void onConverterF() {
        String numero = numeroDigitado.getText();
       double num = Double.parseDouble(numero);
       double resultadoF = (num*1.8)+32;
       resultadoFinal.setText("O Resultado em Fahrenheit é "+resultadoF);
    }

   @FXML
    protected void onConverterC() {
    String numero = numeroDigitado.getText();
    double num = Double.parseDouble(numero);
    double resultadoCelcius = (num - 32)/1.8;
     resultadoFinal.setText("O Resultado em Graus Celsius é "+resultadoCelcius);
    }






}
