package core.background;

import org.newdawn.slick.Graphics;

import java.util.ArrayList;

public class StarBackground {

    ArrayList<Star> stars;

    public StarBackground()
    {
        stars = new ArrayList<Star>();

        for (int i = 0; i < 600; i ++)
        {
            stars.add(new Star());
        }
    }

    public void update()
    {
        for (Star star : stars)
        {
            star.update();
        }
    }

    public void render(Graphics g)
    {
        for (Star star : stars)
        {
            star.render(g);
        }
    }


}