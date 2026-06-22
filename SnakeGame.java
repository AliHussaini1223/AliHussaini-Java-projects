package snakegame;

import javax.swing.*;

public class SnakeGame {

    public static void main(String[] args) {
        
        int boardWidth = 600;
        int boardHeight = boardWidth;
        
        JFrame frame = new JFrame("SnakeGame");
        frame.setSize(boardWidth, boardHeight);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.setVisible(true);
        
        Snake snake = new Snake(boardWidth, boardHeight);
        frame.add(snake);
    }
}
