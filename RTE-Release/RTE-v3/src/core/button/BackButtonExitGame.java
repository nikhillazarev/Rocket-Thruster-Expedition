package core.button;

import core.gameStates.Game;
import core.gameStates.Main;
import core.media.Fonts;
import core.media.Images;
import core.reworked.managers.MessageManager;
import org.newdawn.slick.state.StateBasedGame;

public class BackButtonExitGame extends Button{


    Game game;
    StateBasedGame sbg;

    public BackButtonExitGame(Game game, StateBasedGame sbg)
    {
        super((int) (.5 *Main.GRID_CELL_SIZE), (int) (.5 *Main.GRID_CELL_SIZE));
        image = Images.backArrow;
        w = image.getWidth();
        h = image.getHeight();
        font = Fonts.tiny;
        text = "MENU";
        this.game = game;
        this.sbg = sbg;
    }

    protected void mouseOverAction() {
        MessageManager.showOnly("Back to selection screen, ends round.");
    }

    public void onClick()
    {
        sbg.enterState(Main.SELECTLEVEL_ID);
    }

}
