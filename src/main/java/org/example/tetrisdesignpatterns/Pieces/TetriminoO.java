package org.example.tetrisdesignpatterns.Pieces;

public class TetriminoO extends Tetrimino {
    public TetriminoO() {
        shape = new int[][] {
                {1, 1},
                {1, 1}
        };
    }

    @Override
    public void rotate() {
        // O piece does not rotate
    }
}
