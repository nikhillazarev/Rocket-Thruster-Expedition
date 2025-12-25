package core.reworked.upgrades;


import core.gameStates.Main;
import core.media.Images;

public class ExtraLife extends Upgrade{

    public ExtraLife()
    {
        super();
        timer = 1;
        maxTimer = timer;
        name = "EXTRA LIFE";
        image = Images.heart.getScaledCopy(2 * Main.GRID_CELL_SIZE, 2* Main.GRID_CELL_SIZE);
    }
}
