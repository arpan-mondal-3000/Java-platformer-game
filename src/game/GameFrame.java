package game;

import javax.swing.JFrame;

public class GameFrame extends JFrame {

    public GameFrame() {

        add(new GamePanel());

        pack();

        setTitle("Mario Game");
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
        setVisible(true);
    }

    public static void main(String[] args) {

        new GameFrame();
    }
}