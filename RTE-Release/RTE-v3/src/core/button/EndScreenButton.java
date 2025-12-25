package core.button;


import core.gameStates.Game;
import core.media.Images;

import core.gameStates.Main;
import core.reworked.Player;
import org.newdawn.slick.state.StateBasedGame;

public class EndScreenButton extends Button {
    Game game;
    StateBasedGame sbg;
    Player player;


    public EndScreenButton(Game game, StateBasedGame sbg)
    {
        super((int) ((20.0 - 11.5) * Main.GRID_CELL_SIZE), (int) (((Main.GRID_CELLS_HEIGHT/2) - 3.5) * Main.GRID_CELL_SIZE));
        this.sbg = sbg;
        this.game = game;
        text = "MENU";
        sheet = Images.largeButton;
        image = sheet.getSubImage(1, 0);
        w = image.getWidth();
        h = image.getHeight();
    }
    public void onClick()
    {
        sbg.enterState(Main.SELECTLEVEL_ID);
    }
}