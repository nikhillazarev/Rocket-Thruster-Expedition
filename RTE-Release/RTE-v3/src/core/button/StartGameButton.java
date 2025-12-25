package core.button;

import core.gameStates.Game;
import core.gameStates.Main;
import core.media.Fonts;
import core.media.Images;
import core.media.Sounds;
import org.newdawn.slick.state.StateBasedGame;


public class StartGameButton extends Button {

    Game game;
    StateBasedGame sbg;


    public StartGameButton(Game game, StateBasedGame sbg) {
        super((int) ((Main.GRID_CELLS_WIDTH/2) *(Main.GRID_CELL_SIZE) - 5.5 * (Main.GRID_CELL_SIZE)), 17 * Main.GRID_CELL_SIZE);
        this.sbg = sbg;
        this.game = game;
        font = Fonts.big;
        text = "START GAME";
        sheet = Images.largeButton;
        image = sheet.getSubImage(3, 0);
        w = image.getWidth();
        h = image.getHeight();
        animate = true;
    }

    public void onClick() {
        sbg.enterState(Main.SELECTLEVEL_ID);
        Sounds.click.play();
    }
}