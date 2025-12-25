package core.reworked.gameObjects;

import core.gameStates.Game;
import core.gameStates.Main;
import core.media.Images;
import core.reworked.Player;
import core.reworked.upgrades.*;
import org.newdawn.slick.Graphics;
import org.newdawn.slick.Image;

import java.util.ArrayList;

public class PowerUp extends Entity {

    private boolean remove = false;
    private Upgrade powerUp;
    private Image icon;

    private static ArrayList<PowerUp> powerUpsOnScreen = new ArrayList<>();


    public PowerUp(String level) {
        Player player = Game.getPlayer();
        powerUp = player.availableUpgrade();
        powerUpsOnScreen.add(this);
        icon = powerUp.getImage(). getScaledCopy((int) (.8 * Main.CELL_SIZE), (int) (.8 * Main.CELL_SIZE));
        image = Images.upgradeBackground;
        velocityY = (float) (Math.random() * 4) + 4;
        velocityX = (float) (Math.random() * 4) + 4;
        xPosShift = (int) ((Main.CELL_SIZE - width) / 2);
        yPosShift = (int) ((Main.CELL_SIZE - width) / 2);
        width = image.getWidth();
        height = image.getHeight();
        x = (float) (Math.random() * (Main.getScreenWidth() - width - 4)) + 2;
        y = (float) (Math.random() * (Main.getScreenHeight() - height - 4)) + 2;
    }

    public void render(Graphics g) {
        if (timer <= 300) {
            g.drawImage(image, x, y);
            g.drawImage(icon, x + ((image.getWidth()-icon.getWidth())/2), y + ((image.getWidth()-icon.getWidth())/2));
        } else {
          if (timer % 10 == 0)
          {
              g.drawImage(image, x, y);
              g.drawImage(icon, x + ((image.getWidth()-icon.getWidth())/2), y + ((image.getWidth()-icon.getWidth())/2));
          }
        }
    }

    public void update() {
        if (x <= velocityY + 1 || x + width >= Main.getScreenWidth()) {
            velocityX *= -1;
        }
         if (y <= 0 || y + height >= Main.getScreenHeight()) {
             velocityY *= -1;
         }
         timer ++;
        x += velocityX;
        y += velocityY;

        if (timer > 400) {
            remove = true;
        }

    }

    public Upgrade getUpgrade()
    {
        return  powerUp;
    }

    public boolean shouldBeRemoved() {
        return remove;
    }

    public static void removePowerUpFromScreen(PowerUp powerUp)
    {
        powerUpsOnScreen.remove(powerUp);
    }

    public static boolean alreadyOnScreen(Class<? extends Upgrade> upgradeClass)
    {

        for(PowerUp powerUp : powerUpsOnScreen)
        {
            if(powerUp.getUpgrade().getClass() == upgradeClass)
            {
                return  true;
            }
        }
        return false;
    }

}
