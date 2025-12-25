package core.reworked.itemBars;

import core.gameStates.Game;
import core.reworked.upgrades.Upgrade;
import org.newdawn.slick.Color;
import org.newdawn.slick.Graphics;
import org.newdawn.slick.Image;

import java.util.ArrayList;

public class ShopItemBar {
    ArrayList<Upgrade> upgrades;
    public ShopItemBar()
    {
        upgrades  = Game.getPlayer().getUpgrades();
    }
    public void render(Graphics g)
    {
        ArrayList<Upgrade> upgrades = Game.getPlayer().getUpgrades();
        int baseX = 20;
        int baseY = 190;
        int spacing = 60;
        for(int i = 0; i < upgrades.size(); i++)
        {
            Upgrade upgrade = upgrades.get(i);

            g.setColor(Color.white);
            g.drawString("PURCHASED UPGRADES", baseX, 50);

            int y = baseY + i * spacing;
            Image img = upgrade.getImage();
            int imgWidth = img.getWidth();
            int imgHeight = img.getHeight();

            g.drawImage(img, baseX, y);
            g.drawString(upgrade.getName(), baseX + imgWidth + 10, y + (imgHeight / 2 - 10));
        }
    }


}
