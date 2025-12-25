package core.button;


import core.gameStates.Game;
import core.media.Images;

import core.gameStates.Main;
import org.newdawn.slick.state.StateBasedGame;

public class LeaveGameButton extends Button{
    Game game;
    StateBasedGame sbg;

    public LeaveGameButton(Game game, StateBasedGame sbg)
    {
        super((int)(20-3.5) * Main.GRID_CELL_SIZE, 15 * Main.GRID_CELL_SIZE);
        this.sbg = sbg;
        this.game = game;
        text = "LEAVE GAME";
        sheet = Images.smallButton;
        image = sheet.getSubImage(0, 0);
        w = image.getWidth();
        h = image.getHeight();
    }
    public void onClick()
    {
        System.exit(0);
    }


}
