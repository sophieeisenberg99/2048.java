package org.cis1200;

import javax.swing.*;

public class Game {
    public static void main(String[] args) {
        Runnable game = new org.cis1200.Game2048.RunGame2048();
        SwingUtilities.invokeLater(game);
    }
}