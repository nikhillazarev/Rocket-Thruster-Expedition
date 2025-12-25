package core.button;


import core.gameStates.Game;
import core.media.Images;

import core.gameStates.Main;
import org.newdawn.slick.state.StateBasedGame;
public class MarsLevelButton extends Button {
    Game game;
    StateBasedGame sbg;


    public MarsLevelButton(Game game, StateBasedGame sbg)
    {
        super((int) (20.5 * Main.GRID_CELL_SIZE), 12 * Main.GRID_CELL_SIZE);
        this.sbg = sbg;
        this.game = game;
        image = Images.marsButton;
        w = image.getWidth();
        h = image.getHeight();
    }
    public void onClick()
    {
        Game.setLevel("mars");
        sbg.enterState(Main.GAME_ID);
    }
}
