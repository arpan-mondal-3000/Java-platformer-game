package game;

import java.awt.*;

public class Tile {

    public static final int SIZE = 32;

    int worldX;
    int worldY;

    int type;

    public Tile(int x,int y,int type){

        this.worldX = x;
        this.worldY = y;
        this.type = type;
    }

    public Rectangle getBounds(){
        return new Rectangle(worldX, worldY, SIZE, SIZE);
    }

    public void draw(Graphics g,int cameraX){
        int screenX = worldX - cameraX;

        if(screenX < -SIZE || screenX > 800)
            return;

        switch(type){

            case 1:
                g.setColor(new Color(50,180,50));
                break;

            case 2:
                g.setColor(new Color(139,69,19));
                break;

            default:
                return;
        }

        g.fillRect(screenX, worldY, SIZE, SIZE);
    }
}