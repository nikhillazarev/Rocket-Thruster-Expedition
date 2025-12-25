package core.button;

import core.gameStates.Main;
import core.gameStates.Shop;
import core.media.Images;
import core.media.Sounds;
import core.reworked.map.MapManager;
import core.reworked.managers.MessageManager;
import core.reworked.Player;
import org.newdawn.slick.state.StateBasedGame;

public class EnterTutorialLevelButton extends Button{
    Shop shop;
    StateBasedGame sbg;
    Player player;

    public EnterTutorialLevelButton(Shop shop, StateBasedGame sbg)
    {
        super((int) ((20 - 7.5) * Main.GRID_CELL_SIZE), (int) (9.5 * Main.GRID_CELL_SIZE));
        this.sbg = sbg;
        this.shop = shop;
        sheet = Images.smallButton;
        image = sheet.getSubImage(3,0);
        w = image.getWidth();
        h = image.getHeight();
        text = "TUTORIAL LEVEL";

    }


    protected void mouseOverAction() {
        MessageManager.showOnly("Practice on basic map, and learn controls.");
    }

    public void onClick()
    {
        MapManager.setAsTutorial();
        sbg.enterState(Main.TUTORIAL_ID);
        Sounds.click.play();
    }

}
