package com.example.atividadefx6;

import javafx.fxml.FXML;
import javafx.scene.control.*;

public class HelloController {
    @FXML
    public ComboBox<String> cbxPao;

    @FXML
    public TextField txtNome;
    @FXML
    public Label lblNomePedido;
   @FXML
    public Label lblPao;
   @FXML
    public CheckBox ckbMolho;
   @FXML
    public CheckBox ckbBacon;
   @FXML
    public CheckBox cknSalada;
   @FXML
   public CheckBox ckbQueijo;
    @FXML
   public Label lblSalada;
   @FXML
    public Label lblMolho;
   @FXML
    public Label lblBacon;
   @FXML
   public Label lblQueijo;
    @FXML
   public Label lblCarne;
   @FXML
    public RadioButton rdbSoja;
   @FXML
    public RadioButton rdbFrango;
    @FXML
   public RadioButton rdbBovina;
    @FXML
    private Label welcomeText;

   @FXML
   public void initialize(){
       cbxPao.getItems().addAll("Pão Francês", "Pão integral", "Pão Australiano");

   }


    @FXML
    protected void realizarPedido() {
        String nome = txtNome.getText();
        lblNomePedido.setText(nome);

        lblPao.setText(cbxPao.getValue());

       Label [] nomesIgredientes = {lblQueijo, lblMolho, lblBacon,lblSalada};

               boolean[] opcoes = new boolean[4];
               opcoes[0] = ckbQueijo.isSelected();
               opcoes[1] = ckbMolho.isSelected();
               opcoes[2] = ckbBacon.isSelected();
               opcoes[3] = cknSalada.isSelected();

               for(int i=0; i<opcoes.length; i++){
                   nomesIgredientes[i].setText("Sim");
                   if(opcoes[i]){
                   }else{
                       nomesIgredientes[i].setText("Não");

                   }

      boolean[] carneEscolhidda =  new boolean[3];
           carneEscolhidda[0]= rdbBovina.isSelected();
           carneEscolhidda[1] = rdbFrango.isSelected();
           carneEscolhidda[2] = rdbSoja.isSelected();

         RadioButton[] carne = {rdbBovina,rdbFrango,rdbSoja};


           for (int j = 0; j< carneEscolhidda.length; j++){
             if(carneEscolhidda[j]){
                 lblCarne.setText(carne[j].getText());
                 break;
             }

         }


       }








    }
}
