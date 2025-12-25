package core.reworked.upgrades;

import core.gameStates.Game;
import org.newdawn.slick.Image;

public class Upgrade {

    protected int timer = 0;
    protected int maxTimer;
    protected String name;
    protected Image image;
    protected boolean isFirstUpgrade;


    public Upgrade()
    {
    }

    public void update()
    {
        if (timer == 0)
        {
            Game.getPlayer().getUpgrades().remove(this);
        }

        timer --;
    }
    public void setFirstUpgrade(boolean set)
    {
        isFirstUpgrade = set;
    }

    //accesors
    public int getTimer(){return timer;}
    public int getMaxTimer(){return maxTimer;}
    public String getName(){return name;}
    public Image getImage(){return image;}
    public boolean getFirstUpgrade()
    {
        return isFirstUpgrade;
    }

}
