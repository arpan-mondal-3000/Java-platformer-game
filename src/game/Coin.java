package game;

import java.awt.Graphics;
import java.awt.image.BufferedImage;

public class Coin {

    int x;
    int y;

    boolean collected = false;

    BufferedImage image;

    public Coin(int x, int y, BufferedImage image) {

        this.x = x;
        this.y = y;
        this.image = image;
    }

    public void draw(Graphics g) {
        if(!collected) {
            g.drawImage(image, x, y, 32, 32, null);
        }
    }
}