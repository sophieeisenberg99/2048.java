package org.cis1200.Game2048;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

@SuppressWarnings("serial")
public class GameBoard extends JPanel {

    private Game2048 game;
    private JLabel status;

    public static final int BOARD_WIDTH = 300;
    public static final int BOARD_HEIGHT = 300;

    public GameBoard(JLabel statusInit) {
        setBorder(BorderFactory.createLineBorder(Color.BLACK));
        setFocusable(true);

        game = new Game2048();
        status = statusInit;
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {

                boolean acted = false;

                switch (e.getKeyCode()) {
                    case KeyEvent.VK_LEFT -> {
                        game.moveLeft();
                        acted = true;
                    }
                    case KeyEvent.VK_RIGHT -> {
                        game.moveRight();
                        acted = true;
                    }
                    case KeyEvent.VK_UP -> {
                        game.moveUp();
                        acted = true;
                    }
                    case KeyEvent.VK_DOWN -> {
                        game.moveDown();
                        acted = true;
                    }
                    case KeyEvent.VK_U -> {
                        game.undo();
                        acted = true;
                    }
                    case KeyEvent.VK_S -> game.saveToFile();
                    case KeyEvent.VK_L -> game.loadFromFile();
                    default -> { }
                }

                if (acted) {
                    updateStatus();
                    repaint();
                }
            }
        });
    }

    public void reset() {
        game.reset();
        updateStatus();
        repaint();
        requestFocusInWindow();
    }

    public void undo() {
        game.undo();
        updateStatus();
        repaint();
        requestFocusInWindow();
    }

    private void updateStatus() {
        if (game.hasWon()) {
            status.setText("You win! Score: " + game.getScore());
        } else if (game.isGameOver()) {
            status.setText("Game Over! Score: " + game.getScore());
        } else {
            status.setText("Score: " + game.getScore() + " | High: " + game.getHighScore());
        }
    }

    private Color tileColor(int val) {
        return switch (val) {
            case 2 -> new Color(238, 228, 218);
            case 4 -> new Color(237, 224, 200);
            case 8 -> new Color(242, 177, 121);
            case 16 -> new Color(245, 149, 99);
            case 32 -> new Color(246, 124, 95);
            case 64 -> new Color(246, 94, 59);
            case 128 -> new Color(237, 207, 114);
            case 256 -> new Color(237, 204, 97);
            case 512 -> new Color(237, 200, 80);
            case 1024 -> new Color(237, 197, 63);
            case 2048 -> new Color(237, 194, 46);
            default -> new Color(205, 193, 180);
        };
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(
                RenderingHints.KEY_TEXT_ANTIALIASING,
                RenderingHints.VALUE_TEXT_ANTIALIAS_ON
        );

        int size = 4;
        int tileSize = BOARD_WIDTH / size;

        g2.setFont(new Font("Arial", Font.BOLD, 18));
        FontMetrics fm = g2.getFontMetrics();

        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {

                int val = game.getCell(r, c);

                int x = c * tileSize;
                int y = r * tileSize;

                g2.setColor(tileColor(val));
                g2.fillRoundRect(x + 5, y + 5, tileSize - 10, tileSize - 10, 12, 12);

                g2.setColor(new Color(187, 173, 160));
                g2.drawRoundRect(x + 5, y + 5, tileSize - 10, tileSize - 10, 12, 12);

                if (val != 0) {
                    String text = String.valueOf(val);

                    int textWidth = fm.stringWidth(text);
                    int textHeight = fm.getAscent();

                    int tx = x + (tileSize - textWidth) / 2;
                    int ty = y + (tileSize + textHeight) / 2 - 4;

                    g2.setColor(val <= 4 ? Color.DARK_GRAY : Color.WHITE);
                    g2.drawString(text, tx, ty);
                }
            }
        }
    }

    @Override
    public Dimension getPreferredSize() {
        return new Dimension(BOARD_WIDTH, BOARD_HEIGHT);
    }
}