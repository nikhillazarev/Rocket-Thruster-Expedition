
package core.reworked;

import core.gameStates.Game;
import core.gameStates.Main;
import core.gameStates.Shop;
import core.gameStates.Tutorial;
import core.media.Images;
import core.media.Sounds;
import core.reworked.gameObjects.*;
import core.reworked.managers.AnimationManager;
import core.reworked.map.Chunk;
import core.reworked.map.MapManager;
import core.reworked.upgrades.*;
import org.newdawn.slick.Color;
import org.newdawn.slick.GameContainer;
import org.newdawn.slick.Graphics;
import org.newdawn.slick.Input;

import java.util.ArrayList;

public class Player extends Entity {

    //positioning
    public static int Y_ON_GROUND = (int) (Main.getScreenHeight() - (Main.getScreenHeight() - (Main.CELL_SIZE * Main.CELLS_HEIGHT)));
    private final int defualtX = 200;
    private boolean onSurface = false;
    private boolean hittingSide = false;
    private float xShift = 0;
    private final float xRepositioingSpeed = 1.5f;

    //jumping
    private boolean jumpHeld = false;
    private int jumpTime = 0;
    public static final float BASE_SCREEN_HEIGHT = 1080f;
    public static float screenScale = Main.getScreenHeight() / BASE_SCREEN_HEIGHT;
    private final int maxJumpTime = Math.round(25 * screenScale);
    private final float jumpStrength = -13 * screenScale;
    private float gravity = 0.75f * screenScale;
    private final float reducedGravity = 0.2f * screenScale;
    private boolean queueJump = false;

    //rocket
    private final float rocketStrength = -15;
    private boolean rocketHeld = false;

    //Image changing
    private boolean changingColor = false;
    private int colorChangeTimer;
    private Color color;

    //lives
    private int lives = 3;

    //coins
    public int coinCount = 0;
    private int coinValue = 1;

    //power ups
    private String powerup = "none";

    //flickering
    private boolean flickering = false;
    private int flickerTimer = 0;
    private int flickerDuration = 150;
    private boolean visible = true;
    private int flickerFrameCounter = 0;
    private final int flickerInterval = 3;

    //powerups
    public boolean hasJetpack = false;
    public boolean hasMagnet = false;
    private ArrayList<Upgrade> upgrades = new ArrayList<>();

    private ArrayList<AnimationManager> explosion = new ArrayList<>();


    public Player() {
        sheet = Images.player;
        image = sheet.getSubImage(0,0);
        width = image.getWidth();
        height = image.getHeight();

        x = 0 - width;
        y = Y_ON_GROUND - height;
    }


    public void render(Graphics g) {
            if (visible) {
                if (changingColor) {
                    image.draw(x, y, color);
                } else {
                    g.drawImage(image, x, y);
                }
            }
            renderExplosion(g);
    }


    public void update(GameContainer gc, ArrayList<Chunk> chunks) {
        timer ++;
        setImage();
        applyGravityPull();
        jumpingControls2(gc);
        rocketControls(gc);
        Collisions(chunks);
        imageColorChange();
        updateFlicker();
        updateExplosion();
        extraLife();

        if (!MapManager.isTutorial()) {
            addPurchasedUpgrades();
            Shop.clearPurchasedUpgrades();
        }
        for(int i = 0; i < upgrades.size(); i ++) { upgrades.get(i).update();}

        y += velocityY;
        x += xShift;
    }

    //accesors

    public ArrayList<Upgrade> getUpgrades() {return upgrades;}
    public int getScore(){ return timer/60 + (coinCount * 5);}
    public int getLives() {return lives;}
    public int getCoinCount() {return coinCount;}

    //setters

    public void setLives(int num)
    {
        lives = num;
    }
    public void addUpgrade(Upgrade upgrade)
    {
        upgrades.add(upgrade);
    }


    private void Collisions(ArrayList<Chunk> chunks) {
        onSurface = false;
        hittingSide = false;
        xShift = 0;

        //Map collisions

        ArrayList<PowerUp> powerUpsToRemove = new ArrayList<>();
        for (PowerUp powerUp : MapManager.getPowerUps()) {
            if (collidedWithTop(powerUp) || collidedWithBottom(powerUp) || collidedWithSide(powerUp)) {
                Upgrade Upgrade = powerUp.getUpgrade();
                Sounds.powerUp.play();

                if (!hasUpgrade(Upgrade.getClass())) {

                    upgrades.add(powerUp.getUpgrade());
                } else {
                    upgrades.add(availableUpgrade());
                }

                powerUpsToRemove.add(powerUp);
                color = new Color(133, 255, 77); // optional: color flash on pickup
                changingColor = true;
                colorChangeTimer = 20;
            }
        }
        MapManager.getPowerUps().removeAll(powerUpsToRemove);
        for(PowerUp powerUp : powerUpsToRemove)
        {
            PowerUp.removePowerUpFromScreen(powerUp);
        }

        for (Chunk chunk : chunks) {
            ArrayList<GameEntity> toRemove = new ArrayList<>();

            for (GameEntity entity : chunk.getEntities()) {
                if (entity instanceof Platform) {
                    if (collidedWithTop(entity)) {
                        y = entity.getTopY() - height;
                        velocityY = 0;
                        onSurface = true;
                    }
                    if (collidedWithSide(entity)) {
                        xShift = GameEntity.xShift;
                        hittingSide = true;
                    }
                    if (collidedWithBottom(entity)) {
                        velocityY = 0;
                    }
                }
                if (entity instanceof Spike)
                {
                    if(collidedWithTopBuffer(entity) || collidedWithSideBuffer(entity)) {
                            hitDamagingObstacle();
                    }
                }
                if(entity instanceof Blade)
                {
                    if(collidedWithTopBuffer(entity) || collidedWithBottomBuffer(entity) || collidedWithSideBuffer(entity))
                    {
                        hitDamagingObstacle();
                    }
                }
                if(entity instanceof Lava)
                {
                    if(collidedWithTopFully(entity)) {
                        hitDamagingObstacle();
                    }
                }

                if(entity instanceof Portal)
                {
                    if(collidedWithPortal(entity))
                    {
                        Sounds.portalWoosh.play(1,2.2f);
                        Portal otherPortal = Game.getMapManager().getOtherPortal(entity.getChunk(), entity);
                        if(otherPortal != null) {
                            x = (float) (otherPortal.getLeftX() + Main.CELL_SIZE * .6);
                            y = otherPortal.getTopY();
                        }
                    }
                }

                if (entity instanceof Laser) {
                    if (collidedWithSide(entity)) {
                        xShift = GameEntity.xShift;
                        hittingSide = true;
                    }

                    if (collidedWithLaserBufferZoneTopOrBottom(entity)) {
                        if (velocityY > 0) { // Falling
                            y = entity.getTopY() - height;
                            velocityY = 0;
                            onSurface = true;
                        } else if (velocityY < 0) { // Jumping up
                            velocityY = 0;
                        }
                    }

                    if (collidedWithLaserCenterZoneTopOrBottom(entity)) {
                        hitDamagingObstacle();
                    }
                }


                if(entity instanceof Coin)
                {
                    if(collidedWithBottomBuffer(entity) || collidedWithTopBuffer(entity) || collidedWithSideBuffer(entity))
                    {
                        color = new Color(233, 214, 14);
                        changingColor = true;
                        colorChangeTimer = 20;
                        Sounds.coins.play(0.7f,0.7f);
                        toRemove.add(entity);
                        if(hasUpgrade(Multiplier.class))
                        {
                            coinValue = 2;
                        }
                        else
                        {
                            coinValue = 1;
                        }
                        if (!MapManager.isTutorial()){
                            coinCount += coinValue;
                            Main.coinScore.addCoins(coinValue);
                            Main.coinScore.saveCoinToFile();
                        }
                    }
                }
            }
            chunk.getEntities().removeAll(toRemove);
        }

        // Ground collision
        if (y + velocityY + height >= Y_ON_GROUND) {
            y = Y_ON_GROUND - height;
            velocityY = 0;
            onSurface = true;
        }

        //sky collision
        if (y < 0)
        {
            y = 0;
            if (velocityY < 0) {
                velocityY = 0;
            }
        }

        //If pushed offScreen
        if (x + width + 1 < 0 && !flickering) {
            Game.getMapManager().shouldRestChunks();
            Tutorial.getMapManager().shouldRestChunks();
            lives--;
            startFlicker();
            x = 0 -  width;
         }
    }

    //Collision booleans

    private boolean collidedWithPortal(Entity entity) {
        float ph = getBottomY() - getTopY(); // player height
        float overlap = Math.min(getBottomY(), entity.getBottomY()) - Math.max(getTopY(), entity.getTopY());
        boolean enoughVertical = overlap >= 0.7f * ph;

        float centerX = (entity.getLeftX() + entity.getRightX()) / 2;
        boolean touchingCenter = Math.abs(getRightX() - centerX) < 5 || Math.abs(getLeftX() - centerX) < 5;

        return enoughVertical && touchingCenter;
    }


    private boolean collidedWithTop(Entity entity) {
        float futureBottomY = y + velocityY + height;
        boolean fallingDown = velocityY >= 0;
        boolean horizontalOverlap = getRightX() - Main.CELL_SIZE * .1 > entity.getLeftX() && getLeftX() < entity.getRightX();
        boolean verticalTouch = futureBottomY >= entity.getTopY() && y + height <= entity.getTopY();
        return fallingDown && horizontalOverlap && verticalTouch;
    }

    private boolean collidedWithTopBuffer(Entity entity) {
        float futureBottomY = y + velocityY + height;
        boolean fallingDown = velocityY >= 0;
        boolean horizontalOverlap = getRightX() > entity.getLeftX() && getLeftX() < entity.getRightX();
        float effectiveTopY = entity.getTopY() + entity.getHeight() * .6f;
        boolean verticalTouch = futureBottomY >= effectiveTopY && y + height <= entity.getBottomY();
        return fallingDown && horizontalOverlap && verticalTouch;
    }

    private boolean collidedWithTopFully(Entity entity) {
        float futureBottomY = y + velocityY + height;
        boolean fallingDown = velocityY >= 0;
        boolean fullyOnTop = getLeftX() >= entity.getLeftX() && getRightX() <= entity.getRightX();
        boolean verticalTouch = futureBottomY >= entity.getTopY() && y + height <= entity.getTopY();
        return fallingDown && fullyOnTop && verticalTouch;
    }

    private  boolean collidedWithBottom(Entity entity) {
        float futureTopY = y + velocityY;
        boolean jumpingUp = velocityY < 0;
        boolean horizontalOverlap = getRightX() > entity.getLeftX() && getLeftX() < entity.getRightX();
        boolean verticalTouch = futureTopY <= entity.getBottomY() && y >= entity.getBottomY();
        return jumpingUp && horizontalOverlap && verticalTouch;
    }

    private boolean collidedWithLaserBufferZoneTopOrBottom(Entity laser) {
        float buffer = Main.GRID_CELL_SIZE;
        float laserLeft = laser.getLeftX();
        float laserRight = laser.getRightX();
        float leftBufferEnd = laserLeft + buffer;
        float rightBufferStart = laserRight - buffer;
        boolean inLeftBuffer = getRightX() > laserLeft && getLeftX() < leftBufferEnd;
        boolean inRightBuffer = getRightX() > rightBufferStart && getLeftX() < laserRight;
        float futureBottomY = y + velocityY + height;
        float futureTopY = y + velocityY;
        boolean fallingDown = velocityY >= 0;
        boolean jumpingUp = velocityY < 0;
        boolean touchingTop = fallingDown && futureBottomY >= laser.getTopY() && y + height <= laser.getTopY() + 1;
        boolean touchingBottom = jumpingUp && futureTopY <= laser.getBottomY() && y >= laser.getBottomY() - 1;
        return (inLeftBuffer || inRightBuffer) && (touchingTop || touchingBottom);
    }

    private boolean collidedWithLaserCenterZoneTopOrBottom(Entity laser) {
        float laserLeft = laser.getLeftX() + Main.GRID_CELL_SIZE;
        float laserRight = laser.getRightX() - Main.GRID_CELL_SIZE;
        boolean fullyInsideCenter = getLeftX() >= laserLeft && getRightX() <= laserRight;
        float futureBottomY = y + velocityY + height;
        float futureTopY = y + velocityY;
        boolean fallingDown = velocityY >= 0;
        boolean jumpingUp = velocityY < 0;
        boolean touchingTop = fallingDown && futureBottomY >= laser.getTopY() && y + height <= laser.getTopY() + 1;
        boolean touchingBottom = jumpingUp && futureTopY <= laser.getBottomY() && y >= laser.getBottomY() - 1;
        return fullyInsideCenter && (touchingTop || touchingBottom);
    }



    private  boolean collidedWithBottomBuffer(Entity entity) {

        float futureTopY = y + velocityY;
        boolean jumpingUp = velocityY < 0;
        boolean horizontalOverlap = getRightX() > entity.getLeftX() && getLeftX() < entity.getRightX();
        float effectiveBottomY = entity.getBottomY() - entity.getHeight() * 0.60f;
        boolean verticalTouch = futureTopY <= entity.getBottomY() && y >= effectiveBottomY;

        return jumpingUp && horizontalOverlap && verticalTouch;
    }

    private boolean collidedWithSide(Entity entity) {
        boolean verticalOverlap = getBottomY() > entity.getTopY() && getTopY() < entity.getBottomY();
        boolean fromLeft = getRightX() > entity.getLeftX() && getLeftX() < entity.getLeftX();
        boolean fromRight = getLeftX() < entity.getRightX() && getRightX() > entity.getRightX();
        return verticalOverlap && (fromLeft || fromRight);
    }

    private boolean collidedWithSideBuffer(Entity entity) {
        boolean verticalOverlap = getBottomY() > entity.getTopY() && getTopY() < entity.getBottomY();
        float spikeStartX = entity.getLeftX() + entity.getWidth() * 0.6f;
        boolean fromLeft = getRightX() > spikeStartX && getLeftX() < entity.getRightX();
        return verticalOverlap && fromLeft;
    }

    private void hitDamagingObstacle()
    {
        addExplosion();
        Sounds.explosion.play();
        Game.getMapManager().shouldRestChunks();
        Tutorial.getMapManager().shouldRestChunks();
        startFlicker();
        lives--;
        x = 0 - width;
        y = Y_ON_GROUND - height;
    }

    //explosion

    private void removeExplosion()
    {
        for(int i = 0; i < explosion.size(); i++)
        {
            if(explosion.get(i).finished())
            {
                explosion.remove(i);
            }
        }
    }

    private void updateExplosion()
    {
        for(AnimationManager explosion : explosion)
        {
            explosion.update();
        }
        removeExplosion();
    }

    private void renderExplosion(Graphics g)
    {
        for(AnimationManager explosion : explosion)
        {
            explosion.render(g);
        }
    }

    private void addExplosion()
    {
        int playerCenterX = (int) ((int) x + width/2);
        int playerCenterY = (int) ((int) y + height/2);
        explosion.add( new AnimationManager(playerCenterX, playerCenterY, Images.explosion, 8, 0));
    }

    //Image Flicker

    public void startFlicker() {
        flickering = true;
        flickerTimer = flickerDuration;
        visible = true;
        flickerFrameCounter = 0;
    }

    private void updateFlicker() {
        if (flickering) {
            flickerTimer--;
            flickerFrameCounter++;

            if (flickerFrameCounter >= flickerInterval) {
                visible = !visible;
                flickerFrameCounter = 0;
            }

            if (flickerTimer <= 0) {
                flickering = false;
                visible = true;
            }
        }
    }

    //movement

    private boolean dessending() {return velocityY > 0;}

    private void applyGravityPull()
    {
        if (!onSurface) {
            if (jumpHeld && velocityY < 0 && jumpTime < maxJumpTime) {
                velocityY += reducedGravity;
            } else {
                velocityY += gravity;
            }
        }
        if((onSurface || hasUpgrade(JetPack.class)) && x < defualtX && !hittingSide)
        {
            x += xRepositioingSpeed;
        }
    }

    //Controls

    private void jumpingControls(GameContainer gc)
    {
        if (gc.getInput().isKeyPressed(Input.KEY_SPACE) && onSurface && !hasUpgrade(JetPack.class)) {
            jump();
        }
        if (gc.getInput().isKeyDown(Input.KEY_SPACE) && jumpHeld && jumpTime < maxJumpTime) {
            jumpTime++;
        } else {
            jumpHeld = false;
        }
    }

    private void jumpingControls2(GameContainer gc)
    {
        boolean spaceDown = gc.getInput().isKeyDown(Input.KEY_SPACE);

        if(spaceDown && onSurface && !hasUpgrade(JetPack.class))
        {
            jump();
        }

        if(spaceDown && !onSurface && !hasUpgrade(JetPack.class))
        {
            queueJump = true;
        }

        if(spaceDown && jumpHeld && jumpTime < maxJumpTime)
        {
            jumpTime++;
        }
        else
        {
            jumpHeld = false;
        }
    }

    private void rocketControls(GameContainer gc)
    {
        if (gc.getInput().isKeyDown(Input.KEY_SPACE) && hasUpgrade(JetPack.class)) {
            rocket();
        }
    }

    private void jump()
    {
        Sounds.jump.play(1,0.6f);
        velocityY = jumpStrength;
        onSurface = false;
        jumpHeld = true;
        jumpTime = 0;
    }

    private void rocket()
    {
        velocityY += rocketStrength * 0.06f;
        if(velocityY >= 0)
        {
            velocityY = 0;
        }
        if (velocityY < rocketStrength) {
            velocityY = rocketStrength;
        }
    }

    //Upgrades

    public ArrayList<Upgrade> availableUpgrades() {
        ArrayList<Upgrade> upgrades = new ArrayList<>();
        if (!hasUpgrade(JetPack.class) && !PowerUp.alreadyOnScreen(JetPack.class)) {
            upgrades.add(new JetPack());
        }
        if (!hasUpgrade(Multiplier.class) && !PowerUp.alreadyOnScreen(Multiplier.class)) {
            upgrades.add(new Multiplier());
        }
        if (!hasUpgrade(Magnet.class) && !PowerUp.alreadyOnScreen(Magnet.class)) {
            upgrades.add(new Magnet());
        }
        if (!hasUpgrade(ExtraLife.class) && !PowerUp.alreadyOnScreen(ExtraLife.class)){
            upgrades.add(new ExtraLife());
        }

        if(upgrades.size() == 0)
        {
            upgrades.add(new ExtraLife());
        }

        return upgrades;
    }

    public Upgrade availableUpgrade() {
        ArrayList<Upgrade> upgrades = availableUpgrades();
        int randomIndex = (int) (Math.random() * upgrades.size());
        return upgrades.get(randomIndex);
    }

    public boolean hasUpgrade(Class<? extends Upgrade> upgradeClass)
    {
        for(Upgrade upgrade1 : upgrades)
        {
            if (upgrade1.getClass().equals(upgradeClass))
            {
                return true;
            }
        }
        return false;
    }

    public void addPurchasedUpgrades()
    {
        for(Upgrade upgrade : Shop.getPurchasedUpgrades())
        {
            upgrades.add(upgrade);
        }
    }

    public int upgradeCount(Class<? extends Upgrade> targteClass)
    {
        int count = 0;
        for(Upgrade upgrade : upgrades)
        {
            if (upgrade.getClass().equals(targteClass))
            {
                count++;
            }
        }
        return count;
    }

    public void extraLife() {
        if (hasUpgrade(ExtraLife.class)) {
            lives++;
            Hearts.addHeartSlot();
            for (int i = 0; i < upgrades.size(); i++) {
                if (upgrades.get(i) instanceof ExtraLife) {
                    upgrades.remove(i);
                    break; // Stop after removing the first found ExtraLife
                }
            }
        }
    }

    public JetPack getJetPack()
    {
        for(Upgrade upgrade: upgrades)
        {
            if(upgrade.equals(JetPack.class))
            {
                return (JetPack) upgrade;
            }
        }
        return null;
    }

    //Image

    private void imageColorChange()
    {
        if(changingColor)
        {
            colorChangeTimer--;
            if (colorChangeTimer <= 0) {
                changingColor = false;
            }
        }
    }

    public void setImage() {
        int rowLength;
        int row;
        int fps = 6;
        boolean loop = true;

        if (onSurface) {
            rowLength = 6;
            row = 0;
        }
        else if (dessending())
        {
            rowLength = 1;
            row = 3;
        }
        else if (hasUpgrade(JetPack.class))
        {
            rowLength = 3;
            row = 1;
        }
        else
        {
            rowLength = 1;
            row = 2;
        }

        if (frameTimer % fps == 0) {
            if (loop) {
                curCol = (curCol + 1) % rowLength;
            }
            frameTimer = 0;
        }

        // Prevent invalid frame selection
        if (curCol >= 0 && curCol < rowLength) {
            image = sheet.getSubImage(curCol, row);
        }
        frameTimer++;
    }

}