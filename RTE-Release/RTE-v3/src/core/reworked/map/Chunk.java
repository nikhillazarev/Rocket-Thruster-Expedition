package core.reworked.map;

import core.reworked.gameObjects.*;
import core.gameStates.Main;
import org.newdawn.slick.GameContainer;
import org.newdawn.slick.Graphics;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class Chunk {

    private ArrayList<GameEntity> entities = new ArrayList<>();

    private boolean completed = false;
    private int chunkStatus;
    private File chunkFile;
    private int chunk;
    private String level;
    private boolean lable = true;
    private float xString = Main.getScreenWidth() + 50;
    private float yString = 50;


    public Chunk(int chunk, int chunkStatus, File chunkFile, String level)
    {
        this.chunkStatus = chunkStatus;
        this.chunkFile = chunkFile;
        this.chunk = chunk;
        this.level = level;
        readChunkFile(chunk);
    }

    public void update(GameContainer gc)
    {
        xString += GameEntity.xShift;
        Iterator<GameEntity> iterator = entities.iterator();
        while (iterator.hasNext()) {
            GameEntity entity = iterator.next();
            entity.update();
            if (entity.isOffScreen()) {
                iterator.remove();
            }
        }

        for(Entity entity : entities)
        {
            entity.setChunk(this);
        }
    }

    public boolean passedScreen()
    {
        if(!completed) {
            if (entitiesNoCoins().size() == 0 || entitiesNoCoins() == null)
            {
                return true;
            }
        }
        return false;
    }

    private ArrayList<Entity> entitiesNoCoins()
    {
        ArrayList<Entity> newEntities = new ArrayList<>();
        for (Entity entity : entities)
        {
            if (!entity.getClass().equals(Coin.class))
            {
                newEntities.add(entity);
            }
        }
        return newEntities;
    }

    public void chunkCompleted()
    {
        completed = true;
    }

    public void render(Graphics g)
    {
        for (GameEntity entity : entities)
        {
            entity.render(g);
        }

//        if(lable) {
//            g.setFont(Fonts.medium);
//            g.drawString("Chunk Num:" + chunk, xString, yString);
//        }
    }

    public void readChunkFile(int chunk) {
        try {

            Scanner scan = new Scanner(chunkFile);

            // skip lines to get to the chunk
            boolean foundChunk = false;
            while (scan.hasNextLine()) {
                String line = scan.nextLine();
                if (line.trim().equals("#" + chunk)) {
                    foundChunk = true;
                    break;
                }
            }
            if (!foundChunk) {
                System.out.println("Chunk #" + chunk + " not found.");
                scan.close();
                return;
            }

            // read that chunk
            for (int j = 0; j < Main.CELLS_HEIGHT + 1; j++) {
                if (!scan.hasNextLine()) break;
                String row = scan.nextLine();

                for (int i = 0; i < Math.min(row.length(), Main.CELLS_WIDTH); i++) {
                    char input = row.charAt(i);
                    setMap(i, j, input);
                }
            }

            scan.close();
        } catch (FileNotFoundException e) {
            System.out.println("cant read file");
        }
    }

    private void setMap(int x, int y, char code) {
        {
            x = x + Main.CELLS_WIDTH/2 * chunkStatus;

            if (code == '1') {
                entities.add(new Platform(x, y, 1, level));
            }
            if (code == '2') {
                entities.add(new Platform(x, y, 2, level));
            }
            if (code == '3') {
                entities.add(new Platform(x, y, 3, level));
            }
            if (code == '4') {
                entities.add(new Platform(x, y, 4, level));
            }
            if (code == 'G')
            {
                entities.add(new Ground(x, y, level));
            }
            if (code == 'c')
            {
                entities.add(new Coin(x, y, level));
            }
            if (code == 'F')
            {
                entities.add(new Lava(x, y, level));
            }
            if(code == 's')
            {
                entities.add(new Spike(x, y, level));
            }
            if(code == 'b')
            {
                entities.add(new Blade(x,y, "leftRight", level));
            }
            if(code == 'B')
            {
                entities.add(new Blade(x,y, "upDown", level));
            }
            if(code == 'L')
            {
                entities.add(new Laser(x,y, level, "red"));
            }
            if(code == 'P')
            {
                entities.add(new Portal(x,y, level));
            }
        }
    }

    public void setChunkLable()
    {
        lable = !lable;
    }

    public ArrayList<GameEntity>getEntities()
    {
        return entities;
    }
}

