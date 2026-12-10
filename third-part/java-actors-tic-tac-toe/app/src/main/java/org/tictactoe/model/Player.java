package org.tictactoe.model;
import java.util.Random;
public class Player {
    private final Tictactoe game;
    private enum GameType{
        RANDOM, OPTIMAL
    }
    private final GameType gameType;
    private record Move(int row, int col) {
    }

    public Player(final Tictactoe game, String playerId) {
        this.game = game;
        Random random = new Random();
        gameType = random.nextBoolean() ? GameType.RANDOM : GameType.OPTIMAL;
        if (gameType == GameType.RANDOM) {
            System.out.println("Player " + playerId + " is using RANDOM strategy");
        } else {
            System.out.println("Player " + playerId + " is using OPTIMAL strategy");
        }
    }

    public boolean makeMove() {
        if (game.checkWinner() != '\0' || game.isBoardFull()) {
            return true;
        }

        switch (gameType) {
            case RANDOM:
                makeRandomMove();
                break;
            case OPTIMAL:
                makeOptimalMove();
                break;
        }
        return game.checkWinner() != '\0' || game.isBoardFull();
    }

    private void makeOptimalMove() {
        char[][] board = game.getBoard();
        char player = game.getCurrentPlayer();
        Move bestMove = null;
        int bestScore = Integer.MIN_VALUE;

        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board[row].length; col++) {
                if (board[row][col] == '\0') {
                    board[row][col] = player;
                    int score = minimax(board, opponent(player), player, 1);
                    board[row][col] = '\0';

                    if (score > bestScore) {
                        bestScore = score;
                        bestMove = new Move(row, col);
                    }
                }
            }
        }

        if (bestMove != null && !game.makeMove(bestMove.row(), bestMove.col())) {
            throw new IllegalStateException("The selected move is no longer available");
        }
    }

    private int minimax(char[][] board, char player, char maximizingPlayer, int depth) {
        char winner = game.checkWinner();
        if (winner != '\0') {
            return winner == maximizingPlayer ? 10 - depth : depth - 10;
        }
        if (game.isBoardFull()) {
            return 0;
        }

        boolean maximizing = player == maximizingPlayer;
        int bestScore = maximizing ? Integer.MIN_VALUE : Integer.MAX_VALUE;

        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board[row].length; col++) {
                if (board[row][col] == '\0') {
                    board[row][col] = player;
                    int score = minimax(board, opponent(player), maximizingPlayer, depth + 1);
                    board[row][col] = '\0';

                    if (maximizing) {
                        bestScore = Math.max(bestScore, score);
                    } else {
                        bestScore = Math.min(bestScore, score);
                    }
                }
            }
        }
        return bestScore;
    }

    private void makeRandomMove() {
        char[][] board = game.getBoard();
        Random random = new Random();
        int row, col;
        do {
            row = random.nextInt(3);
            col = random.nextInt(3);
        } while (board[row][col] != '\0');
        game.makeMove(row, col);
    }

    private char opponent(char player) {
        return player == 'X' ? 'O' : 'X';
    }
}
