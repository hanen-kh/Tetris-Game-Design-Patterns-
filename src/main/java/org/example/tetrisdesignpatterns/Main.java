package org.example.tetrisdesignpatterns;

import javafx.application.Application;
import javafx.scene.Scene;

import javafx.stage.Stage;
import org.example.tetrisdesignpatterns.Game.GameManager;

import static javafx.application.Application.launch;

public class Main extends Application {
    @Override
    public void start(Stage primaryStage) {
        GameManager gameManager = GameManager.getInstance();
        Scene gameScene = gameManager.initializeGame();


        primaryStage.setScene(gameScene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
