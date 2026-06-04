package game;

public class Camera {

    int x;

    public void follow(Player player){

        x = player.x - 250;

        if(x < 0)
            x = 0;
    }
}