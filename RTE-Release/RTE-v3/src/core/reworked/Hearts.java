package core.reworked;

import core.gameStates.Game;
import core.gameStates.Main;
import core.media.Images;
import org.newdawn.slick.Graphics;
import org.newdawn.slick.Image;

public class Hearts {

    private int x;
    private int y;
    private int lives;
    private Image heart;
    private Image transparentHeart;
    private int spacing;
    private static int totalHeartSlots;

    public Hearts(int x, int y) {
        this.x = x;
        this.y = y;
        heart = Images.heart;
        transparentHeart = Images.heartTransparent;
        spacing = (int) (Main.GRID_CELL_SIZE * .15);
        totalHeartSlots = 3;
    }

    public void render(Graphics g) {
        for (int i = 0; i < totalHeartSlots; i++) {
            int drawX = x + i * (heart.getWidth() + spacing);

            if (i < lives) {
                g.drawImage(heart, drawX, y);
            } else {
                g.drawImage(transparentHeart, drawX, y);
            }
        }
    }

    public void update() {
        lives = Game.getPlayer().getLives();
    }

    public static void addHeartSlot() {
            totalHeartSlots++;
    }
}
