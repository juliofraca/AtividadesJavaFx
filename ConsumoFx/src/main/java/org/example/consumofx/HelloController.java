package org.example.consumofx;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class HelloController {
    @FXML
    public TextField txtNome;
   @FXML
    public TextField txtKwh;
    @FXML
    public ComboBox<String> cbxResidencia;
   @FXML
    public Label lblResultado;
    @FXML
    private Label welcomeText;


@FXML
public void initialize(){
    cbxResidencia.getItems().addAll(
            "Residencial",
            "Comercial",
            "Industrial"
    );

}




    @FXML
    protected void calcularConsumo() {

        String nome = txtNome.getText();

        double kwh = Double.parseDouble(txtKwh.getText());

        String tipoResidencia = cbxResidencia.getValue();


        switch (tipoResidencia) {
            case "Residencial" -> kwh *= 0.60;
            case "Comercial" -> kwh *= 0.48;
            case "Industrial" -> kwh *= 0.75;
            default -> System.out.println("Tipo de residencia não informado");
        }

      lblResultado.setText("Cliente: "+nome+"  "+" Tipo: "+tipoResidencia+"  "+" Valor: "+kwh);

    }
}
