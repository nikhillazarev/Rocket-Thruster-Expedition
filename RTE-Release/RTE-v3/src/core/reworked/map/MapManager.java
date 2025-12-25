package core.reworked.map;

import core.gameStates.Game;
import core.reworked.gameObjects.Entity;
import core.reworked.gameObjects.GameEntity;
import core.reworked.gameObjects.Portal;
import core.reworked.gameObjects.PowerUp;
import org.newdawn.slick.GameContainer;
import org.newdawn.slick.Graphics;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

import static core.gameStates.End.gc;

public class MapManager {

    private static ArrayList<Chunk> chunks = new ArrayList<>();
    private boolean shouldAddChunk = false;
    private boolean shouldResetChunks = false;
    private static File upcomingChunks = Game.spaceNormalChunks;
    private String level;
    private static boolean tutorial = false;
    private boolean tutorialLevelCompleted = false;

    // Tutorial specific tracking
    private ArrayList<Integer> tutorialChunkOrder = new ArrayList<>();
    public static ArrayList<PowerUp> powerUps = new ArrayList<>();
    private int currentTutorialIndex = 0;

    public MapManager(String level) {
        this.level = level;

        if (tutorial) {
            loadTutorialChunkOrder();
        }

        // Starting chunks
        addNewBlankChunk(0);
        addNewBlankChunk(1);
        addInitialChunk(2);

        tutorialLevelCompleted = false;
    }

    public void render(Graphics g) {
        for (Chunk chunk : chunks) {
            chunk.render(g);
        }
    }

    public void update() {
        updateChunks(gc);
        int randomNumber = (int) (Math.random() * 850) + 1;
        if (randomNumber == 1)
        {
            powerUps.add(new PowerUp(level));
        }
        for(int i = 0; i < powerUps.size(); i++)
        {
            if(powerUps.get(i).shouldBeRemoved())
            {
                PowerUp.removePowerUpFromScreen(powerUps.get(i));
                powerUps.remove(i);
            }
        }
    }
    public static ArrayList<PowerUp> getPowerUps()
    {
        return powerUps;
    }


    public static void clearPowerUps()
    {
        powerUps.clear();
    }

    public static ArrayList<Chunk> getChunks() {
        return chunks;
    }

    public Portal getOtherPortal(Chunk chunk, Entity portal)
    {
        for (GameEntity entity : chunk.getEntities())
        {
            if(entity.getClass() == Portal.class && !entity.equals(portal))
            {
                return (Portal) entity;
            }
        }
        System.out.println("no other portal found");
        return null;
    }

    public static void setUpcomingChunks(File chunkFile) {
        upcomingChunks = chunkFile;
    }

    private void addNewChunk(int chunkStatus) {
        if (tutorial) {
            if (tutorialChunkOrder.isEmpty()) return;

            if (currentTutorialIndex >= tutorialChunkOrder.size()) {
                currentTutorialIndex = 0;
            }

            int chunkNum = tutorialChunkOrder.get(currentTutorialIndex++);
            chunks.add(new Chunk(chunkNum, chunkStatus, upcomingChunks, level));
        } else {
            chunks.add(new Chunk(randomChunkNum(), chunkStatus, upcomingChunks, level));
        }
    }

    private void addNewBlankChunk(int chunkStatus) {
        chunks.add(new Chunk(0, chunkStatus, upcomingChunks, level));
    }

    private void addInitialChunk(int chunkStatus) {
        if (tutorial && !tutorialChunkOrder.isEmpty()) {
            int chunkNum = tutorialChunkOrder.get(currentTutorialIndex++);
            chunks.add(new Chunk(chunkNum, chunkStatus, upcomingChunks, level));
        } else {
            addNewChunk(chunkStatus);
        }
    }

    private int numOfChunks() {
        int rows = 0;
        try {
            Scanner scan = new Scanner(upcomingChunks);
            while (scan.hasNextLine()) {
                rows++;
                scan.nextLine();
            }
            scan.close();
        } catch (FileNotFoundException e) {
            System.out.println("Cannot read chunk file.");
        }
        return (rows / 13) - 1;
    }

    private void resetChunks() {
        addNewBlankChunk(0);
        addNewBlankChunk(1);
        addInitialChunk(2);
    }

    public void shouldRestChunks() {
        shouldResetChunks = true;
    }

    private int randomChunkNum() {
        return (int)(Math.random() * numOfChunks()) + 1;
    }

    public void clearChunks() {
        chunks.clear();
    }

    private void updateChunks(GameContainer gc) {
        Chunk chunkToRemove = null;
        for (Chunk chunk : chunks) {
            chunk.update(gc);
            if (chunk.passedScreen()) {
                shouldAddChunk = true;
                chunk.chunkCompleted();
                chunkToRemove = chunk;
            }
        }

        if (shouldAddChunk) {
            if (!tutorial || (tutorial && !tutorialLevelCompleted)) {
                addNewChunk(2);
                System.out.println("NEW CHUNK ADDED");
            }
            shouldAddChunk = false;
        }

        if (chunkToRemove != null) {
            chunks.remove(chunkToRemove);
        }

        if (shouldResetChunks) {
            chunks.clear();
            resetChunks();
            shouldResetChunks = false;
        }
    }

    private void loadTutorialChunkOrder() {
        tutorialChunkOrder.clear();
        int totalChunks = numOfChunks();
        for (int i = 1; i <= totalChunks; i++) {
            tutorialChunkOrder.add(i);
        }
    }

    public static void setAsTutorial() {
        tutorial = true;
        upcomingChunks = Game.turtorialLevelChunks;
    }

    public static void setAsNormal() {
        tutorial = false;
        upcomingChunks = Game.spaceNormalChunks;
    }

    public boolean tutorialComplete() {
        return tutorialLevelCompleted;
    }

    public static boolean isTutorial()
    {
        return  tutorial;
    }
}
