package core.media;

import core.gameStates.Main;
import org.newdawn.slick.Image;
import org.newdawn.slick.SlickException;
import org.newdawn.slick.SpriteSheet;

public class Images {


    private static int size =  Main.GRID_CELL_SIZE;
    //SPACE and OVERALL

    //platforms

    public static Image platform1;
    public static Image platform2;
    public static Image platform3;
    public static Image platform4;

    //game objects
    public static SpriteSheet coin;
    public static Image coinI;
    public static Image blade;
    public static Image spike;
    public static Image ground;
    public static Image fireObstacle;
    public static Image lazerBlueI;
    public static Image lazerRedI;
    public static SpriteSheet lazerRed;
    public static SpriteSheet lazerBlue;


    //Buttons


    public static Image largeButtonI;
    public static Image smallButtonI;
    public static SpriteSheet largeButton;
    public static SpriteSheet smallButton;
    public static Image spaceButton;
    public static Image marsButton;
    public static Image backArrow;
    public static Image playButton;
    public static Image pauseButton;

    //Other
    public static SpriteSheet player;
    public static Image playerI;
    public static Image explosionI;
    public static SpriteSheet explosion;
    public static Image heart;
    public static Image heartTransparent;
    public static SpriteSheet spacePortal;
    public static SpriteSheet marsPortal;
    public static Image spacePortalI;
    public static Image marsPortalI;


    //Wording
    public static Image titleName;
    public static Image selectLevelWords;
    public static Image shopWords;

    //Upgrades
    public static Image magnet;
    public static Image jetPack;
    public static Image multiplier;
    public static Image upgradeBackground;

    public static Image lightningBolt;

    //MARS SPECIFIC

    public static Image mSpike;

    //platforms

    public static Image mPlatform1;
    public static Image mPlatform2;
    public static Image mPlatform3;
    public static Image mPlatform4;

    //random
    public static Image mGround;
    public static Image marsHaze;

    public static Image marsCover;
    public static Image spaceCover;

    public static void loadImages()
    {
        try
        {
            ground = new Image("res/Images/GameObjects/Ground.png");
            ground = ground.getScaledCopy(Main.getScreenWidth()/2, Main.CELL_SIZE);

            mGround = new Image("res/Images/GameObjects/mGroundd.png");
            mGround = mGround.getScaledCopy(Main.getScreenWidth()/2, Main.CELL_SIZE);

            playerI = new Image("res/Images/Player/AstronautSprite.png");
            playerI = playerI.getScaledCopy((int) (Main.CELL_SIZE * 1.5 * 6), Main.CELL_SIZE * 4 * 2 );
            player = new SpriteSheet(playerI, playerI.getWidth()/6, playerI.getHeight()/4, 0);


            fireObstacle = new Image("res/Images/GameObjects/FireObstacle.png");
            fireObstacle = fireObstacle.getScaledCopy(Main.CELL_SIZE * 2, 40);

            spike = new Image("res/Images/GameObjects/Spike.png");
            spike = spike.getScaledCopy((int) (Main.CELL_SIZE * .9), Main.CELL_SIZE/2);

            mSpike = new Image("res/Images/GameObjects/Spike2.png");
            mSpike = mSpike.getScaledCopy((int) (Main.CELL_SIZE * .9), Main.CELL_SIZE/2);

            coinI =  new Image("res/Images/GameObjects/CoinSprite.png");
            coinI = coinI.getScaledCopy((int) (Main.CELL_SIZE * .8f) * 6, (int) (Main.CELL_SIZE * .8f));
            coin = new SpriteSheet(coinI, coinI.getWidth()/6, coinI.getHeight()/1, 0);

            explosionI =  new Image("res/Images/Player/ExplosionSprite.png");
            explosionI = explosionI.getScaledCopy((Main.CELL_SIZE) * 6 *2, (Main.CELL_SIZE * 2));
            explosion = new SpriteSheet(explosionI, explosionI.getWidth()/6, explosionI.getHeight(), 0);

            largeButtonI = new Image("res/Images/Buttons/LargeButton.png");
            largeButtonI = largeButtonI.getScaledCopy(4 * 11 * size, 3 * size);
            smallButtonI = new Image("res/Images/Buttons/LargeButton.png");
            smallButtonI = smallButtonI.getScaledCopy(4 * 7 * size, 2 * size);
            largeButton = new SpriteSheet(largeButtonI, largeButtonI.getWidth()/4, largeButtonI.getHeight(), 0);
            smallButton = new SpriteSheet(smallButtonI, smallButtonI.getWidth()/4, smallButtonI.getHeight(), 0);

            platform1 = new Image("res/Images/Platforms/Platform1.png");
            platform2 = new Image("res/Images/Platforms/Platform2.png");
            platform3 = new Image("res/Images/Platforms/Platform3.png");
            platform4 = new Image("res/Images/Platforms/Platform4.png");
            mPlatform1 = new Image("res/Images/Platforms/mPlatform1.png");
            mPlatform2 = new Image("res/Images/Platforms/mPlatform2.png");
            mPlatform3 = new Image("res/Images/Platforms/mPlatform3.png");
            mPlatform4 = new Image("res/Images/Platforms/mPlatform4.png");

            heart = new Image("res/Images/GameObjects/Heart.png");
            heart = heart.getScaledCopy(.02f);
            heartTransparent = new Image("res/Images/GameObjects/Heart.png");
            heartTransparent = heartTransparent.getScaledCopy(.02f);
            heartTransparent.setAlpha(.4f);

            blade = new Image("res/Images/GameObjects/blade.png");
            blade = blade.getScaledCopy((int) (Main.CELL_SIZE * .95), (int) (Main.CELL_SIZE * .95));

            magnet = new Image("res/Images/Upgrades/Magnet.png");
            magnet = magnet.getScaledCopy((2 * Main.GRID_CELL_SIZE), (2 *  Main.GRID_CELL_SIZE));

            jetPack = new Image("res/Images/Upgrades/Jetpack.png");
            jetPack = jetPack.getScaledCopy((2 * Main.GRID_CELL_SIZE), (2 *  Main.GRID_CELL_SIZE));

            multiplier = new Image("res/Images/Upgrades/2xMultiplier.png");
            multiplier = multiplier.getScaledCopy((2 * Main.GRID_CELL_SIZE), (2 *  Main.GRID_CELL_SIZE));

            lazerBlueI = new Image("res/Images/GameObjects/LaserBlue.png");
            lazerBlueI = lazerBlueI.getScaledCopy(12 * Main.CELL_SIZE * 4, (int) (Main.CELL_SIZE * .45));
            lazerRedI = new Image("res/Images/GameObjects/LaserRed.png");
            lazerRedI = lazerRedI.getScaledCopy(12 * Main.CELL_SIZE * 4, (int) (Main.CELL_SIZE * .45));
            lazerBlue = new SpriteSheet(lazerBlueI, lazerBlueI.getWidth()/12, lazerBlueI.getHeight(), 0);
            lazerRed = new SpriteSheet(lazerRedI, lazerRedI.getWidth()/12, lazerRedI.getHeight(), 0);


            shopWords = new Image("res/Images/Wording/ShopWords.png");
            shopWords = shopWords.getScaledCopy( 15 * Main.GRID_CELL_SIZE,4 * Main.GRID_CELL_SIZE);
            selectLevelWords = new Image("res/Images/Wording/SelectLevel.png");
            selectLevelWords = selectLevelWords.getScaledCopy(20 * size, 7 * size);
            titleName = new Image("res/Images/Wording/TitleWords2.png");
            titleName = titleName.getScaledCopy(36 * size, 12 * size);


            marsButton = new Image("res/Images/Buttons/MarsButton.png");
            marsButton = marsButton.getScaledCopy(13 * size,9 * size);
            spaceButton = new Image("res/Images/Buttons/SpaceButton.png");
            spaceButton = spaceButton.getScaledCopy(13 * size,9 * size);

            backArrow = new Image("res/Images/Buttons/BackArrow.png");
            backArrow = backArrow.getFlippedCopy(true, false);
            backArrow = backArrow.getScaledCopy(2 * Main.GRID_CELL_SIZE, (int) (1.5 * Main.GRID_CELL_SIZE));

            marsHaze = new Image("res/Images/MarsHaze.png");
            marsHaze = marsHaze.getScaledCopy(Main.getScreenWidth(), Main.getScreenHeight());

            marsCover = new Image("res/Images/Covers/Mars.png");
            marsCover = marsCover.getScaledCopy(6 * Main.GRID_CELL_SIZE, 4 * Main.GRID_CELL_SIZE);

            spaceCover = new Image("res/Images/Covers/SPACE.PNG");
            spaceCover = spaceCover.getScaledCopy(6 * Main.GRID_CELL_SIZE, 4 * Main.GRID_CELL_SIZE);

            lightningBolt = new Image("res/Images/GameObjects/PowerUp.png");
            lightningBolt = lightningBolt.getScaledCopy((int) (1.6 * Main.GRID_CELL_SIZE), (int) (2.7 * Main.GRID_CELL_SIZE));

            upgradeBackground = new Image("res/Images/Upgrades/UpgradeObject2.png");
            upgradeBackground = upgradeBackground.getScaledCopy((int) (Main.CELL_SIZE * 1.3), (int) (Main.CELL_SIZE * 1.3));

            playButton = new Image("res/Images/Buttons/PlayButton.png");
            playButton = playButton.getScaledCopy((int) (1 * Main.GRID_CELL_SIZE), (int) (1 * Main.GRID_CELL_SIZE));
            pauseButton = new Image("res/Images/Buttons/PauseButton.png");
            pauseButton = pauseButton.getScaledCopy((int) (1 * Main.GRID_CELL_SIZE), (int) (1 * Main.GRID_CELL_SIZE));

            spacePortalI = new Image("res/Images/GameObjects/SpacePortal.png").getScaledCopy(Main.CELL_SIZE * 6, (int) (Main.CELL_SIZE * 2.5));
            marsPortalI = new Image("res/Images/GameObjects/MarsPortal.png").getScaledCopy(Main.CELL_SIZE * 6, (int) (Main.CELL_SIZE * 2.5));
            spacePortal = new SpriteSheet(spacePortalI, spacePortalI.getWidth()/6, spacePortalI.getHeight(), 0);
            marsPortal = new SpriteSheet(marsPortalI, spacePortalI.getWidth()/6, spacePortalI.getHeight(), 0);

        }
        catch (SlickException e)
        {
            e.printStackTrace();
        }
    }
}