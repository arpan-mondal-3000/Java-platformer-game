package game;

import java.awt.image.BufferedImage;
import java.util.*;

public class WorldGenerator {

    HashMap<Integer,Chunk> chunks = new HashMap<>();

    Random random = new Random();

    BufferedImage coinImage;
    
    int lastEnemyX = -10000;

    public WorldGenerator(BufferedImage coinImage){
        this.coinImage = coinImage;
    }

    public Chunk getChunk(int index){
        if(!chunks.containsKey(index)){
            chunks.put(index, generateChunk(index));
        }

        return chunks.get(index);
    }

    private Chunk generateChunk(int index){
        Chunk chunk = new Chunk(index);

        int startTile = index * Chunk.WIDTH;

        int groundHeight = 14 + random.nextInt(3);

        for(int x=0;x<Chunk.WIDTH;x++){

            if(random.nextDouble()<0.15){

                groundHeight += random.nextBoolean() ? 1: -1;

                if(groundHeight<10)
                    groundHeight=10;

                if(groundHeight>16)
                    groundHeight=16;
            }

            for(int y=groundHeight;y<20;y++){

                int type = y==groundHeight ? 1 : 2;

                chunk.tiles.add( new Tile((startTile+x) * Tile.SIZE, y*Tile.SIZE, type));
            }

            if(random.nextDouble()<0.1){
                chunk.coins.add(new Coin((startTile+x) * Tile.SIZE, (groundHeight-2) * Tile.SIZE, coinImage));
            }
            
            int enemyX = (startTile + x) * Tile.SIZE;
            if(random.nextDouble() < 0.05 && enemyX - lastEnemyX > 250) {
                chunk.enemies.add(new Enemy((startTile + x) * Tile.SIZE, (groundHeight - 1) * Tile.SIZE - 20));
                lastEnemyX = enemyX;
            }
        }

        return chunk;
    }
}