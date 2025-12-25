package core.button;


import core.gameStates.Game;
import core.gameStates.Main;
import core.media.Images;
import org.newdawn.slick.GameContainer;
import org.newdawn.slick.state.StateBasedGame;

public class PauseButton extends Button{
    Game game;
    StateBasedGame sbg;

    public PauseButton(Game game, StateBasedGame sbg)
    {
        super((int) (Main.getScreenWidth() - (9 * Main.GRID_CELL_SIZE)), (int) (1 * Main.GRID_CELL_SIZE));
        this.sbg = sbg;
        this.game = game;
    }
    public void onClick()
    {
        Game.changePauseStatus();
    }

    public void update(GameContainer gc) {
        super.update(gc);
        if(Game.isPaused()) { image = Images.playButton;}
        else { image = Images.pauseButton;}
        w = image.getWidth();
        h = image.getHeight();
    }
}