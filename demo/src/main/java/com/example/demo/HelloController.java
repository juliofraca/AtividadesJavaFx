package com.example.demo;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class HelloController {
    @FXML
    private Label welcomeText;
   @FXML
   private TextField primeiroNumero;
    @FXML

    private TextField segundoNumero;

    @FXML
    private TextField operacaoEscolhida;
    @FXML
    private Label resultadoFinal;

    @FXML
    protected void onHelloButtonClick() {
        String escolha1 = primeiroNumero.getText();
        String escolha2 = segundoNumero.getText();
        char caracter = operacaoEscolhida.getText().charAt(0);;

        int primeiroNum = Integer.parseInt(escolha1);
        int segundoNum = Integer.parseInt(escolha2);

        int resultado = 0;
        switch(caracter) {
            case '+':
                resultado = primeiroNum + segundoNum;

       break;
            case '-':
                resultado = primeiroNum - segundoNum;

        break;
            case '*':
                resultado = primeiroNum * segundoNum;

        break;
        case '/':
            if(primeiroNum == 0 || segundoNum == 0){
                System.out.println("Não e Possivel dividir por 0");

            }else{
                resultado = primeiroNum / segundoNum;
            }


        }

        resultadoFinal.setText(resultado + "");
    }
}
