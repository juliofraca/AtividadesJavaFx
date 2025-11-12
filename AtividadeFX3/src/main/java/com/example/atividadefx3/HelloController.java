package com.example.atividadefx3;

import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class HelloController {

    @FXML
    public Label anlMaiorDeIdade;
    @FXML
    private Label welcomeText;

    @FXML
    public TextField txtNome;

    @FXML
    public TextField txtIdade;

    @FXML
    public TextField txtSexo;

    @FXML
    public CheckBox ckbSim;

    @FXML
    public CheckBox ckbNao;

    @FXML
    public Label anlNome;

    @FXML
    public Label anlIdade;
    @FXML
    public Label anlSexo;
    @FXML
    public Label anlEsporte;


    @FXML
    protected void analisar() {
        String nome = txtNome.getText();
        String idadeDigitada = txtIdade.getText();
        String sexo = txtSexo.getText();
        int idade = Integer.parseInt(idadeDigitada);

        boolean sim = ckbSim.isSelected();
        boolean nao = ckbNao.isSelected();

        if(sim && nao){
            System.out.println("Escolha apenas uma opção");
            return;
        }

        String resposta;
        if(ckbSim.isSelected()){
            resposta = "Gosta de Esporte";
        }else if(ckbNao.isSelected()){
            resposta = "Nao gosta de praticar Esporte";
        }else{
            resposta = "Não informado";
        }


        if(idade >= 18){
             anlMaiorDeIdade.setText("Maior Idade");
        }else{
            anlMaiorDeIdade.setText("Menor Idade");
        }



        anlNome.setText(nome);
        anlIdade.setText(idadeDigitada);
        anlSexo.setText(sexo);
        anlEsporte.setText(resposta);




    }
}
