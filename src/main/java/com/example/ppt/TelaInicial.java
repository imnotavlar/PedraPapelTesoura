package com.example.ppt;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import static java.lang.Long.MAX_VALUE;

public class TelaInicial extends Application {

    @Override
    public void start(Stage stage) {

        Label titulo = new Label("Pedra, Papel e Tesoura"); // titulo
        titulo.setStyle("-fx-font-size: 48px; -fx-font-weight: bold; -fx-text-fill: white;");

        Label subtitulo = new Label("Escolha sua opção e tente vencer!"); // subtitulo
        subtitulo.setStyle("-fx-font-size: 24px; -fx-text-fill: #d1d5db;");

        Button btnJogar = new Button("Jogar"); // botao jogar
        btnJogar.setStyle("-fx-background-color: #22c55e; -fx-text-fill: black; -fx-font-size: 16px; -fx-background-radius: 12px; -fx-padding: 12px 30px;");
        btnJogar.setPrefWidth(200);

        Button btnInstrucoes = new Button("Instruções"); // botao instrucoes
        btnInstrucoes.setStyle("-fx-background-color: #ffed29; -fx-text-fill: black; -fx-font-size: 16px; -fx-background-radius: 12px; -fx-padding: 12px 30px;");
        btnInstrucoes.setPrefWidth(200);

        Button btnSair = new Button("Sair"); // botao sair
        btnSair.setStyle("-fx-background-color: #ef4444; -fx-text-fill: black; -fx-font-size: 16px; -fx-background-radius: 12px; -fx-padding: 12px 30px;");
        btnSair.setPrefWidth(200);

        // açao de cada botao

        btnJogar.setOnAction(e -> {
            TelaJogo telaJogo = new TelaJogo();
            telaJogo.mostrar(stage);
        });

        btnInstrucoes.setOnAction(e -> {
            TelaInstrucoes telaInstrucoes = new TelaInstrucoes();
            telaInstrucoes.mostrar(stage);
        });

        btnSair.setOnAction(e -> stage.close());


        VBox layout = new VBox(18);
        layout.setAlignment(Pos.CENTER);
        layout.setStyle(
                "-fx-background-color: linear-gradient(to bottom, #0f172a, #1e293b);"
        );

        layout.setPrefSize(Double.MAX_VALUE, Double.MAX_VALUE);

        layout.getChildren().addAll(titulo, subtitulo, btnJogar, btnInstrucoes, btnSair); // ordem do layout da tela

        Scene scene = new Scene(layout, 1280, 720);

        stage.setTitle("Pedra, Papel e Tesoura");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}