package core.gameStates;

import core.button.EndScreenButton;
import core.button.LeaveGameButton;
import core.background.StarBackground;
import core.button.PlayAgainButton;
import core.media.Fonts;
import core.reworked.managers.MessageManager;
import org.newdawn.slick.GameContainer;
import org.newdawn.slick.Graphics;
import org.newdawn.slick.SlickException;
import org.newdawn.slick.state.BasicGameState;
import org.newdawn.slick.state.StateBasedGame;

import javax.sound.sampled.UnsupportedAudioFileException;
import java.io.IOException;

public class End extends BasicGameState {
    private int id;
    public End(int id)
    {
        this.id = id;
    }
    public int getID()
    {
        return id;
    }
    public static GameContainer gc;
    StateBasedGame sbg;
    private EndScreenButton endScreenButton;
    private LeaveGameButton leaveGameButton;
    private PlayAgainButton playAgainButton;
    private StarBackground background;

    private static boolean beatHighScore;

    @Override
    public void init(GameContainer gameContainer, StateBasedGame stateBasedGame) throws SlickException
    {
        this.gc = gameContainer;
        this.sbg = stateBasedGame;
        gc.setShowFPS(false);
        background = new StarBackground();
        beatHighScore = true;
        leaveGameButton = new LeaveGameButton(new Game(id), sbg);
        endScreenButton = new EndScreenButton(new Game(id),sbg);
        playAgainButton = new PlayAgainButton(new Game(id), sbg);
    }
    @Override
    public void render(GameContainer gameContainer, StateBasedGame stateBasedGame, Graphics g)
    {
        background.render(g);
        leaveGameButton.render(g,gc);
        endScreenButton.render(g,gc);
        playAgainButton.render(g, gc);
        MessageManager.render(g);
        Main.grid.render(g);
        g.setFont(Fonts.medium);
        if(beatHighScore)
        {
            g.setFont(Fonts.medium);
            g.drawString("NICE JOB, you beat your high score.", (float) (20 * Main.GRID_CELL_SIZE - Fonts.medium.getWidth("NICE JOB, you beat your high score.")/2), (float) (12.25 * Main.GRID_CELL_SIZE));
        }
        else
        {
            g.drawString("WELL BETTER LUCK NEXT TIME, you did not beat your high score.", (float) (20 * Main.GRID_CELL_SIZE- Fonts.medium.getWidth("WELL BETTER LUCK NEXT TIME, you did not beat your high score.")/2), (float) (12.25 * Main.GRID_CELL_SIZE));
        }
    }
    public void update(GameContainer gameContainer, StateBasedGame stateBasedGame, int i) throws SlickException
    {
        background.update();
        MessageManager.update();
        endScreenButton.update(gc);
        leaveGameButton.update(gc);
        playAgainButton.update(gc);
    }
    public void keyPressed(int key, char c)
    {

    }
    public void mousePressed(int button, int x, int y)
    {
        leaveGameButton.mousePressed(x,y);
        endScreenButton.mousePressed(x,y);
        playAgainButton.mousePressed(x,y);
    }
    public void leave(GameContainer gc, StateBasedGame sbg) throws SlickException {

    }
    public void enter(GameContainer gc, StateBasedGame sbg)
    {
        try {
            Main.musicManager.setGameState(End.this);
        } catch (UnsupportedAudioFileException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


    public static void didBeatHighScore()
    {
        beatHighScore = true;
    }

    public static void didNotBeatHighScore()
    {
        beatHighScore = false;
    }






}