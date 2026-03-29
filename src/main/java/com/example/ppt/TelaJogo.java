package com.example.ppt;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.util.Random;

public class TelaJogo {

    private int vidaJogador = 3;
    private int vidaComputador = 3;
    private boolean jogoAcabou = false;

    public void mostrar(Stage stage) {

        Label titulo = new Label("Pedra, Papel e Tesoura");
        titulo.setStyle("-fx-font-size: 32px; -fx-text-fill: white; -fx-font-weight: bold;");

        Label placar = new Label("Você: 3   |   Computador: 3");
        placar.setStyle("-fx-font-size: 18px; -fx-text-fill: #d1d5db;");

        Label resultado = new Label("Faça sua escolha!");
        resultado.setStyle("-fx-font-size: 20px; -fx-text-fill: white;");

        // Botões estilizados
        String estiloBotao =
                "-fx-font-size: 16px;" +
                        "-fx-background-radius: 12px;" +
                        "-fx-padding: 12px 20px;" +
                        "-fx-text-fill: white;" +
                        "-fx-cursor: hand;";

        Button btnPedra = new Button("Pedra");
        btnPedra.setStyle(estiloBotao + "-fx-background-color: #64748b;");
        btnPedra.setPrefWidth(160);

        Button btnPapel = new Button("Papel");
        btnPapel.setStyle(estiloBotao + "-fx-background-color: #3b82f6;");
        btnPapel.setPrefWidth(160);

        Button btnTesoura = new Button("Tesoura");
        btnTesoura.setStyle(estiloBotao + "-fx-background-color: #f59e0b;");
        btnTesoura.setPrefWidth(160);

        Random random = new Random();

        btnPedra.setOnAction(e -> jogar("Pedra", resultado, placar, random, btnPedra, btnPapel, btnTesoura));
        btnPapel.setOnAction(e -> jogar("Papel", resultado, placar, random, btnPedra, btnPapel, btnTesoura));
        btnTesoura.setOnAction(e -> jogar("Tesoura", resultado, placar, random, btnPedra, btnPapel, btnTesoura));

        HBox opcoes = new HBox(20, btnPedra, btnPapel, btnTesoura);
        opcoes.setAlignment(Pos.CENTER);

        Button btnVoltar = new Button("Voltar");
        btnVoltar.setStyle(
                "-fx-background-color: #ef4444;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 16px;" +
                        "-fx-background-radius: 12px;" +
                        "-fx-padding: 10px 25px;" +
                        "-fx-cursor: hand;"
        );
        btnVoltar.setPrefWidth(200);

        btnVoltar.setOnAction(e -> {
            TelaInicial telaInicial = new TelaInicial();
            telaInicial.start(stage);
        });

        VBox centro = new VBox(20, titulo, placar, resultado, opcoes, btnVoltar);
        centro.setAlignment(Pos.CENTER);

        BorderPane layout = new BorderPane();
        layout.setStyle("-fx-background-color: linear-gradient(to bottom, #0f172a, #1e293b);");
        layout.setCenter(centro);

        Scene scene = new Scene(layout, 1280, 720);

        stage.setScene(scene);
        stage.setTitle("Jogo");
        stage.show();
    }

    private void jogar(String escolhaJogador, Label resultado, Label placar, Random random,
                       Button btnPedra, Button btnPapel, Button btnTesoura) {

        if (jogoAcabou) return;

        String[] opcoes = {"Pedra", "Papel", "Tesoura"};
        String escolhaPC = opcoes[random.nextInt(3)];

        if (escolhaJogador.equals(escolhaPC)) {
            resultado.setText("Empate! Ambos escolheram " + escolhaJogador);
        } else if (
                (escolhaJogador.equals("Pedra") && escolhaPC.equals("Tesoura")) ||
                        (escolhaJogador.equals("Papel") && escolhaPC.equals("Pedra")) ||
                        (escolhaJogador.equals("Tesoura") && escolhaPC.equals("Papel"))
        ) {
            vidaComputador--;
            resultado.setText("Você venceu! PC escolheu " + escolhaPC);
        } else {
            vidaJogador--;
            resultado.setText("Você perdeu! PC escolheu " + escolhaPC);
        }

        placar.setText("Você: " + vidaJogador + "   |   Computador: " + vidaComputador);

        if (vidaJogador == 0) {
            resultado.setText("Você perdeu o jogo!");
            jogoAcabou = true;
            desativarBotoes(btnPedra, btnPapel, btnTesoura);
        } else if (vidaComputador == 0) {
            resultado.setText("Você ganhou o jogo!");
            jogoAcabou = true;
            desativarBotoes(btnPedra, btnPapel, btnTesoura);
        }
    }

    private void desativarBotoes(Button... botoes) {
        for (Button b : botoes) {
            b.setDisable(true);
        }
    }
}