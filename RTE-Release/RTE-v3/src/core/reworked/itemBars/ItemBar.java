package core.reworked.itemBars;

import core.gameStates.Game;
import core.gameStates.Main;
import core.media.Fonts;
import core.reworked.upgrades.Upgrade;
import org.newdawn.slick.Color;
import org.newdawn.slick.Graphics;
import org.newdawn.slick.Image;

import java.util.ArrayList;

public class ItemBar {

    ArrayList<Upgrade> upgrades;

    public ItemBar()
    {
        upgrades = Game.getPlayer().getUpgrades();
    }

    public void render(Graphics g) {
        ArrayList<Upgrade> upgrades = Game.getPlayer().getUpgrades();
        int baseX = (int) (.5 * Main.GRID_CELL_SIZE);
        int baseY = (int) (7.5 * Main.GRID_CELL_SIZE);
        int spacing = (int) (.25 * Main.GRID_CELL_SIZE);

        for (int i = 0; i < upgrades.size(); i++) {
            Upgrade upgrade = upgrades.get(i);

            g.setColor(Color.white);
            g.setFont(Fonts.tiny);
            g.drawString("UPGRADES:", (float) baseX, (baseY - Fonts.tiny.getHeight("UPGRADES:") - (float)(.25 * Main.GRID_CELL_SIZE)));

            if (upgrade.getTimer() > 0) {
                int y = baseY + i  * spacing + (i * 2 * Main.GRID_CELL_SIZE);
                Image img = upgrade.getImage();
                int imgWidth = img.getWidth();
                int imgHeight = img.getHeight();
                float timerPercent = (float) upgrade.getTimer()/ upgrade.getMaxTimer();

                g.drawImage(img, baseX, y);
                g.drawString(upgrade.getName(),  (baseX + imgWidth + (float) (.25 * Main.GRID_CELL_SIZE)), y + (imgHeight / 2 - Fonts.tiny.getHeight(upgrade.getName())/2));


                g.setColor(new Color(255, 255, 255, 50));
                int width = (int) (1.5 * Main.GRID_CELL_SIZE);
                int height = (int) (.4 * Main.GRID_CELL_SIZE);

                g.fillRect(baseX + imgWidth + Fonts.tiny.getWidth(upgrade.getName()) + (float)(.5 * Main.GRID_CELL_SIZE), y + imgHeight/2 - height/2, width, height);

                if(timerPercent > .75f) { g.setColor(Color.green);}
                else if (timerPercent < .75f && timerPercent > .5f) {g.setColor(Color.yellow);}
                else if (timerPercent < .5f && timerPercent > .25f) {g.setColor(Color.orange);}
                else {g.setColor(Color.red);}
                g.fillRect(baseX + imgWidth + Fonts.tiny.getWidth(upgrade.getName()) + (float)(.5 * Main.GRID_CELL_SIZE), y + imgHeight/2 - height/2, width * timerPercent, height);
            }
        }
    }


}
