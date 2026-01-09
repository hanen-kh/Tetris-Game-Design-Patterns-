package org.example.tetrisdesignpatterns.Pieces;

public class TetriminoFactory {
    public static Tetrimino createTetrimino(String type) {
        return switch (type) {
            case "I" -> new TetriminoI();
            case "O" -> new TetriminoO();
            case "T" -> new TetriminoT();
            default -> throw new IllegalArgumentException("Invalid Tetrimino type");
        };
    }
}
