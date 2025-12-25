package core.button;




import core.gameStates.Game;
import core.gameStates.Main;
import core.media.Images;
import org.newdawn.slick.state.StateBasedGame;


public class PlayAgainButton extends Button {
    Game game;
    StateBasedGame sbg;


    public PlayAgainButton(Game game, StateBasedGame sbg) {
        super((int) (20.5 * Main.GRID_CELL_SIZE), (int) (((Main.GRID_CELLS_HEIGHT/2) - 3.5) * Main.GRID_CELL_SIZE));
        this.sbg = sbg;
        this.game = game;
        text = "PLAY AGAIN";
        sheet = Images.largeButton;
        image = sheet.getSubImage(2,0);
        w = image.getWidth();
        h = image.getHeight();
    }


    public void onClick() {
        if(Game.getLevel().equals("mars"))
        {
            sbg.enterState(Main.GAME_ID);
            Game.setLevel("mars");
        }
        if(Game.getLevel().equals("space"))
        {
            sbg.enterState(Main.GAME_ID);
            Game.setLevel("space");
        }
    }
}

