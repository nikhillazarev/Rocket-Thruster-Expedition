package core.reworked.managers;

import core.gameStates.Game;
import core.gameStates.Main;
import org.newdawn.slick.state.BasicGameState;

import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;




public class MusicManager {

    private BasicGameState gameState;
    private Clip clip;

    public MusicManager()
    {

    }
    public void setGameState(BasicGameState newState) throws UnsupportedAudioFileException, IOException {
        if(newState != gameState)
        {
            gameState = newState;
        }
        playGameStateMusic(gameState);
    }
    public void playGameStateMusic(BasicGameState game) throws UnsupportedAudioFileException, IOException {
        stopCurrentMusic();
        AudioInputStream audioInputStream;

        if(game.getID() == Main.TITLE_ID || game.getID() == Main.TUTORIAL_ID || game.getID() == Main.SHOP_ID || game.getID() ==Main.SELECTLEVEL_ID || game.getID() == Main.END_ID)
        {
            try {
                audioInputStream = AudioSystem.getAudioInputStream(new File("res/Sounds/BackGroundMusic.wav"));
                clip = AudioSystem.getClip();
                clip.open(audioInputStream);
                clip.loop(Clip.LOOP_CONTINUOUSLY);
                clip.start();
            }
            catch (UnsupportedAudioFileException | IOException | LineUnavailableException e)
            {
                e.printStackTrace();
            }

        }
        else if(game.getID() == Main.GAME_ID)
        {
            if(Game.getLevel().equals("mars"))
            {
            try {
                audioInputStream = AudioSystem.getAudioInputStream(new File("res/Sounds/Techno2.wav"));
                clip = AudioSystem.getClip();
                clip.open(audioInputStream);
                clip.loop(Clip.LOOP_CONTINUOUSLY);
                clip.start();
            }
            catch (UnsupportedAudioFileException | IOException | LineUnavailableException e)
            {
                e.printStackTrace();
            }
            }
            else
            {
                try {
                    audioInputStream = AudioSystem.getAudioInputStream(new File("res/Sounds/FuturisticEDM.wav"));
                    clip = AudioSystem.getClip();
                    clip.open(audioInputStream);
                    clip.loop(Clip.LOOP_CONTINUOUSLY);
                    clip.start();
                }
                catch (UnsupportedAudioFileException | IOException | LineUnavailableException e)
                {
                    e.printStackTrace();
                }
            }
        }
    }
    public void stopCurrentMusic()
    {
        if(clip != null && clip.isRunning())
        {
            clip.stop();
            clip.close();
        }
    }
    public void pauseCurrentMusic()
    {
        clip.stop();
    }
    public void unpauseCurrentMusic()
    {
        clip.start();
    }






}
