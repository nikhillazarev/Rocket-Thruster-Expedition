package core.reworked.gameObjects;

import core.gameStates.Main;
import core.media.Images;

public class Portal extends GameEntity {

    protected int size;

    public Portal(int x, int y, String level)
    {
        super(x, y, level);
        this.size = size;
        if(level.equals("mars")) {
            sheet = Images.marsPortal;
        } else {
            sheet = Images.spacePortal;
        }
        image = sheet.getSubImage(0, 0);
        setWH();
        yPosShift = (int) (((3 * Main.CELL_SIZE)-height)/2);
    }

    public void update() {
        super.update();
        setImage();
    }

    private void setImage()
    {
        int rowLength = 6;
        int fps = 7;

        if (frameTimer % fps == 0) {
            curCol = (curCol + 1) % rowLength;
            frameTimer = 0;
        }
        if (curCol >= 0 && curCol < rowLength) {
            image = sheet.getSubImage(curCol, 0);
        }
        frameTimer++;
    }

}
