package org.example.tetrisdesignpatterns.Command;

import org.example.tetrisdesignpatterns.Pieces.Tetrimino;

public class MoveLeftCommand implements Command {
    private final Tetrimino piece;
    private final int[][] board;

    public MoveLeftCommand(Tetrimino piece, int[][] board) {
        this.piece = piece;
        this.board = board;
    }

    @Override
    public void execute() {
        int[][] shape = piece.getShape();
        int rows = shape.length;
        int cols = shape[0].length;

        // Vérifier si le déplacement est possible
        for (int i = 0; i < board.length - rows + 1; i++) {
            for (int j = 0; j < board[0].length - cols; j++) {
                if (canMoveLeft(piece, board, i, j)) {
                    movePieceLeft(piece, board, i, j);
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
                    int newCol = col + j - 1; // Déplacement d'une colonne à gauche
                    if (newCol < 0 || board[row + i][newCol] != 0) {
                        return false; // Bloqué ou hors limites
                    }
                }
            }
        }
        return true;
    }

    private void movePieceLeft(Tetrimino piece, int[][] board, int newRow, int newCol) {
        // Effacer l'ancienne position
        clearPieceFromBoard(piece, board);

        // Placer la pièce à la nouvelle position
        int[][] shape = piece.getShape();
        for (int i = 0; i < shape.length; i++) {
            for (int j = 0; j < shape[i].length; j++) {
                if (shape[i][j] == 1) {
                    board[newRow + i][newCol + j - 1] = 1;
                }
            }
        }
    }

    private void clearPieceFromBoard(Tetrimino piece, int[][] board) {
        int[][] shape = piece.getShape();
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if (board[i][j] == 1) {
                    board[i][j] = 0;
                }
            }
        }
    }
}
