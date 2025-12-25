package core.button;

import core.gameStates.Game;
import core.gameStates.Main;
import core.gameStates.Shop;
import core.media.Images;
import core.media.Sounds;
import core.reworked.Player;
import org.newdawn.slick.state.StateBasedGame;

public class EnterShopButtonGame extends Button{
    Shop shop;
    StateBasedGame sbg;
    Player player;

    public EnterShopButtonGame(Shop shop, StateBasedGame sbg)
    {
        super((int) ( Main.getScreenWidth() - 7.5*Main.GRID_CELL_SIZE), (int) (.5 * Main.GRID_CELL_SIZE));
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
        Game.pauseGame();
        Game.playerExitedFromShop();
        Shop.setPreviouseState(Main.GAME_ID);
        sbg.enterState(Main.SHOP_ID);
        Sounds.click.play();
    }

}
