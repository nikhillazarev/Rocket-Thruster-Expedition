package core.gameStates;

//import core.Entity.Player;

import core.background.StarBackground;
import core.button.BackButtonExitGame;
import core.button.PlayTutorialLevelButton;
import core.media.Fonts;
import core.reworked.gameObjects.GameEntity;
import core.reworked.map.MapManager;
import core.reworked.managers.MessageManager;
import core.reworked.Player;
import org.newdawn.slick.*;
import org.newdawn.slick.state.BasicGameState;
import org.newdawn.slick.state.StateBasedGame;

import javax.sound.sampled.UnsupportedAudioFileException;
import java.io.File;
import java.io.IOException;

public class Tutorial extends BasicGameState {
	private int id;
	private StarBackground background;

	public Tutorial(int id) {
		this.id = id;
	}

	public int getID() {
		return id;
	}

	private static Player player;
	private static MapManager mapManager;
	private static boolean pause = true;
	private BackButtonExitGame backButtonExit;
	private PlayTutorialLevelButton playButton;

	private static String level = "space";

	public static File spaceJetpackChunks = new File("maps/spaceJetpackChunks.txt");
	public static File spaceNormalChunks = new File("maps/spaceNormalChunks.txt");
	public static File marsJetpackChunks = new File("maps/marsJetpackChunks.txt");
	public static File marsNormalChunks = new File("maps/marsNormalChunks.txt");
	public static File turtorialLevelChunks = new File("maps/marsNormalChunks.txt");


	public void init(GameContainer gc, StateBasedGame sbg) throws SlickException {
		// This code happens when you enter a game state for the *first time.*
		pause = true;
		player = new Player();
		background = new StarBackground();
		mapManager = new MapManager(level);
		MapManager.setAsTutorial();
		backButtonExit = new BackButtonExitGame(new Game(id), sbg);
		playButton = new PlayTutorialLevelButton(new Game(id), sbg);
	}

	public void update(GameContainer gc, StateBasedGame sbg, int delta) throws SlickException {
		if(!pause)
		{
				background.update();
				mapManager.update();
				player.update(gc, mapManager.getChunks());
		}
		if(pause)
		{
			playButton.update(gc);
		}
		MessageManager.update();
		backButtonExit.update(gc);
	}

	public void render(GameContainer gc, StateBasedGame sbg, Graphics g) throws SlickException {
			background.render(g);
			renderGroundFill(g);
			mapManager.render(g);
			player.render(g);
			Main.grid.render(g);
			MessageManager.render(g);

			if(pause)
			{
				g.setColor(new Color(0, 0, 0, 150));
				g.fillRect(0, 0, Main.getScreenWidth(), Main.getScreenHeight());
				g.setColor(Color.white);
				renderControls(g);
				playButton.render(g, gc);
			}
		backButtonExit.render(g, gc);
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
			player = new Player();
			mapManager.clearChunks();
			mapManager = new MapManager(level);
			MapManager.setAsTutorial();
			GameEntity.setxShift(GameEntity.MAX_X_SHIFT);
			pause = true;
		try {
			Main.musicManager.setGameState(Tutorial.this);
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
		if(key == Input.KEY_P)
		{
			pause = !pause;
		}
	}

	public void mousePressed(int button, int x, int y) {
		// This code happens every time the user presses the mouse
		backButtonExit.mousePressed(x, y);
		playButton.mousePressed(x, y);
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

	private void renderControls(Graphics g) {
		int screenWidth = Main.getScreenWidth();
		int screenHeight = Main.getScreenHeight();
		int spacing = (int)(0.25 * Main.GRID_CELL_SIZE);

		g.setFont(Fonts.medium);
		Font medium = Fonts.medium;
		Font small = Fonts.small;

		int totalHeight = 0;
		totalHeight += medium.getHeight("") + spacing;
		totalHeight += small.getHeight("") + spacing;
		totalHeight += small.getHeight("") + spacing;
		totalHeight += medium.getHeight("") + spacing;
		totalHeight += small.getHeight("") + spacing;
		totalHeight += small.getHeight("") + spacing;
		totalHeight += small.getHeight("") + spacing;
		totalHeight += medium.getHeight("");

		int startY = (screenHeight - totalHeight) / 2 - (2 * Main.GRID_CELL_SIZE);
		int y = startY;

		String line1 = "CONTROLS:";
		int x = (screenWidth - medium.getWidth(line1)) / 2;
		g.setFont(medium);
		g.drawString(line1, x, y);
		y += medium.getHeight("") + spacing;

		String line2 = "SPACE = jump and jetpack control (longer hold = further/longer jump)";
		x = (screenWidth - small.getWidth(line2)) / 2;
		g.setFont(small);
		g.drawString(line2, x, y);
		y += small.getHeight("") + spacing;

		String line3 = "'P' key = pause";
		x = (screenWidth - small.getWidth(line3)) / 2;
		g.drawString(line3, x, y);
		y += small.getHeight("") + spacing;

		String line4 = "OBJECTIVE:";
		x = (screenWidth - medium.getWidth(line4)) / 2;
		g.setFont(medium);
		g.drawString(line4, x, y);
		y += medium.getHeight("") + spacing;

		String line5 = "1) Navigate through the map avoiding damaging obstacles.";
		x = (screenWidth - small.getWidth(line5)) / 2;
		g.setFont(small);
		g.drawString(line5, x, y);
		y += small.getHeight("") + spacing;

		String line6 = "2) On your way collect coins to purchase upgrades in the store, or gather them on the screen.";
		x = (screenWidth - small.getWidth(line6)) / 2;
		g.drawString(line6, x, y);
		y += small.getHeight("") + spacing;

		String line7 = "3) Your score is calculated based on time alive and amount of coins you collected in that round.";
		x = (screenWidth - small.getWidth(line7)) / 2;
		g.drawString(line7, x, y);
		y += small.getHeight("") + spacing;

		String line8 = "UNPAUSE TO PRACTICE BEFORE YOU START A REAL GAME";
		x = (screenWidth - medium.getWidth(line8)) / 2;
		g.setFont(medium);
		g.drawString(line8, x, y);
	}

	public static void unPause() {
		if (pause) {
			pause = false;
		}
	}
}