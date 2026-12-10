package org.tictactoe.model;

public class Tictactoe {
    private char[][] board;
    private char currentPlayer;

    public Tictactoe() {
        board = new char[3][3];
        currentPlayer = 'X';
    }

    public boolean makeMove(int row, int col) {
        if (row < 0 || row >= 3 || col < 0 || col >= 3 || board[row][col] != '\0') {
            return false; // Invalid move
        }
        board[row][col] = currentPlayer;
        currentPlayer = (currentPlayer == 'X') ? 'O' : 'X'; // Switch player
        return true;
    }

    public char checkWinner() {
        // Check rows and columns
        for (int i = 0; i < 3; i++) {
            if (board[i][0] != '\0' && board[i][0] == board[i][1] && board[i][1] == board[i][2]) {
                return board[i][0]; // Row winner
            }
            if (board[0][i] != '\0' && board[0][i] == board[1][i] && board[1][i] == board[2][i]) {
                return board[0][i]; // Column winner
            }
        }
        // Check diagonals
        if (board[0][0] != '\0' && board[0][0] == board[1][1] && board[1][1] == board[2][2]) {
            return board[0][0]; // Diagonal winner
        }
        if (board[0][2] != '\0' && board[0][2] == board[1][1] && board[1][1] == board[2][0]) {
            return board[0][2]; // Diagonal winner
        }
        return '\0'; // No winner yet
    }
    public boolean isDraw() {
        return checkWinner() == '\0' && isBoardFull();
    }
    public boolean isBoardFull() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == '\0') {
                    return false; // Found an empty cell
                }
            }
        }
        return true; // Board is full
    }

    public char getCurrentPlayer() {
        return currentPlayer;
    }
    public char[][] getBoard() {
        return board;
    }
}
