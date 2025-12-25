package core.button;

import core.gameStates.Game;
import core.gameStates.Main;
import core.gameStates.Shop;
import core.media.Fonts;
import core.media.Images;
import org.newdawn.slick.state.StateBasedGame;

public class BackToSelectionScreen extends Button{

    Game game;
    StateBasedGame sbg;

    public BackToSelectionScreen(Game game, StateBasedGame sbg)
    {
        super((int) (.5 *Main.GRID_CELL_SIZE), (int) (.5 *Main.GRID_CELL_SIZE));
        image = Images.backArrow;
        w = image.getWidth();
        h = image.getHeight();
        font = Fonts.small;
        this.game = game;
        this.sbg = sbg;

    }
    public void onClick()
    {
        sbg.enterState(Shop.getPreviouseState());
    }

}
