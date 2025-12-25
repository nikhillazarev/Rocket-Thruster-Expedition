package core.media;

import org.newdawn.slick.Music;
import org.newdawn.slick.SlickException;
import org.newdawn.slick.Sound;


public class Sounds {

    public static Sound click;
    public static Sound coins;
    public static Sound explosion;
    public static Sound portalWoosh;
    public static Sound jump;
    public static Sound powerUp;

    public static Music spaceMusic;
    public static Music arcadeMusic;
    public static Music futuristicEDM;
    public static Music techno2;
    public static Music BackGroundMusic;

    private static Music currentTrack;

    public static void loadSounds()
    {
        try
        {
            click = new Sound("res/Sounds/Click.wav");
            coins = new Sound("res/Sounds/coins.wav");
            explosion = new Sound("res/Sounds/Explosion.wav");
            portalWoosh = new Sound("res/Sounds/Teleport.wav");
            jump = new Sound("res/Sounds/Jump.wav");
            powerUp = new Sound("res/Sounds/Power-Up.wav");

            spaceMusic = new Music("res/Sounds/Techno.wav");
            arcadeMusic = new Music("res/Sounds/ArcadeMusic.wav");
            futuristicEDM = new Music("res/Sounds/FuturisticEDM.wav");
            techno2 = new Music("res/Sounds/Techno2.wav");
            BackGroundMusic = new Music("res/Sounds/BackgroundMusic.wav");
        }
        catch(SlickException e)
        {
            e.printStackTrace();
        }
    }
}
