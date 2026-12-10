package org.tictactoe.model;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class PlayerTest {
    @Test
    public void findsWinningMoveForX() {
        Tictactoe game = new Tictactoe();
        playMoves(game, 0, 0, 1, 0, 0, 1, 1, 1);

        assertTrue(new Player(game, "Player1").makeMove());
        assertEquals('X', game.checkWinner());
    }

    @Test
    public void findsWinningMoveForO() {
        Tictactoe game = new Tictactoe();
        playMoves(game, 0, 0, 1, 0, 0, 1, 1, 1, 2, 2);

        assertTrue(new Player(game, "Player1" ).makeMove());
        assertEquals('O', game.checkWinner());
    }

    @Test
    public void blocksWinningMoveForX() {
        Tictactoe game = new Tictactoe();
        playMoves(game, 1, 0, 0, 0, 2, 1, 0, 1);

        assertFalse(new Player(game, "Player1").makeMove());
        assertEquals('X', game.getBoard()[0][2]);
    }

    @Test
    public void blocksWinningMoveForO() {
        Tictactoe game = new Tictactoe();
        playMoves(game, 0, 0, 1, 0, 0, 1, 2, 1, 2, 2);

        assertFalse(new Player(game, "Player1"  ).makeMove());
        assertEquals('O', game.getBoard()[0][2]);
    }

    private void playMoves(Tictactoe game, int... positions) {
        for (int i = 0; i < positions.length; i += 2) {
            assertTrue(game.makeMove(positions[i], positions[i + 1]));
        }
    }
}
