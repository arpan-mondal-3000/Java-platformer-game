package game;

import java.util.ArrayList;

public class Chunk {

    public static final int WIDTH = 50;

    int chunkIndex;

    ArrayList<Tile> tiles = new ArrayList<>();

    ArrayList<Coin> coins = new ArrayList<>();
    
    ArrayList<Enemy> enemies = new ArrayList<>();

    public Chunk(int index){
        chunkIndex = index;
    }
}