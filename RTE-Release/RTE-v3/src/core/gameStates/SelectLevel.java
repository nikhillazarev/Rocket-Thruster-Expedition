package core.gameStates;

import core.button.*;
import core.background.StarBackground;
import core.media.Fonts;
import core.media.Images;
import core.reworked.managers.MessageManager;
import org.newdawn.slick.*;
import org.newdawn.slick.state.BasicGameState;
import org.newdawn.slick.state.StateBasedGame;

import javax.sound.sampled.UnsupportedAudioFileException;
import java.io.IOException;


public class SelectLevel extends BasicGameState {
    private StateBasedGame sbg;
    private int id;

    private SpaceLevelButton spaceLevelButton;
    private MarsLevelButton marsLevelButton;
    private EnterShopButton enterShopButton;
    private EnterTutorialLevelButton enterTutorialLevelButton;
    private BackToTileScreen backButton;
    private LeaveGameButton2 leaveGameButton;
    private StarBackground backround;

    public SelectLevel(int id)
    {
        this.id = id;
    }
    public int getID()
    {
        return id;
    }
    public void init(GameContainer gc, StateBasedGame sbg) throws SlickException
    {
        this.sbg = sbg;
        backround = new StarBackground();
        spaceLevelButton = new SpaceLevelButton(new Game(id),sbg);
        marsLevelButton = new MarsLevelButton(new Game(id),sbg);
        enterShopButton = new EnterShopButton(new Shop(id),sbg);
        backButton = new BackToTileScreen(new Game(id),sbg);
        leaveGameButton = new LeaveGameButton2(new Game(id), sbg);
        enterTutorialLevelButton = new EnterTutorialLevelButton(new Shop(id),sbg);
    }
    public void render(GameContainer gc, StateBasedGame sbg, Graphics g) throws SlickException
    {
        backround.render(g);
        g.drawImage(Images.selectLevelWords, (Main.getScreenWidth() - Images.selectLevelWords.getWidth())/2, 70);
        spaceLevelButton.render(g,gc);
        marsLevelButton.render(g,gc);
        enterShopButton.render(g,gc);
        backButton.render(g, gc);
        leaveGameButton.render(g, gc);
        enterTutorialLevelButton.render(g, gc);
        MessageManager.render(g);


        g.setColor(Color.white);
        g.setFont(Fonts.small);
        if(4 * Main.GRID_CELL_SIZE - Fonts.small.getWidth("HIGH SCORE") >0) {
            g.drawString("HIGH SCORE", (float) (15 * Main.GRID_CELL_SIZE) + ((((4 * Main.GRID_CELL_SIZE) - Fonts.small.getWidth("HIGH SCORE")) / 2)), (float) (15.5 * Main.GRID_CELL_SIZE));
            g.drawString("HIGH SCORE", (float) (29 * Main.GRID_CELL_SIZE) + ((((4 * Main.GRID_CELL_SIZE) - Fonts.small.getWidth("HIGH SCORE")) / 2)), (float) (15.5 * Main.GRID_CELL_SIZE));
        }
        else
        {
            g.drawString("HIGH SCORE", (float) (15 * Main.GRID_CELL_SIZE), (float) (15.5 * Main.GRID_CELL_SIZE));
            g.drawString("HIGH SCORE", (float) (29 * Main.GRID_CELL_SIZE), (float) (15.5 * Main.GRID_CELL_SIZE));
        }
        g.setFont(Fonts.big);
        g.drawString(""+ Main.spaceLevelHighScore.getHighScore(), (float) (15 * Main.GRID_CELL_SIZE) + ((((4 * Main.GRID_CELL_SIZE) - Fonts.big.getWidth(""+Main.spaceLevelHighScore.getHighScore())) / 2)), (float) (16.15 * Main.GRID_CELL_SIZE));
        g.drawString(""+ Main.marsLevelHighScore.getHighScore(), (float) (29 * Main.GRID_CELL_SIZE) + ((((4 * Main.GRID_CELL_SIZE) - Fonts.big.getWidth(""+Main.marsLevelHighScore.getHighScore())) / 2)), (float) (16.15 * Main.GRID_CELL_SIZE));

        g.drawImage(Images.spaceCover, (float) (8 * Main.GRID_CELL_SIZE - .05 *Main.GRID_CELL_SIZE), (float) (15 * Main.GRID_CELL_SIZE + .15 * Main.GRID_CELL_SIZE));
        g.drawImage(Images.marsCover, (float) (22 * Main.GRID_CELL_SIZE - .05 *Main.GRID_CELL_SIZE), (float) (15 * Main.GRID_CELL_SIZE + .15 * Main.GRID_CELL_SIZE));

        Main.grid.render(g);
    }
    public void update(GameContainer gc, StateBasedGame stateBasedGame, int i) throws SlickException {
        backround.update();
        MessageManager.update();
        backButton.update(gc);
        marsLevelButton.update(gc);
        enterTutorialLevelButton.update(gc);
        enterShopButton.update(gc);
        spaceLevelButton.update(gc);
        leaveGameButton.update(gc);
    }

    public void enter(GameContainer gc, StateBasedGame sbg) throws SlickException
    {
        try {
            Main.musicManager.setGameState(SelectLevel.this);
        } catch (UnsupportedAudioFileException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    public void leave(GameContainer gc, StateBasedGame sbg)
    {
    }

    public void mousePressed(int button, int x, int y)
    {
        spaceLevelButton.mousePressed(x,y);
        marsLevelButton.mousePressed(x, y);
        enterShopButton.mousePressed(x,y);
        enterTutorialLevelButton.mousePressed(x, y);
        backButton.mousePressed(x, y);
        leaveGameButton.mousePressed(x, y);
    }



}