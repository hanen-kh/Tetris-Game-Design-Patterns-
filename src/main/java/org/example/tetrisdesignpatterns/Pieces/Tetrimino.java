package org.example.tetrisdesignpatterns.Pieces;

public abstract class Tetrimino {
    protected int[][] shape;

    public int[][] getShape() {
        return shape;
    }

    public abstract void rotate();
}
