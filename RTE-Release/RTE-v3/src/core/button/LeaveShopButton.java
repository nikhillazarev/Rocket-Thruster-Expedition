package core.button;

import core.gameStates.Main;
import core.gameStates.SelectLevel;
import core.gameStates.Shop;
import core.media.Images;
import core.media.Sounds;
import core.reworked.Player;
import org.newdawn.slick.state.StateBasedGame;

public class LeaveShopButton extends Button{
    SelectLevel selectLevel;
    StateBasedGame sbg;
    Player player;
    private int prevState;

    public LeaveShopButton(SelectLevel selectLevel, StateBasedGame sbg)
    {
        super((int) ((20 - 3.5) * Main.GRID_CELL_SIZE), 19 * Main.GRID_CELL_SIZE);
        this.selectLevel = selectLevel;
        this.prevState = prevState;
        this.sbg =sbg;
        sheet = Images.smallButton;
        image = sheet.getSubImage(1,0);
        w = image.getWidth();
        h = image.getHeight();
        text = "LEAVE SHOP";
    }
    public void onClick()
    {
        sbg.enterState(Shop.getPreviouseState());
        Sounds.click.play();
    }



}
