package core.gameStates;

import core.background.StarBackground;
import core.button.*;
import core.media.Fonts;
import core.media.Images;
import core.reworked.managers.AnimationManager;
import core.reworked.managers.MessageManager;
import core.reworked.upgrades.*;
import org.newdawn.slick.*;
import org.newdawn.slick.state.BasicGameState;
import org.newdawn.slick.state.StateBasedGame;

import java.util.ArrayList;


public class Shop extends BasicGameState {

    public int id;
    private StarBackground background;
    private LeaveShopButton leaveShopButton;
    private AnimationManager coin;

    private ShopItemButton magnetButton;
    private ShopItemButton jetpackButton;
    private ShopItemButton multiplierButton;
    private ShopItemButton extraLifeButton;
    private BackToSelectionScreen backButton;

    private static int previouseState = Main.SELECTLEVEL_ID;

    private static ArrayList<Upgrade> purchasedUpgrades = new ArrayList<>();

    public Shop(int id) {
        this.id = id;
    }

    public int getID() {
        return id;
    }

    public static GameContainer gc;
    StateBasedGame sbg;

    public void init(GameContainer gameContainer, StateBasedGame stateBasedGame) throws SlickException {
        this.gc = gameContainer;
        this.sbg = stateBasedGame;
        gc.setShowFPS(false);
        background = new StarBackground();
        leaveShopButton = new LeaveShopButton(new SelectLevel(id), sbg);
        backButton = new BackToSelectionScreen(new Game(id), sbg);
        coin = new AnimationManager((int) ((Main.GRID_CELLS_WIDTH * Main.GRID_CELL_SIZE - (Images.coin.getSubImage(0, 0).getWidth() + 0.5 * Main.GRID_CELL_SIZE + Fonts.big.getWidth(": " + Main.coinScore.getCoins()))) / 2 + Images.coin.getSubImage(0, 0).getWidth() / 2), (int) (7.5 * Main.GRID_CELL_SIZE), Images.coin, 7, 0);

    }

    public void render(GameContainer gameContainer, StateBasedGame stateBasedGame, Graphics g) {
        background.render(g);
        leaveShopButton.render(g, gc);
        g.setColor(Color.white);
        g.setFont(Fonts.big);
        g.drawString(": " + Main.coinScore.getCoins(), coin.getX() + Images.coin.getSubImage(0, 0).getWidth() / 2 + (float) (0.5 * Main.GRID_CELL_SIZE), (int) (7.5 * Main.GRID_CELL_SIZE) - Fonts.big.getHeight(": " + Main.coinScore.getCoins()) / 2);
        coin.render(g);
        g.drawImage(Images.shopWords, (float) (12.5 * Main.GRID_CELL_SIZE), 2 * Main.GRID_CELL_SIZE);

        renderJetpack(g, gc);
        renderMagnet(g, gc);
        renderExtraLife(g, gc);
        renderMultiplier(g, gc);
        backButton.render(g, gc);
        renderPurchasedUpgradesBar(g);
        MessageManager.render(g);

        Main.grid.render(g);
    }

    public void update(GameContainer gameContainer, StateBasedGame stateBasedGame, int i) throws SlickException {
        background.update();
        coin.update();
        MessageManager.update();
        backButton.update(gc);
        if (extraLifeButton != null) extraLifeButton.update(gc);
        if (jetpackButton != null) jetpackButton.update(gc);
        if (multiplierButton != null) multiplierButton.update(gc);
        if (magnetButton != null) magnetButton.update(gc);
        leaveShopButton.update(gc);
    }

    public void enter(GameContainer gc, StateBasedGame sbg) throws SlickException {
        MessageManager.show("As soon as you start the upgrades will be added.");
    }

    public void leave(GameContainer gc, StateBasedGame sbg) {

    }

    public void mousePressed(int button, int x, int y) {
        leaveShopButton.mousePressed(x, y);
        magnetButton.mousePressed(x, y);
        multiplierButton.mousePressed(x, y);
        jetpackButton.mousePressed(x, y);
        extraLifeButton.mousePressed(x, y);
        backButton.mousePressed(x, y);
    }

    private ShopItemButton renderShopItem(Graphics g, GameContainer gc, float yGridRow, int cost, String labelPrefix, Image icon, String buttonText, Upgrade upgrade) {

        float cell = Main.GRID_CELL_SIZE;
        float y = yGridRow * cell;
        g.setFont(Fonts.medium);
        String label = labelPrefix + cost;
        float iconW = 2 * cell;
        float iconH = 2 * cell;
        float textW = Fonts.medium.getWidth(label);
        Image btnImg = Images.smallButton.getSubImage(0, 0);
        float btnW = btnImg.getWidth();
        float gapIconText = 0.5f * cell;
        float gapTextBtn = 1.0f * cell;
        float rowW = iconW + gapIconText + textW + gapTextBtn + btnW;
        float x = (Main.getScreenWidth() - rowW) / 2f;
        g.drawImage(icon, x, y);
        float txtX = x + iconW + gapIconText;
        float txtY = y + (iconH - Fonts.medium.getHeight(label)) / 2f;
        g.drawString(label, txtX, txtY);
        int btnX = (int) (txtX + textW + gapTextBtn);
        ShopItemButton button = new ShopItemButton(gc, btnX, (int) y, cost, buttonText, upgrade);
        button.render(g, gc);

        return button;
    }

    private void renderJetpack(Graphics g, GameContainer gc) {
        jetpackButton = renderShopItem(g, gc, 8.5f, 60, "JETPACK ----------------- $", Images.jetPack, "BUY JETPACK", new JetPack());
    }

    private void renderMagnet(Graphics g, GameContainer gc) {
        magnetButton = renderShopItem(g, gc, 11f, 100, "COIN MAGNET --------- $", Images.magnet, "BUY MAGNET", new Magnet());
    }

    private void renderExtraLife(Graphics g, GameContainer gc) {
        Image heart = Images.heart.getScaledCopy((2 * Main.GRID_CELL_SIZE), (2 * Main.GRID_CELL_SIZE));
        extraLifeButton = renderShopItem(g, gc, 13.5f, 90, "EXTRA LIFE -------------- $", heart, "BUY LIFE", new ExtraLife());
    }

    private void renderMultiplier(Graphics g, GameContainer gc) {
        multiplierButton = renderShopItem(g, gc, 16f, 75, "2X COIN MULTIPLIER -- $", Images.multiplier, "BUY MULTIPLIER", new Multiplier());
    }

    private void renderPurchasedUpgradesBar(Graphics g) {
        int itemHeight = 2 * Main.GRID_CELL_SIZE;
        int spacing = Main.GRID_CELL_SIZE / 2;
        g.setFont(Fonts.tiny);
        g.drawString("Purchased Upgrades", Main.getScreenWidth() - spacing - Fonts.tiny.getWidth("Purchased Upgrades"), spacing);

        for (int i = 0; i < purchasedUpgrades.size(); i++) {
            int y = Fonts.tiny.getHeight() + spacing * 2 + i * (itemHeight + spacing);
            g.drawImage(purchasedUpgrades.get(i).getImage(), Main.getScreenWidth() - spacing - itemHeight, y);
        }
    }

    public static ArrayList<Upgrade> getPurchasedUpgrades() {
        return purchasedUpgrades;
    }

    public static void addPurchasedUpgrade(Upgrade upgrade) {
        purchasedUpgrades.add(upgrade);
    }

    public static void clearPurchasedUpgrades() {
        purchasedUpgrades.clear();
    }

    public static void setPreviouseState(int preState) {
        previouseState = preState;
    }

    public static int getPreviouseState() {
        return previouseState;
    }

    public static int upgradeCount(Class<? extends Upgrade> targteClass)
    {
        int count = 0;
        for(Upgrade upgrade : purchasedUpgrades)
        {
            if (upgrade.getClass().equals(targteClass))
            {
                count++;
            }
        }
        return count;
    }
}