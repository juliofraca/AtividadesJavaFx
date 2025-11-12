package com.example.atividadefx4;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class HelloController {
    @FXML
    private Label welcomeText;

    @FXML
    public TextField txtNome;

    @FXML
    public Label lblResultado;
    @FXML
    public TextField primeiroNumero;

    @FXML
    public TextField segundoNumero;

    @FXML
    public TextField terceiroNumero;

    @FXML
    public TextField quartoNumero;


    @FXML
    protected void calcularMedia() {
        String num1 = primeiroNumero.getText();
        String num2 = segundoNumero.getText();
        String num3 = terceiroNumero.getText();
        String num4 = quartoNumero.getText();
        String nome = txtNome.getText();

        double nota1 = Double.parseDouble(num1);
        double nota2 = Double.parseDouble(num2);
        double nota3 = Double.parseDouble(num3);
        double nota4 = Double.parseDouble(num4);

       double media = (nota1 + nota2 + nota3 + nota4) / 4;

       String resultado;
       if(media >= 7) {
            resultado = "Aprovado";
       }else if(media >= 4) {
           resultado = "Recuperação";
       }else{
           resultado = "Reprovado";
       }


        lblResultado.setText(nome +" - "+"Media: "+media+" - "+resultado);

    }
}
