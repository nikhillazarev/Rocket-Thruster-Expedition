package core.button;


import core.gameStates.Game;
import core.gameStates.Main;
import core.gameStates.Tutorial;
import core.media.Images;
import org.newdawn.slick.state.StateBasedGame;

public class PlayTutorialLevelButton extends Button{
    Game game;
    StateBasedGame sbg;

    public PlayTutorialLevelButton(Game game, StateBasedGame sbg)
    {
        super((int) (14.5 * Main.GRID_CELL_SIZE), (int) (14.5 * Main.GRID_CELL_SIZE));
        this.sbg = sbg;
        this.game = game;
        text = "PLAY TUTORIAL LEVEL";
        sheet = Images.largeButton;
        image = sheet.getSubImage(0, 0);
        w = image.getWidth();
        h = image.getHeight();
    }
    public void onClick()
    {
        Tutorial.unPause();
    }

}