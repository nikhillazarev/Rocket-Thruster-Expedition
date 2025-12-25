package core.reworked.gameObjects;

import core.gameStates.Game;
import core.gameStates.Main;
import core.media.Images;
import core.reworked.map.Chunk;
import core.reworked.map.MapManager;
import org.newdawn.slick.Graphics;

public class Blade extends GameEntity {

    private float rotationAngle = 0f;
    private String version;
    private MapManager mapManager;

    public Blade(int x, int y, String version, String level)
    {
        super(x,y, level);
        this.version = version;
        mapManager = Game.getMapManager();
        image = Images.blade;
        velocityY = 5;
        velocityX = 5;

        setWH();
        xPosShift = (int) ((Main.CELL_SIZE - width)/2);
        yPosShift = (int) ((Main.CELL_SIZE - width)/2);
    }

    public void render(Graphics g) {
        image.setRotation(rotationAngle);
        image.drawCentered(x + xPosShift + width / 2, y + yPosShift + height / 2);
    }

    public void update()
    {
        super.update();

        if(version.equals("leftRight"))
        {
            moveLeftRight();
            velocityY = 0;
        }
        else if (version.equals("upDown"))
        {
            moveUpDown();
            velocityX = 0;
        }

        rotationAngle += 5f;
        if (rotationAngle >= 360f)
        {
            rotationAngle -= 360f;
        }

        x += velocityX;
        y += velocityY;
    }


    private void moveUpDown()
    {
        for(Chunk chunk : mapManager.getChunks())
        {
            for (GameEntity entity : chunk.getEntities())
            {
                if(collidedWithBottom(entity) || collidedWithTop(entity))
                {
                    velocityY *= -1;
                }
            }
        }
    }

    private void moveLeftRight()
    {
        for(Chunk chunk : mapManager.getChunks())
        {
            for (GameEntity entity : chunk.getEntities())
            {
                if(collidedWithSideLeft(entity) || collidedWithSideRight(entity))
                {
                    velocityX *= -1;
                }
            }
        }
    }

    private boolean collidedWithTop(GameEntity entity) {
        float futureBottomY = y + velocityY + height;

        boolean fallingDown = velocityY >= 0;
        boolean horizontalOverlap = getRightX() > entity.getLeftX() && getLeftX() < entity.getRightX();
        boolean verticalTouch = futureBottomY >= entity.getTopY() && y + height <= entity.getTopY();

        return fallingDown && horizontalOverlap && verticalTouch;
    }

    private boolean collidedWithSideLeft(GameEntity entity)
    {
        boolean verticalOverlap = getBottomY() > entity.getTopY() && getTopY() < entity.getBottomY();
        boolean fromLeft = getRightX() > entity.getLeftX() && getLeftX() < entity.getLeftX();

        return verticalOverlap && fromLeft;
    }

    private boolean collidedWithSideRight(GameEntity entity) {
        boolean verticalOverlap = getBottomY() > entity.getTopY() && getTopY() < entity.getBottomY();
        boolean fromRight = getLeftX() < entity.getRightX() && getRightX() > entity.getRightX();

        return verticalOverlap && fromRight;
    }

    private boolean collidedWithTopFully(GameEntity entity) {
        float futureBottomY = y + velocityY + height;

        boolean fallingDown = velocityY >= 0;
        boolean fullyOnTop = getLeftX() >= entity.getLeftX() && getRightX() <= entity.getRightX();
        boolean verticalTouch = futureBottomY >= entity.getTopY() && y + height <= entity.getTopY();

        return fallingDown && fullyOnTop && verticalTouch;
    }

    private  boolean collidedWithBottom(GameEntity entity) {
        float futureTopY = y + velocityY;

        boolean jumpingUp = velocityY < 0;
        boolean horizontalOverlap = getRightX() > entity.getLeftX() && getLeftX() < entity.getRightX();
        boolean verticalTouch = futureTopY <= entity.getBottomY() && y >= entity.getBottomY();

        return jumpingUp && horizontalOverlap && verticalTouch;
    }
}
