package core.reworked.gameObjects;

import core.media.Images;
import org.newdawn.slick.Color;
import org.newdawn.slick.Graphics;

public class Lava extends GameEntity {

    public Lava(int x, int y, String level)
    {
        super(x, y, level);
        image = Images.fireObstacle;
    }

    public void render(Graphics g)
    {
        super.render(g);
        //makes lava a little more red
        image.draw(x, y, new Color(255, 30, 30, 80));
    }
}
