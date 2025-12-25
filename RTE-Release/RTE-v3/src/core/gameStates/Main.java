package core.gameStates;

import core.media.Fonts;
import core.media.Images;
import core.media.Sounds;
import core.reworked.managers.MusicManager;
import core.reworked.map.Grid;
import core.reworked.highScore.CoinScore;
import core.reworked.highScore.MarsLevelHighScore;
import core.reworked.highScore.SpaceLevelHighScore;
import org.newdawn.slick.*;
import org.newdawn.slick.state.BasicGameState;
import org.newdawn.slick.state.StateBasedGame;

public class Main extends StateBasedGame
{
	public final static int FRAMES_PER_SECOND = 60;

	private static AppGameContainer appgc;

	public static final int GAME_ID  = 2;
	public static final int TITLE_ID  = 0;
	public static final int SELECTLEVEL_ID = 1;
	public static final int TUTORIAL_ID = 5;
	public static final int END_ID = 3;
	public static final int SHOP_ID = 4;

	public static int CELL_SIZE;
	public static int CELLS_WIDTH;
	public static int CELLS_HEIGHT;

	public static int GRID_CELL_SIZE;
	public static int GRID_CELLS_WIDTH;
	public static int GRID_CELLS_HEIGHT;

	private BasicGameState game;
	private BasicGameState title;
	private BasicGameState selectlevel;
	private BasicGameState tutorial;
	private BasicGameState end;
	private BasicGameState shop;

	public static CoinScore coinScore;
	public static MarsLevelHighScore marsLevelHighScore;
	public static SpaceLevelHighScore spaceLevelHighScore;
	public static Grid grid;
	public static Boolean showGrid = false;
	private static int previousStateID = -1;
	public static Sounds sounds;
	public static MusicManager musicManager;

	public Main(String name)
	{
		super(name);
		title = new Title(TITLE_ID);
		game = new Game(GAME_ID);
		selectlevel = new SelectLevel(SELECTLEVEL_ID);
		end  = new End(END_ID);
		shop = new Shop(SHOP_ID);
		tutorial = new Tutorial(TUTORIAL_ID);
		grid = new Grid();
		coinScore = new CoinScore();
		coinScore.loadCoins();
		marsLevelHighScore = new MarsLevelHighScore();
		marsLevelHighScore.loadScores();
		spaceLevelHighScore = new SpaceLevelHighScore();
		spaceLevelHighScore.loadScores();
		sounds = new Sounds();
		musicManager = new MusicManager();
	}

	public static int getScreenWidth()
	{
		return appgc.getScreenWidth();
	}


	public static int getScreenHeight()
	{
		return appgc.getScreenHeight();
	}

	public void keyPressed(int key, char c)
	{
		if (key == Input.KEY_G) {
			showGrid = !showGrid;
		}
		getCurrentState().keyPressed(key, c);
	}


	public void initStatesList(GameContainer gc) throws SlickException
	{
		Fonts.loadFonts();
		CELL_SIZE = getScreenWidth()/20;
		CELLS_WIDTH = getScreenWidth()/CELL_SIZE;
		CELLS_HEIGHT = getScreenHeight()/CELL_SIZE;

		GRID_CELL_SIZE = getScreenWidth()/40;
		GRID_CELLS_HEIGHT = getScreenHeight()/GRID_CELL_SIZE;
		GRID_CELLS_WIDTH = getScreenWidth()/GRID_CELL_SIZE;

		Images.loadImages();
		Sounds.loadSounds();
		addState(title);
		addState(game);
		addState(selectlevel);
		addState(end);
		addState(shop);
		addState(tutorial);
	}

	public static void main(String[] args)
	{
		try
		{
			appgc = new AppGameContainer(new Main("My First Project"));
			System.setProperty("org.lwjgl.opengl.Window.undecorated", "true");

			appgc.setDisplayMode(appgc.getScreenWidth(), appgc.getScreenHeight(), false);
			appgc.setTargetFrameRate(FRAMES_PER_SECOND);
			appgc.setVSync(true);
			appgc.start();

		}
		catch (SlickException e)
		{
			e.printStackTrace();
		}

	}
}