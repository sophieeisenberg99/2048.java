package org.cis1200.Game2048;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class Game2048Test {

    Game2048 game;

    @BeforeEach
    public void setUp() {
        game = new Game2048();
    }

    @Test
    public void testResetInitialTiles() {
        game.reset();

        int nonZero = 0;
        for (int r = 0; r < 4; r++) {
            for (int c = 0; c < 4; c++) {
                if (game.getCell(r, c) != 0) {
                    nonZero++;
                }
            }
        }

        assertEquals(2, nonZero);
    }

    @Test
    public void testMoveLeftSimpleMerge() {
        int[][] custom = {
            { 2, 2, 0, 0 },
            { 0, 0, 0, 0 },
            { 0, 0, 0, 0 },
            { 0, 0, 0, 0 }
        };

        game.setBoardForTesting(custom);
        game.moveLeft();

        assertEquals(4, game.getCell(0, 0));
    }

    @Test
    public void testNoDoubleMerge() {
        int[][] custom = {
            { 2, 2, 2, 0 },
            { 0, 0, 0, 0 },
            { 0, 0, 0, 0 },
            { 0, 0, 0, 0 }
        };

        game.setBoardForTesting(custom);
        game.moveLeft();

        assertEquals(4, game.getCell(0, 0));
        assertEquals(2, game.getCell(0, 1));
    }

    @Test
    public void testMoveRight() {
        int[][] custom = {
            { 2, 0, 2, 0 },
            { 0, 0, 0, 0 },
            { 0, 0, 0, 0 },
            { 0, 0, 0, 0 }
        };

        game.setBoardForTesting(custom);
        game.moveRight();

        assertEquals(4, game.getCell(0, 3));
    }

    @Test
    public void testScoreIncrease() {
        int[][] custom = {
            { 2, 2, 0, 0 },
            { 0, 0, 0, 0 },
            { 0, 0, 0, 0 },
            { 0, 0, 0, 0 }
        };

        game.setBoardForTesting(custom);
        game.moveLeft();

        assertEquals(4, game.getScore());
    }

    @Test
    public void testGameOverWhenNoMovesRemain() {
        int[][] custom = {
            { 2, 4, 2, 4 },
            { 4, 2, 4, 2 },
            { 2, 4, 2, 4 },
            { 4, 2, 4, 2 }
        };

        game.setBoardForTesting(custom);
        game.moveLeft();

        assertTrue(game.isGameOver());
    }
}