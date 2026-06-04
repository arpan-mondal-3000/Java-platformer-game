package game;

import java.awt.Graphics;
import java.awt.Rectangle;
import java.util.ArrayList;

public class Player {

    int x = 100;
    int y = 300;

    int width = 96;
    int height = 96;

    double velocityY = 0;

    double gravity = 0.7;
    double jumpForce = -12;

    boolean onGround = false;
    
    boolean movingLeft;
    boolean movingRight;
    
    long lastGroundTime = 0;

    Sprite sprite;

    public Player(Sprite sprite) {
        this.sprite = sprite;
    }

    public void update(ArrayList<Tile> tiles) {

        if(movingLeft)
            x -= 4;

        if(movingRight)
            x += 4;

        velocityY += gravity;
        y += velocityY;

        onGround = false;

        Rectangle playerRect = new Rectangle(x, y, width, height);

        for(Tile t : tiles) {

            Rectangle tileRect = t.getBounds();

            if(playerRect.intersects(tileRect)) {
                if(velocityY > 0) {
                    y = t.worldY - height;
                    velocityY = 0;
                    onGround = true;
                    lastGroundTime = System.currentTimeMillis();
                }
            }
        }

        sprite.update(movingLeft || movingRight);
    }

    public void jump() {

        long now = System.currentTimeMillis();

        if(now - lastGroundTime < 150) {
            velocityY = jumpForce;
            onGround = false;
        }
    }

    public void draw(Graphics g, int cameraX) {
        sprite.draw(g, x - cameraX, y);
    }
}