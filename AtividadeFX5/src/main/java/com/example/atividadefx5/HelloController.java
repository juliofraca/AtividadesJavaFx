package com.example.atividadefx5;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.net.URL;
import java.util.ResourceBundle;

public class HelloController {

    @FXML
    private Label welcomeText;

    @FXML
    public ComboBox<String> comboBox;

    @FXML
    public TextField txtNome;

    @FXML
    public TextField txtIdade;

    @FXML
    public TableView<aluno> tblAlunos;

    @FXML
    public TableColumn<aluno, String> tabelaCurso;
    @FXML
    public TableColumn<aluno, String> tabelaNome;
    @FXML
    public TableColumn<aluno, String> tabelaIdade;

    private ObservableList<aluno> listaAlunos = FXCollections.observableArrayList();

    @FXML
    public void initialize(){
        comboBox.getItems().addAll("ADS", "Farmácia","Direito");
        tabelaNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        tabelaIdade.setCellValueFactory(new PropertyValueFactory<>("idade"));
        tabelaCurso.setCellValueFactory(new PropertyValueFactory<>("curso"));



    }
    public class aluno{
     String nome;
     String idade;
     String curso;

     public aluno(String nome, String idade, String curso){
         //this e usado como padrão e como se String nome recebesse nome é usado para n ficar confuso
         this.nome = nome;
         this.idade = idade;
         this.curso = curso;

     }
        public String getNome() { return nome; }
        public String getIdade() { return idade; }
        public String getCurso() { return curso; }
    }



    @FXML
    protected void cadastrarAluno() {

      aluno alunoCadastrado = new aluno(
              txtNome.getText(),
              txtIdade.getText(),
              comboBox.getValue()
      );

     listaAlunos.add(alunoCadastrado);
    tblAlunos.setItems(listaAlunos);
    }

    public void btnDelete() {
        if(tblAlunos.getSelectionModel().getSelectedIndex() != -1){
            listaAlunos.remove(tblAlunos.getSelectionModel().getSelectedIndex());
        }else{
            System.out.println("Não tem alunos cadastrados");
        }


    }

}
