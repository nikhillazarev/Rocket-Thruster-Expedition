package core.reworked.gameObjects;

import core.reworked.map.Chunk;
import org.newdawn.slick.Image;
import org.newdawn.slick.SpriteSheet;

public class Entity {
    protected int timer = 0;
    public float x;
    public float y;
    protected float width;
    protected float height;
    public SpriteSheet sheet;
    public Image image = null;
    public int frameTimer;
    protected int curCol = 0;
    private Chunk chunk;

    //alter these in the constructor to shift x/y, must add setXY() after image is changed
    protected int xPosShift = 0;
    protected int yPosShift = 0;
    protected float velocityX = 5;
    protected float velocityY = 5;

    public float getWidth(){return width;}
    public float getHeight(){return height;}

    public float getLeftX() {return x + xPosShift;}
    public float getRightX() {return getLeftX() + width;}
    public float getTopY() {return y + yPosShift;}
    public float getBottomY() {return getTopY() + height;}

    public Chunk getChunk()
    {
        return chunk;
    }

    public void setChunk(Chunk chunk1)
    {
        chunk = chunk1;
    }
}