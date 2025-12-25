package core.reworked.gameObjects;

import core.gameStates.Main;
import core.media.Images;

public class Platform extends GameEntity {

    protected int size;

    public Platform(int x, int y, int size, String level)
    {
        super(x, y, level);
        this.size = size;
        setImageBySize();
    }

    private void setImageBySize()
    {
        if (level.equals("space")) {
            if (size == 1) {
                image = Images.platform1;
            } else if (size == 2) {
                image = Images.platform2;
            } else if (size == 3) {
                image = Images.platform3;
            } else {
                image = Images.platform4;
            }
        }
        else if (level.equals("mars")){
            if (size == 1) {
                image = Images.mPlatform1;
            } else if (size == 2) {
                image = Images.mPlatform2;
            } else if (size == 3) {
                image = Images.mPlatform3;
            } else {
                image = Images.mPlatform4;
            }
        }

        image = image.getScaledCopy(size * Main.CELL_SIZE, Main.CELL_SIZE);
    }

}
