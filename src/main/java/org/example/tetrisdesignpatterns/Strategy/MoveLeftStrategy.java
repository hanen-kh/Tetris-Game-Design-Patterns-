package org.example.tetrisdesignpatterns.Strategy;

import org.example.tetrisdesignpatterns.Pieces.Tetrimino;

public class MoveLeftStrategy implements MoveStrategy {
    @Override
    public void move(Tetrimino piece, int[][] board) {
        int[][] shape = piece.getShape();
        int rows = shape.length;
        int cols = shape[0].length;

        // Find the current position of the Tetrimino
        for (int i = 0; i < board.length - rows + 1; i++) {
            for (int j = 0; j < board[0].length - cols; j++) {
                if (canMoveLeft(piece, board, i, j)) {
                    movePiece(piece, board, i, j - 1); // Move left (decrease column index)
                    return;
                }
            }
        }
    }

    private boolean canMoveLeft(Tetrimino piece, int[][] board, int row, int col) {
        int[][] shape = piece.getShape();
        for (int i = 0; i < shape.length; i++) {
            for (int j = 0; j < shape[i].length; j++) {
                if (shape[i][j] == 1) {
                    int newCol = col + j - 1; // Moving one column to the left
                    if (newCol < 0 || board[row + i][newCol] != 0) {
                        return false; // Blocked or out of bounds
                    }
                }
            }
        }
        return true;
    }

    private void movePiece(Tetrimino piece, int[][] board, int newRow, int newCol) {
        // Clear old position
        clearPieceFromBoard(piece, board);

        // Place at the new position
        int[][] shape = piece.getShape();
        for (int i = 0; i < shape.length; i++) {
            for (int j = 0; j < shape[i].length; j++) {
                if (shape[i][j] == 1) {
                    board[newRow + i][newCol + j] = 1;
                }
            }
        }
    }

    private void clearPieceFromBoard(Tetrimino piece, int[][] board) {
        int[][] shape = piece.getShape();
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                // Clear blocks corresponding to the piece
                if (board[i][j] == 1) {
                    board[i][j] = 0;
                }
            }
        }
    }
}
