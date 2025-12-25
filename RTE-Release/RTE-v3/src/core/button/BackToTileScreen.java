package core.button;

import core.gameStates.Game;
import core.gameStates.Main;
import core.media.Fonts;
import core.media.Images;
import core.media.Sounds;
import org.newdawn.slick.state.StateBasedGame;

public class BackToTileScreen extends Button{

    Game game;
    StateBasedGame sbg;

    public BackToTileScreen(Game game, StateBasedGame sbg)
    {
        super((int) (.5 *Main.GRID_CELL_SIZE), (int) (.5 *Main.GRID_CELL_SIZE));
        image = Images.backArrow;
        w = image.getWidth();
        h = image.getHeight();
        font = Fonts.tiny;
        this.game = game;
        this.sbg = sbg;
    }
    public void onClick()
    {
        sbg.enterState(Main.TITLE_ID);
        Sounds.click.play();
    }

}
