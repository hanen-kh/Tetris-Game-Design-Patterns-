package org.example.tetrisdesignpatterns.Command;

import org.example.tetrisdesignpatterns.Pieces.Tetrimino;

public class MoveRightCommand implements Command {
    private final Tetrimino piece;
    private final int[][] board;

    // Constructeur
    public MoveRightCommand(Tetrimino piece, int[][] board) {
        this.piece = piece;
        this.board = board;
    }

    @Override
    public void execute() {
        // Logique pour déplacer la pièce à droite
        moveRight(piece, board);
    }

    // Méthode pour déplacer la pièce à droite
    private void moveRight(Tetrimino piece, int[][] board) {
        int[][] shape = piece.getShape();
        int rows = shape.length;
        int cols = shape[0].length;

        // Trouver la position actuelle de la pièce
        for (int i = 0; i < board.length - rows + 1; i++) {
            for (int j = 0; j < board[0].length - cols; j++) {
                if (canMoveRight(piece, board, i, j)) {
                    movePiece(piece, board, i, j + 1); // Déplacer la pièce à droite
                    return;
                }
            }
        }
    }

    // Vérifier si la pièce peut se déplacer à droite sans entrer en collision ou sortir du plateau
    private boolean canMoveRight(Tetrimino piece, int[][] board, int row, int col) {
        int[][] shape = piece.getShape();
        for (int i = 0; i < shape.length; i++) {
            for (int j = 0; j < shape[i].length; j++) {
                if (shape[i][j] == 1) {
                    int newCol = col + j + 1; // Déplacer une colonne à droite
                    if (newCol >= board[0].length || board[row + i][newCol] != 0) {
                        return false; // Blocage ou hors des limites
                    }
                }
            }
        }
        return true;
    }

    // Déplacer la pièce à sa nouvelle position
    private void movePiece(Tetrimino piece, int[][] board, int newRow, int newCol) {
        // Effacer l'ancienne position
        clearPieceFromBoard(piece, board);

        // Placer la pièce à la nouvelle position
        int[][] shape = piece.getShape();
        for (int i = 0; i < shape.length; i++) {
            for (int j = 0; j < shape[i].length; j++) {
                if (shape[i][j] == 1) {
                    board[newRow + i][newCol + j] = 1;
                }
            }
        }
    }

    // Effacer la pièce de l'ancienne position
    private void clearPieceFromBoard(Tetrimino piece, int[][] board) {
        int[][] shape = piece.getShape();
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                // Effacer les blocs correspondant à la pièce
                if (board[i][j] == 1) {
                    board[i][j] = 0;
                }
            }
        }
    }
}
