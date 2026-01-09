package org.example.tetrisdesignpatterns.Pieces;

public class TetriminoI extends Tetrimino {
    public TetriminoI() {
        shape = new int[][] {
                {1, 1, 1, 1}
        };
    }

    @Override
    public void rotate() {
        int rows = shape.length;
        int cols = shape[0].length;

        if (rows == 1) {
            // If the piece is horizontal (1x4), rotate to vertical (4x1)
            shape = new int[][] {
                    {1},
                    {1},
                    {1},
                    {1}
            };
        } else {
            // If the piece is vertical (4x1), rotate to horizontal (1x4)
            shape = new int[][] {
                    {1, 1, 1, 1}
            };
        }
    }
}
