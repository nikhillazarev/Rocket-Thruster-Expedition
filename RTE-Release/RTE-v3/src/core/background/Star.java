package core.background;

import core.gameStates.Main;
import org.newdawn.slick.Color;
import org.newdawn.slick.Graphics;

public class Star {

    private float x;
    private float y;
    private float speed;
    private float size;
    private int opacity;

    public Star()
    {
        x = (float) (Math.random() * Main.getScreenWidth());
        y = (float) (Math.random() * Main.getScreenHeight());
        size = (float) (Math.random() * 6);
        speed = (size/6) * 2;
        opacity = (int)(255 * (size/6));
    }

    public void update()
    {
        x -= speed;
        y += speed;

        if (x < 0)
        {
            x = Main.getScreenWidth() + 10;
        }
        if (y > Main.getScreenHeight())
        {
            y = -10;
        }
    }

    public void render(Graphics g)
    {
        g.setColor(new Color(255, 255, 255, opacity));
        g.fillOval(x, y, size, size);
    }

}