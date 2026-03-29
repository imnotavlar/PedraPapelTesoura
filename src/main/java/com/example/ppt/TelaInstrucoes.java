package com.example.ppt;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;

public class TelaInstrucoes {

    public void mostrar(Stage stage) {
        Label titulo = new Label("Instruções");
        titulo.setStyle("-fx-font-size: 36px; -fx-font-weight: bold; -fx-text-fill: white;");

        Label texto = new Label(
                "REGRAS DO JOGO\n\n" +
                        "Pedra vence a Tesoura\n" +
                        "Tesoura vence o Papel\n" +
                        "Papel vence a Pedra\n\n" +
                        "SISTEMA DE VIDAS\n\n" +
                        "- Você e o computador começam com 3 vidas\n" +
                        "- A cada rodada perdida, perde-se 1 vida\n" +
                        "- Quem perder todas as vidas primeiro, perde o jogo"
        );

        texto.setStyle(
                "-fx-font-size: 20px; " + "-fx-text-fill: #d1d5db;"
        );
        texto.setWrapText(true);
        texto.setTextAlignment(TextAlignment.CENTER);
        texto.setAlignment(Pos.CENTER);
        texto.setMaxWidth(Double.MAX_VALUE);

        // botao para voltar pra tela inicial

        Button btnVoltar = new Button("Voltar");
        btnVoltar.setStyle(
                "-fx-background-color: #3b82f6; " +
                        "-fx-text-fill: white; " +
                        "-fx-font-size: 16px; " +
                        "-fx-background-radius: 12px; " +
                        "-fx-padding: 12px 30px;"
        );

        btnVoltar.setPrefWidth(200);

        btnVoltar.setOnAction(e -> {
            TelaInicial telaInicial = new TelaInicial();
            telaInicial.start(stage);
        });

        VBox layout = new VBox(25);
        layout.setAlignment(Pos.CENTER);
        layout.setStyle("" +
                "-fx-background-color: linear-gradient(to bottom, #0f172a, #1e293b); -fx-padding: 40;"
        );

        layout.getChildren().addAll(titulo, texto, btnVoltar);

        Scene scene = new Scene(layout, 1280, 720);

        stage.setTitle("Instruções - Pedra, Papel e Tesoura");
        stage.setScene(scene);
        stage.show();
    }
}