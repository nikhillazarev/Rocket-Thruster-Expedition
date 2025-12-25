package core.button;

import core.gameStates.Main;
import core.gameStates.Shop;
import core.media.Images;
import core.media.Sounds;
import core.reworked.Player;
import org.newdawn.slick.state.StateBasedGame;

public class EnterShopButton extends Button{
    Shop shop;
    StateBasedGame sbg;
    Player player;

    public EnterShopButton(Shop shop, StateBasedGame sbg)
    {
        super((int) (20.5 * Main.GRID_CELL_SIZE), (int) (9.5 * Main.GRID_CELL_SIZE));
        this.sbg = sbg;
        this.shop = shop;
        sheet = Images.smallButton;
        image = sheet.getSubImage(2,0);
        w = image.getWidth();
        h = image.getHeight();
        text = "ENTER SHOP";

    }
    public void onClick()
    {
        Shop.setPreviouseState(Main.SELECTLEVEL_ID);
        sbg.enterState(Main.SHOP_ID);
        Sounds.click.play();
    }

}
