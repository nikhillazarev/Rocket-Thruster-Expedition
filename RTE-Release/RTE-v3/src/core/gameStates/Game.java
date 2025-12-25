package core.gameStates;

//import core.Entity.Player;
import core.button.BackButtonExitGame;
import core.button.EnterShopButtonGame;
import core.button.PauseButton;
import core.reworked.itemBars.ItemBar;
import core.media.Fonts;
import core.reworked.*;
import core.reworked.gameObjects.GameEntity;

import core.background.StarBackground;
import core.reworked.gameObjects.PowerUp;
import core.reworked.managers.MessageManager;
import core.reworked.map.Chunk;
import core.reworked.map.MapManager;
import org.newdawn.slick.*;
import org.newdawn.slick.state.BasicGameState;
import org.newdawn.slick.state.StateBasedGame;

import javax.sound.sampled.UnsupportedAudioFileException;
import java.io.File;
import java.io.IOException;

public class Game extends BasicGameState {
	private int id;
	private StarBackground background;

	public Game(int id) {
		this.id = id;
	}

	public int getID() {
		return id;
	}

	private static Player player;
	private static MapManager mapManager;
	private static Hearts hearts;
	private static ItemBar itemBar;
	private static boolean pause;
	private BackButtonExitGame backButtonExit;
	private EnterShopButtonGame enterShopButton;
	private PauseButton pauseButton;
	private static boolean exitedFromShop = false;

	private static boolean shouldBeJetPackChunks;

	private static String level  = "space";

	public static File spaceJetpackChunks = new File("maps/spaceJetpackChunks.txt");
	public static File spaceNormalChunks = new File("maps/spaceNormalChunks.txt");
	public static File marsJetpackChunks = new File("maps/marsJetpackChunks.txt");
	public static File marsNormalChunks = new File("maps/marsNormalChunks.txt");
	public static File turtorialLevelChunks = new File("maps/tutorialLevelChunks.txt");


	public void init(GameContainer gc, StateBasedGame sbg) throws SlickException {
		// This code happens when you enter a game state for the *first time.*
		MapManager.setAsNormal();
		pause = false;
		player = new Player();
		background = new StarBackground();
		shouldBeJetPackChunks = false;
		itemBar = new ItemBar();
		mapManager = new MapManager(level);
		hearts = new Hearts((int) (Main.GRID_CELL_SIZE * .5), (int) (2.25 * Main.GRID_CELL_SIZE));
		backButtonExit = new BackButtonExitGame(new Game(id), sbg);
		enterShopButton = new EnterShopButtonGame(new Shop(id), sbg);
		pauseButton = new PauseButton(new Game(id), sbg);
	}

	public void update(GameContainer gc, StateBasedGame sbg, int delta) throws SlickException {
		setFiles();
		if(!pause)
		{

			if(player.getLives() > 0) {
				background.update();
				mapManager.update();
				player.update(gc, mapManager.getChunks());
				hearts.update();
				updatePowerUps();
			}
			else
			{
				sbg.enterState(Main.END_ID);
			}
		}
		if(pause) {
			Main.musicManager.pauseCurrentMusic();
		}
		else
		{
			Main.musicManager.unpauseCurrentMusic();
		}
		MessageManager.update();
		enterShopButton.update(gc);
		backButtonExit.update(gc);
		pauseButton.update(gc);
	}

	public void render(GameContainer gc, StateBasedGame sbg, Graphics g) throws SlickException {

			background.render(g);
			renderGroundFill(g);
			mapManager.render(g);
			player.render(g);
			hearts.render(g);
			itemBar.render(g);
			Main.grid.render(g);
			MessageManager.render(g);
			renderPowerUps(g);

			g.setColor(Color.white);
			g.setFont(Fonts.small);
			g.drawString("SCORE: " + player.getScore(), (float) (.5 * Main.GRID_CELL_SIZE), (float) (3.75 *Main.GRID_CELL_SIZE));
			g.drawString("COINS: "+ Main.coinScore.getCoins(), (float) (.5 * Main.GRID_CELL_SIZE), (float) (4 *Main.GRID_CELL_SIZE) + Fonts.small.getHeight());
			g.drawString("SPEED: " + GameEntity.getPercentSpeedIncrease() + "%", (float) (.5 * Main.GRID_CELL_SIZE), (float) (4.25 *Main.GRID_CELL_SIZE) + Fonts.small.getHeight() * 2);
			if(pause)
			{
				g.setColor(new Color(0, 0, 0, 150));
				g.fillRect(0, 0, Main.getScreenWidth(), Main.getScreenHeight());
				g.setColor(Color.white);
				g.setFont(Fonts.medium);
				g.drawString("PAUSED: hit 'P' on your keyboard to resume, or press pause button.", Main.getScreenWidth()/2 - Fonts.medium.getWidth("PAUSED: hit 'P' on your keyboard to resume, or press pause button.")/2, Main.getScreenHeight()/2 - Fonts.medium.getHeight()/2);
			}
		backButtonExit.render(g, gc);
		enterShopButton.render(g, gc);
		pauseButton.render(g, gc);
	}

	public static Player getPlayer()
	{
		return player;
	}

	public static MapManager getMapManager()
	{
		return mapManager;
	}

	public void enter(GameContainer gc, StateBasedGame sbg) throws SlickException {
		// This code happens when you enter a gameState.
		if(exitedFromShop == false) {
			MapManager.setAsNormal();
			shouldBeJetPackChunks = false;
			player = new Player();
			MapManager.clearPowerUps();
			mapManager.clearChunks();
			mapManager = new MapManager(level);
			GameEntity.setxShift(GameEntity.MAX_X_SHIFT);
			hearts = new Hearts((int) (Main.GRID_CELL_SIZE * .5), (int) (2.25 * Main.GRID_CELL_SIZE));
			pause = false;
		}
		restExitSatus();
		try {
			Main.musicManager.setGameState(Game.this);
		} catch (UnsupportedAudioFileException e) {
			throw new RuntimeException(e);
		} catch (IOException e) {
			throw new RuntimeException(e);
		}
	}

	public static void playerExitedFromShop()
	{
		exitedFromShop = true;
	}
	public static void restExitSatus()
	{
		exitedFromShop = false;
	}

	public void leave(GameContainer gc, StateBasedGame sbg) {
		// This code happens when you leave a gameState.
		boolean beatHighScore = false;

		if (level.equals("mars")) {
				int prevScore = Main.marsLevelHighScore.getHighScore();
				Main.marsLevelHighScore.addScore(player.getScore());
				Main.marsLevelHighScore.saveToFile();
				int newScore = Main.marsLevelHighScore.getHighScore();
				if(prevScore < newScore)
				{
					beatHighScore = true;
				}
			}
			if (level.equals("space")) {
				int prevScore = Main.spaceLevelHighScore.getHighScore();
				Main.spaceLevelHighScore.addScore(player.getScore());
				Main.spaceLevelHighScore.saveToFile();
				int newScore = Main.spaceLevelHighScore.getHighScore();
				if(prevScore < newScore)
				{
					beatHighScore = true;
				}
			}
			if (beatHighScore) End.didBeatHighScore();
			else End.didNotBeatHighScore();

	}

	public void keyPressed(int key, char c) {
		if(key == Input.KEY_P)
		{
			pause = !pause;
		}
		if(key == Input.KEY_L)
		{
			for (Chunk chunk : MapManager.getChunks())
			{
				chunk.setChunkLable();
			}
		}
	}

	public void mousePressed(int button, int x, int y) {
		// This code happens every time the user presses the mouse
		backButtonExit.mousePressed(x, y);
		enterShopButton.mousePressed(x, y);
		pauseButton.mousePressed(x,y);
	}

	public static String getLevel()
	{
		return level;
	}

	public static void setLevel(String string)
	{
		level = string;
	}

	private void renderGroundFill(Graphics g)
	{
		g.setColor(new Color(200, 200, 200));
		g.fillRect(0, (int) player.Y_ON_GROUND, Main.getScreenWidth(), Main.CELL_SIZE);
	}

	public static void pauseGame()
	{
		if(pause == false)
		{
			pause = true;
		}

	}

	public static void setShouldBeJetPackChunks(boolean yesOrNo)
	{
		shouldBeJetPackChunks = yesOrNo;
	}

	private void setFiles()
	{
		if(level.equals("mars"))
		{
			if(shouldBeJetPackChunks) {
				MapManager.setUpcomingChunks(marsJetpackChunks);
			}
			else {
				MapManager.setUpcomingChunks(marsNormalChunks);
			}
		}
		if(level.equals("space"))
		{
			if(shouldBeJetPackChunks)
			{
				MapManager.setUpcomingChunks(spaceJetpackChunks);
			}
			else {
				MapManager.setUpcomingChunks(spaceNormalChunks);
			}
		}
	}

	private void updatePowerUps()
	{
		for(PowerUp powerUp : MapManager.getPowerUps())
		{
			powerUp.update();
		}
	}

	private void renderPowerUps(Graphics g)
	{
		for(PowerUp powerUp : MapManager.getPowerUps())
		{
			powerUp.render(g);
		}
	}

	public static boolean isPaused()
	{
		return pause;
	}
	public static void changePauseStatus()
	{
		pause = !pause;
	}
}