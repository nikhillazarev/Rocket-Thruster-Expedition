package core.button;

import core.gameStates.Game;
import core.media.Images;

import core.gameStates.Main;
import org.newdawn.slick.state.StateBasedGame;
public class SpaceLevelButton extends Button{


    Game game;
    StateBasedGame sbg;


    public SpaceLevelButton(Game game, StateBasedGame sbg)
    {
        super((int) ((20.0 - 13.5) * Main.GRID_CELL_SIZE), 12 * Main.GRID_CELL_SIZE);
        this.sbg = sbg;
        this.game = game;
        image = Images.spaceButton;
        w = image.getWidth();
        h = image.getHeight();
    }
    public void onClick()
    {
        Game.setLevel("space");
        sbg.enterState(Main.GAME_ID);
    }
}
