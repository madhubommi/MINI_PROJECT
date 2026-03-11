package com.example.snake;

import javax.swing.JFrame;

public class SnakeGame {
    public static void main(String[] args) {
        // avoid javax.swing errors when running in a headless container
        if (java.awt.GraphicsEnvironment.isHeadless()) {
            System.err.println("No graphical display available (headless environment).");
            System.err.println("Run this program on a machine with a GUI or use xvfb-run.");
            System.exit(1);
        }

        JFrame frame = new JFrame("Snake Game");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(new GamePanel());
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
