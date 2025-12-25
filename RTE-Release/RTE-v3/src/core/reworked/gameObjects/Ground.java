package core.reworked.gameObjects;

import core.media.Images;

public class Ground extends GameEntity {

    public Ground(int x, int y, String level)
    {
        super(x, y, level);
        setImage();
    }

    private void setImage()
    {
        if (level.equals("space"))
        {
            image = Images.ground;
        }
        else if (level.equals("mars"))
        {
            image = Images.mGround;
        }
    }
}
