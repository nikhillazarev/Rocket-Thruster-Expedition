package core.reworked.gameObjects;

import core.media.Images;

public class Laser extends GameEntity {

    public Laser(int x, int y, String level, String color) {
        super(x, y, level);
        sheet = Images.lazerRed;
        image = sheet.getSubImage(0, 0);
    }

    public void update()
    {
        super.update();
        setImage();
    }


    private void setImage()
    {
        int rowLength = sheet.getHorizontalCount();
        int fps = 3;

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