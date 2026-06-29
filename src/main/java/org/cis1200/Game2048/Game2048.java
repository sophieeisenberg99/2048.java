package org.cis1200.Game2048;

import java.util.*;
import java.io.*;

public class Game2048 {

    private int[][] board;
    private boolean gameOver;
    private boolean won;
    private int score;
    private int highScore;
    private Random rand;

    private Stack<int[][]> history;
    private Stack<Integer> scoreHistory;

    private static final int UNDO_LIMIT = 5;
    private static final String SAVE_FILE = "save.txt";

    public Game2048() {
        board = new int[4][4];
        rand = new Random();
        history = new Stack<>();
        scoreHistory = new Stack<>();
        loadFromFile();
        reset();
    }

    public void reset() {
        board = new int[4][4];
        score = 0;
        gameOver = false;
        won = false;
        history = new Stack<>();
        scoreHistory = new Stack<>();
        addTile();
        addTile();
    }

    public int getCell(int r, int c) {
        return board[r][c];
    }

    public int getScore() {
        return score;
    }

    public int getHighScore() {
        return highScore;
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public boolean hasWon() {
        return won;
    }

    public void setBoardForTesting(int[][] newBoard) {
        board = copyBoard(newBoard);
        won = has2048Tile();
        gameOver = !canMove();
    }

    private int[][] copyBoard() {
        return copyBoard(board);
    }

    private int[][] copyBoard(int[][] original) {
        int[][] copy = new int[4][4];
        for (int r = 0; r < 4; r++) {
            System.arraycopy(original[r], 0, copy[r], 0, 4);
        }
        return copy;
    }

    private void saveState(int[][] prevBoard, int prevScore) {
        if (history.size() == UNDO_LIMIT) {
            history.remove(0);
            scoreHistory.remove(0);
        }
        history.push(prevBoard);
        scoreHistory.push(prevScore);
    }

    public void undo() {
        if (!history.isEmpty()) {
            board = history.pop();
            score = scoreHistory.pop();
            gameOver = false;
            won = has2048Tile();
        }
    }

    private void addTile() {
        List<int[]> empty = new ArrayList<>();

        for (int r = 0; r < 4; r++) {
            for (int c = 0; c < 4; c++) {
                if (board[r][c] == 0) {
                    empty.add(new int[] { r, c });
                }
            }
        }

        if (empty.isEmpty()) {
            return;
        }

        int[] spot = empty.get(rand.nextInt(empty.size()));
        board[spot[0]][spot[1]] = rand.nextDouble() < 0.9 ? 2 : 4;
    }

    public void moveLeft() {
        move(Direction.LEFT);
    }

    public void moveRight() {
        move(Direction.RIGHT);
    }

    public void moveUp() {
        move(Direction.UP);
    }

    public void moveDown() {
        move(Direction.DOWN);
    }

    private void move(Direction direction) {
        if (gameOver) {
            return;
        }

        int[][] before = copyBoard();
        int oldScore = score;

        switch (direction) {
            case LEFT -> moveLeftInternal();
            case RIGHT -> {
                rotate180();
                moveLeftInternal();
                rotate180();
            }
            case UP -> {
                rotateLeft();
                moveLeftInternal();
                rotateRight();
            }
            case DOWN -> {
                rotateRight();
                moveLeftInternal();
                rotateLeft();
            }
            default -> { }
        }

        if (!Arrays.deepEquals(before, board)) {
            saveState(before, oldScore);
            addTile();
            won = has2048Tile();
            if (score > highScore) {
                highScore = score;
            }
            gameOver = !canMove();
            saveToFile();
        }
    }

    private void moveLeftInternal() {
        for (int r = 0; r < 4; r++) {
            int[] merged = mergeRowLeft(board[r]);
            board[r] = merged;
        }
    }

    private int[] mergeRowLeft(int[] row) {
        int[] compressed = new int[4];
        int index = 0;

        for (int value : row) {
            if (value != 0) {
                compressed[index] = value;
                index++;
            }
        }

        int[] merged = new int[4];
        int mergedIndex = 0;

        for (int i = 0; i < 4; i++) {
            if (compressed[i] == 0) {
                continue;
            }

            if (i < 3 && compressed[i] == compressed[i + 1]) {
                merged[mergedIndex] = compressed[i] * 2;
                score += merged[mergedIndex];
                i++;
            } else {
                merged[mergedIndex] = compressed[i];
            }

            mergedIndex++;
        }

        return merged;
    }

    private boolean has2048Tile() {
        for (int r = 0; r < 4; r++) {
            for (int c = 0; c < 4; c++) {
                if (board[r][c] == 2048) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean canMove() {
        for (int r = 0; r < 4; r++) {
            for (int c = 0; c < 4; c++) {
                if (board[r][c] == 0) {
                    return true;
                }
                if (r < 3 && board[r][c] == board[r + 1][c]) {
                    return true;
                }
                if (c < 3 && board[r][c] == board[r][c + 1]) {
                    return true;
                }
            }
        }
        return false;
    }

    private void rotateRight() {
        int[][] newBoard = new int[4][4];
        for (int r = 0; r < 4; r++) {
            for (int c = 0; c < 4; c++) {
                newBoard[c][3 - r] = board[r][c];
            }
        }
        board = newBoard;
    }

    private void rotateLeft() {
        int[][] newBoard = new int[4][4];
        for (int r = 0; r < 4; r++) {
            for (int c = 0; c < 4; c++) {
                newBoard[3 - c][r] = board[r][c];
            }
        }
        board = newBoard;
    }

    private void rotate180() {
        rotateRight();
        rotateRight();
    }

    public void saveToFile() {
        try (PrintWriter out = new PrintWriter(new FileWriter(SAVE_FILE))) {
            out.println(score);
            out.println(highScore);
            out.println(gameOver);
            out.println(won);

            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    out.print(board[r][c]);
                    if (c < 3) {
                        out.print(" ");
                    }
                }
                out.println();
            }
        } catch (IOException ignored) {
        }
    }

    public void loadFromFile() {
        try (Scanner sc = new Scanner(new File(SAVE_FILE))) {
            int loadedScore = sc.nextInt();
            int loadedHighScore = sc.nextInt();
            boolean loadedGameOver = sc.nextBoolean();
            boolean loadedWon = sc.nextBoolean();

            int[][] loadedBoard = new int[4][4];

            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    loadedBoard[r][c] = sc.nextInt();
                }
            }

            score = loadedScore;
            highScore = loadedHighScore;
            gameOver = loadedGameOver;
            won = loadedWon;
            board = loadedBoard;
        } catch (IOException | NoSuchElementException ignored) {
        }
    }

    private enum Direction {
        LEFT, RIGHT, UP, DOWN
    }
}