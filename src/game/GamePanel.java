package game;

import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.ArrayList;

import javax.imageio.ImageIO;
import javax.swing.*;

public class GamePanel extends JPanel implements ActionListener, KeyListener {

    private Timer timer;

    private Player player;

    private Camera camera;

    private WorldGenerator world;

    private BufferedImage coinImage;
    
    private boolean gameOver = false;

    private int score = 0;

    public GamePanel() {

        setPreferredSize(new Dimension(800, 600));
        setBackground(new Color(135, 206, 235));

        setFocusable(true);
        requestFocusInWindow();
        addKeyListener(this);

        try {

            BufferedImage playerSheet = ImageIO.read(new File("assets/player.png"));

            coinImage = ImageIO.read(new File("assets/coin.png"));

            Sprite playerSprite = new Sprite(playerSheet, 96, 96, 8);

            player = new Player(playerSprite);

        } catch (Exception e) {
            e.printStackTrace();
        }

        camera = new Camera();

        world = new WorldGenerator(coinImage);

        timer = new Timer(16, this);
        timer.start();
    }
    
    private void restartGame() {
        score = 0;
        gameOver = false;
        try {
            BufferedImage playerSheet = ImageIO.read(new File("assets/player.png"));
            Sprite playerSprite = new Sprite(playerSheet, 96, 96, 8);

            player = new Player(playerSprite);
        } catch(Exception e) {
            e.printStackTrace();
        }

        camera = new Camera();

        world = new WorldGenerator(coinImage);

        timer.start();

        requestFocusInWindow();
    }

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        int currentChunk = Math.max(0, camera.x / (Chunk.WIDTH * Tile.SIZE));

        for (int i = currentChunk - 1; i <= currentChunk + 2; i++) {
            if (i < 0)
                continue;

            Chunk chunk = world.getChunk(i);

            for (Tile tile : chunk.tiles) {
                tile.draw(g, camera.x);
            }

            for (Coin coin : chunk.coins) {
                if (!coin.collected) {
                    g.drawImage(coinImage, coin.x - camera.x, coin.y, 32, 32, null);
                }
            }
            
            for(Enemy enemy : chunk.enemies) {
	            enemy.draw(g, camera.x); 
            }
            
        }
        
        if(gameOver) {
            g.setColor(new Color(0,0,0,180));
            g.fillRect(0, 0, getWidth(), getHeight());
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 50));
            g.drawString("GAME OVER", 220,250);
            g.setFont(new Font("Arial", Font.PLAIN, 25));
            g.drawString("Press R to Restart", 250, 320);
        }

        // Draw Player
        player.draw(g, camera.x);

        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 18));

        g.drawString("Score: " + score, 20, 30);
    }

    
    private void checkEnemyCollisions(int currentChunk) {

        Rectangle playerRect = new Rectangle(player.x, player.y, player.width - 48, player.height - 48);

        for(int i=currentChunk-1; i<=currentChunk+2; i++) {

            if(i < 0)
                continue;

            Chunk chunk = world.getChunk(i);

            for(Enemy enemy : chunk.enemies) {

                if(playerRect.intersects(enemy.getBounds())) {
                    gameOver = true;
                    timer.stop();
                    return;
                }
            }
        }
    }
    
    private void collectCoins(int currentChunk) {
        for (int i = currentChunk - 1; i <= currentChunk + 2; i++) {
            if (i < 0)
                continue;

            Chunk chunk = world.getChunk(i);

            for (Coin coin : chunk.coins) {
                if (!coin.collected && 
                		player.x < coin.x + 32 && 
                		player.x + player.width > coin.x && 
                		player.y < coin.y + 32 && 
                		player.y + player.height > coin.y) {
                    coin.collected = true;
                    score++;
                }
            }
        }
    }
    
    
    
    @Override
    public void actionPerformed(ActionEvent e) {
    	
    	if(gameOver) {
    	    return;
    	}

        ArrayList<Tile> visibleTiles = new ArrayList<>();

        int currentChunk = Math.max(0, camera.x / (Chunk.WIDTH * Tile.SIZE));

        for (int i = currentChunk - 1; i <= currentChunk + 2; i++) {
            if (i < 0)
                continue;

            Chunk chunk = world.getChunk(i);

            visibleTiles.addAll(chunk.tiles);
        }

        player.update(visibleTiles);

        camera.follow(player);

        collectCoins(currentChunk);
        
        checkEnemyCollisions(currentChunk);

        repaint();
    }

    @Override
    public void keyPressed(
            KeyEvent e) {

        switch (
                e.getKeyCode()) {

            case KeyEvent.VK_LEFT:
                player.movingLeft = true;
                break;

            case KeyEvent.VK_RIGHT:
                player.movingRight = true;
                break;

            case KeyEvent.VK_SPACE:
                player.jump();
                break;
                
            case KeyEvent.VK_R:
                if(gameOver) {
                    restartGame();
                }
                break;
        }
    }

    @Override
    public void keyReleased(
            KeyEvent e) {

        switch (e.getKeyCode()) {

            case KeyEvent.VK_LEFT:
                player.movingLeft = false;
                break;

            case KeyEvent.VK_RIGHT:
                player.movingRight = false;
                break;
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {}
}