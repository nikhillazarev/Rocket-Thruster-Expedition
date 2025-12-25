package core.gameStates;

import core.button.Button;
import core.button.StartGameButton;
import core.media.Images;
import core.background.StarBackground;
import core.reworked.highScore.SpaceLevelHighScore;
import core.reworked.managers.MessageManager;
import org.newdawn.slick.GameContainer;
import org.newdawn.slick.Graphics;
import org.newdawn.slick.SlickException;
import org.newdawn.slick.state.BasicGameState;
import org.newdawn.slick.state.StateBasedGame;

import javax.sound.sampled.UnsupportedAudioFileException;
import java.io.IOException;


public class Title extends BasicGameState {

    private StateBasedGame sbg;
    private int id;
    public SpaceLevelHighScore spaceLevelHighScore;

    private Button startGameButton;
    private StarBackground backround;

    public Title(int id) {
        this.id = id;
    }

    public int getID() {
        return id;
    }

    public void init(GameContainer gc, StateBasedGame sbg) throws SlickException {
        // This code happens when you enter a game state for the *first time.*
        this.sbg = sbg;

        backround = new StarBackground();
        startGameButton = new StartGameButton(new Game(id), sbg);



    }

    public void update(GameContainer gc, StateBasedGame sbg, int delta) throws SlickException {
        // This updates your game's logic every frame.  NO DRAWING.

        backround.update();
        startGameButton.update(gc);
        MessageManager.update();
    }

    public void render(GameContainer gc, StateBasedGame sbg, Graphics g) throws SlickException {
        // This code renders shapes and images every frame.

        backround.render(g);
        g.drawImage(Images.titleName, 2* Main.GRID_CELL_SIZE, 4 * Main.GRID_CELL_SIZE);
        startGameButton.render(g, gc);
        MessageManager.render(g);
        Main.grid.render(g);
    }

    public void enter(GameContainer gc, StateBasedGame sbg) throws SlickException {
        // This code happens when you enter a gameState.
        try {
            Main.musicManager.setGameState(Title.this);
        } catch (UnsupportedAudioFileException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void leave(GameContainer gc, StateBasedGame sbg) {
        // This code happens when you leave a gameState.

    }

    public void keyPressed(int key, char c) {
        // This code happens every time the user presses a key

//        sbg.enterState(Main.SELECTLEVEL_ID);
    }

    public void mousePressed(int button, int x, int y) {
        // This code happens every time the user presses the mouse

        startGameButton.mousePressed(x, y);
    }
}