package com.example.jogoadivinharfx;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import java.util.Random;

public class HelloController {
    @FXML
    public Label lblResposta;
   @FXML
    public TextField txtNumero;
   @FXML
   public Button bntVerificar;
    @FXML
    private Label welcomeText;

    public int numeroSorteado;


Random random = new Random();

public void initialize(){
    sortearNumero();
}



public void verificarPapite(ActionEvent actionEvent) {



    int numeroDigitado = Integer.parseInt(txtNumero.getText());
    if (numeroDigitado > 0 && numeroDigitado <=10) {

        if(numeroSorteado == numeroDigitado) {
            lblResposta.setText("Acertou!!");
        }else{
            lblResposta.setText("Errou!!");
        }

    } else{
        lblResposta.setText("Numero invalido!");
    }

    bntVerificar.setDisable(true);
    }

        public void jogarNovamente(ActionEvent actionEvent) {
            txtNumero.clear();
            lblResposta.setText("");
            sortearNumero();
            bntVerificar.setDisable(false);

}
    private void sortearNumero(){
         numeroSorteado = random.nextInt(10)+1;

    }

}
