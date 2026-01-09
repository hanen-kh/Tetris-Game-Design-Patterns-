package org.example.tetrisdesignpatterns.Game;

import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class GameManager {private static GameManager instance;
    private final int BOARD_WIDTH = 10;
    private final int BOARD_HEIGHT = 20;
    private Pane gamePane;

    private GameManager() {
    }

    public static GameManager getInstance() {
        if (instance == null) {
            instance = new GameManager();
        }
        return instance;
    }

    public Scene initializeGame() {
        gamePane = new Pane();
        gamePane.setPrefSize(BOARD_WIDTH * 30, BOARD_HEIGHT * 30);

        drawBoard();

        return new Scene(gamePane);
    }

    private void drawBoard() {
        for (int x = 0; x < BOARD_WIDTH; x++) {
            for (int y = 0; y < BOARD_HEIGHT; y++) {
                Rectangle cell = new Rectangle(30, 30);
                cell.setFill(Color.LIGHTGRAY);
                cell.setStroke(Color.DARKGRAY);
                cell.setX(x * 30);
                cell.setY(y * 30);
                gamePane.getChildren().add(cell);
            }
        }
    }
}
