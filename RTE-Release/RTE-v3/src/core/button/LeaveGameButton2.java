package core.button;


import core.gameStates.Game;
import core.gameStates.Main;
import core.media.Images;
import org.newdawn.slick.state.StateBasedGame;

public class LeaveGameButton2 extends Button{
    Game game;
    StateBasedGame sbg;

    public LeaveGameButton2(Game game, StateBasedGame sbg)
    {
        super((int) (Main.getScreenWidth() - 7.5 * Main.GRID_CELL_SIZE), (int) (.5 * Main.GRID_CELL_SIZE));
        this.sbg = sbg;
        this.game = game;
        text = "LEAVE GAME";
        sheet = Images.smallButton;
        image = sheet.getSubImage(1, 0);
        w = image.getWidth();
        h = image.getHeight();
    }
    public void onClick()
    {
        System.exit(0);
    }

}