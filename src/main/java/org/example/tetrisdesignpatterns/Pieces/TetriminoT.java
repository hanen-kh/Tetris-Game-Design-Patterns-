package org.example.tetrisdesignpatterns.Pieces;

public class TetriminoT extends Tetrimino {
    public TetriminoT() {
        shape = new int[][] {
                {0, 1, 0},
                {1, 1, 1}
        };
    }

    @Override
    public void rotate() {
        int rows = shape.length;
        int cols = shape[0].length;
        int[][] rotatedShape = new int[cols][rows]; // Nouvelle forme de la pièce après rotation

        // Rotation de la matrice à 90° dans le sens des aiguilles d'une montre
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                rotatedShape[j][rows - 1 - i] = shape[i][j];
            }
        }

        shape = rotatedShape; // Mettre à jour la forme de la pièce avec la forme rotée
    }
}