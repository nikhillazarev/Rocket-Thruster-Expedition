package core.reworked.gameObjects;

import core.gameStates.Main;
import core.reworked.map.Chunk;
import org.newdawn.slick.Graphics;

public class GameEntity extends Entity {

    public static float xShift = -5f;
    public static final float MAX_X_SHIFT = -5f;

    public boolean resetTimer = false;
    protected String level;
    private Chunk chunk;

    public GameEntity(int x, int y, String level) {
        this.level = level;
        this.x = x * Main.CELL_SIZE;
        this.y = y * Main.CELL_SIZE;
    }

    public GameEntity() {
    }

    public void update() {
        if (resetTimer) {
            timer = 0;
        }
        timer++;
        x += xShift;
        setWH();

        //increase speed over time
        if (xShift > -7.5) {
            xShift -= 0.000007;
        }
        float percent = ((xShift - MAX_X_SHIFT) / (-7.5f - MAX_X_SHIFT)) * 100;
    }

    public void render(Graphics g) {
        g.drawImage(image, x + xPosShift, y + yPosShift);
    }

    public boolean isOffScreen() {
        if (x + width <= 0) {
            return true;
        }
        return false;
    }

    protected void setWH() {
        width = image.getWidth();
        height = image.getHeight();
    }

    public static void setxShift(float num) {
        xShift = num;
    }

    public static int getPercentSpeedIncrease() {
        float percent = ((xShift - MAX_X_SHIFT) / (-7.5f - MAX_X_SHIFT)) * 100;
        return (int) percent;
    }
}

