package com.example.semafarofx;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import javafx.scene.shape.Circle;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;


public class HelloController {
    @FXML
    public Circle circuloVerde;
    @FXML
    public Circle circuloAmarelo;
    @FXML
    public Circle circuloVermelho;
    @FXML
    private Label welcomeText;

    public Timeline timeline;
    @FXML



    protected void onHelloButtonClick() {


         timeline = new Timeline(
                new KeyFrame(Duration.seconds(0), e -> {
                    circuloVermelho.setFill(Color.GRAY);
                    circuloAmarelo.setFill(Color.GRAY);
                    circuloVerde.setFill(Color.LIME);
                }),
                new KeyFrame(Duration.seconds(2), e -> {
                    circuloVermelho.setFill(Color.GRAY);
                    circuloAmarelo.setFill(Color.YELLOW);
                    circuloVerde.setFill(Color.GRAY);
                }),
                new KeyFrame(Duration.seconds(4), e -> {
                    circuloVermelho.setFill(Color.RED);
                    circuloAmarelo.setFill(Color.GRAY);
                    circuloVerde.setFill(Color.GRAY);
                }),
               new KeyFrame(Duration.seconds(6))

        );

        //define quantidade de vezes que vai rodar o semaforo
         timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();




    }
    @FXML
    protected void onCloseButtonClick() {
        if (timeline != null) {
            timeline.stop();
            //limpa a variavel, se nao voltava a acender kkkk
            timeline = null;
        }
        circuloVermelho.setFill(Color.GRAY);
        circuloAmarelo.setFill(Color.GRAY);
        circuloVerde.setFill(Color.GRAY);

        System.out.println("Semáforo parado");
    }



}





