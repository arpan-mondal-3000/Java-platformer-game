package game;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;

public class Enemy {

    int x;
    int y;

    int width = 25;
    int height = 25;

    public Enemy(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, width, height);
    }

    public void draw(Graphics g, int cameraX) {
        g.setColor(Color.RED);
        g.fillOval(x - cameraX, y, width, height);
    }
}