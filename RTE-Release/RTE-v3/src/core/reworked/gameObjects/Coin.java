package core.reworked.gameObjects;

import core.gameStates.Game;
import core.gameStates.Main;
import core.media.Images;
import core.reworked.upgrades.Magnet;

public class Coin extends GameEntity {

    float playerXDistance;
    float playerYDistance;
    float magnetStrength;
    float magnetRange;

    public Coin(int x, int y, String level)
    {
        super(x, y, level);
        sheet = Images.coin;
        image = sheet.getSubImage(0, 0);

        //finds distance between coin and player
        playerXDistance = Game.getPlayer().x - this.x;
        playerYDistance = Game.getPlayer().y - this.y;
        magnetStrength = 5f;
        magnetRange = 1000;

        //puts coin center of cell
        setWH();
        xPosShift = (int) ((Main.CELL_SIZE - width)/2);
        yPosShift = (int) ((Main.CELL_SIZE - width)/2);
    }

    public void update()
    {
        super.update();
        setImage();

        //magnet
        playerXDistance = Game.getPlayer().x - this.x;
        playerYDistance = Game.getPlayer().y - this.y;

        if(Game.getPlayer().hasUpgrade(Magnet.class))
        {
            //only pull when in a certain range
            if(Math.abs(playerXDistance) < magnetRange)
            {
                x += playerXDistance/300 * magnetStrength;
                y += playerYDistance/300 * magnetStrength;
            }
        }
    }

    private void setImage()
    {
        int rowLength = 6;
        int fps = 7;

        if (frameTimer % fps == 0) {
            curCol = (curCol + 1) % rowLength;
            frameTimer = 0;
        }
        if (curCol >= 0 && curCol < rowLength) {
            image = sheet.getSubImage(curCol, 0);
        }
        frameTimer++;
    }
}
