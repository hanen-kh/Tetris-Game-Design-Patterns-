package org.example.tetrisdesignpatterns.Strategy;

import org.example.tetrisdesignpatterns.Pieces.Tetrimino;

public interface MoveStrategy {
    void move(Tetrimino piece, int[][] board);
}
