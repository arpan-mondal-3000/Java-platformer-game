package game;

import java.awt.Graphics;
import java.awt.image.BufferedImage;

public class Sprite {

    private BufferedImage sheet;
    private int frameWidth;
    private int frameHeight;

    private int currentFrame = 0;
    private int totalFrames;

    private int animationSpeed = 8;
    private int counter = 0;

    public Sprite(BufferedImage sheet, int frameWidth, int frameHeight, int totalFrames) {
        this.sheet = sheet;
        this.frameWidth = frameWidth;
        this.frameHeight = frameHeight;
        this.totalFrames = totalFrames;
    }

    public void update(boolean moving) {

        if(!moving) {
            currentFrame = 0; // idle frame
            return;
        }

        counter++;

        if(counter >= animationSpeed) {

            currentFrame++;

            if(currentFrame >= totalFrames) {
                currentFrame = 0;
            }

            counter = 0;
        }
    }

    public void draw(Graphics g, int x, int y) {

        BufferedImage frame = sheet.getSubimage(currentFrame * frameWidth, 0, frameWidth,frameHeight);

        g.drawImage(frame, x, y, null);
    }
}