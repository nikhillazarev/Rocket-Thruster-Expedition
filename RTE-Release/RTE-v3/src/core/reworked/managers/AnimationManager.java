package core.reworked.managers;

import core.media.Images;
import org.newdawn.slick.Graphics;
import org.newdawn.slick.Image;
import org.newdawn.slick.SpriteSheet;

public class AnimationManager {

    private int x;
    private int y;
    private int fps;
    private int column;
    private int frameTimer = 0;
    private int curCol = 0;
    private SpriteSheet sheet;
    private Image image = Images.blade;

    public AnimationManager(int x, int y, SpriteSheet sheet, int fps, int column)
    {
        this.x = x;
        this.y = y;
        this.sheet = sheet;
        this.fps = fps;
        this.column = column;
    }

    //Accessors
    public int getX() {return x;}
    public int getY() {return y;}
    public int getHeight() {return image.getHeight();}
    public int getWidth() {return image.getWidth();}
    public SpriteSheet getSheet() {return sheet;}
    public Image getImage() {return image;}

    public void render(Graphics g)
    {
        g.drawImage(image, x - getWidth()/2, y - getHeight()/2);
    }


    public void update(int x, int y)
    {
        this.x = x;
        this.y = y;
        update();
    }

    public boolean finished()
    {
        return curCol == sheet.getHorizontalCount()-1;
    }

    public void update()
    {
        int rowLength = sheet.getHorizontalCount();

        if (frameTimer % fps == 0) {
            curCol = (curCol + 1) % rowLength;
            frameTimer = 0;
        }
        if (curCol >= 0 && curCol < rowLength) {
            image = sheet.getSubImage(curCol, column);
        }
        frameTimer++;
    }
}
