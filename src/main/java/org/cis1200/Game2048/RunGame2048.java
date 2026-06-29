package org.cis1200.Game2048;

import java.awt.*;
import javax.swing.*;

public class RunGame2048 implements Runnable {
    public void run() {
        final JFrame frame = new JFrame("2048");
        frame.setLocation(300, 300);

        final JPanel statusPanel = new JPanel();
        frame.add(statusPanel, BorderLayout.SOUTH);
        final JLabel status = new JLabel("Setting up...");
        statusPanel.add(status);

        final GameBoard board = new GameBoard(status);
        frame.add(board, BorderLayout.CENTER);

        final JPanel controlPanel = new JPanel();
        frame.add(controlPanel, BorderLayout.NORTH);

        final JButton reset = new JButton("Reset");
        reset.addActionListener(e -> board.reset());
        controlPanel.add(reset);

        final JButton undo = new JButton("Undo");
        undo.addActionListener(e -> board.undo());
        controlPanel.add(undo);

        final JButton instructions = new JButton("Instructions");
        instructions.addActionListener(e -> {
            final JDialog dialog = new JDialog(frame, "Instructions", false);
            dialog.setLayout(new BorderLayout());

            JTextArea text = new JTextArea(
                    "2048 Game:\n\n" +
                            "Use the arrow keys to slide all tiles in one direction.\n" +
                            "When two tiles with the same value collide, they merge.\n" +
                            "Try to reach the 2048 tile.\n\n" +
                            "Controls:\n" +
                            "Arrow Keys = Move\n" +
                            "U = Undo\n" +
                            "S = Save\n" +
                            "L = Load\n" +
                            "Reset Button = Start a new game\n" +
                            "Undo Button = Undo your previous move"
            );

            text.setEditable(false);
            text.setLineWrap(true);
            text.setWrapStyleWord(true);
            text.setMargin(new Insets(10, 10, 10, 10));

            JButton close = new JButton("Close");
            close.addActionListener(closeEvent -> {
                dialog.dispose();
                board.requestFocusInWindow();
            });

            dialog.add(text, BorderLayout.CENTER);
            dialog.add(close, BorderLayout.SOUTH);

            dialog.setSize(350, 300);
            dialog.setLocationRelativeTo(frame);
            dialog.setVisible(true);

            board.requestFocusInWindow();
        });
        controlPanel.add(instructions);

        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        board.reset();
    }
}