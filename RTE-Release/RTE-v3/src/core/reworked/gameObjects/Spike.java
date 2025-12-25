package core.reworked.gameObjects;

import core.gameStates.Main;
import core.media.Images;

public class Spike extends GameEntity {

    public Spike(int x, int y, String level)
    {
        super(x, y, level);
        if(level.equals("mars"))
        {
            image = Images.mSpike;
        }
        else {
            image = Images.spike;
        }

        //shifts spike to bottom of cell
        setWH();
        yPosShift = (int) (Main.CELL_SIZE-height);
        xPosShift = (int) (Main.CELL_SIZE-width)/2;
    }
}
