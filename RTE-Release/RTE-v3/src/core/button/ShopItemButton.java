package core.button;

import core.gameStates.Game;
import core.gameStates.Main;
import core.gameStates.Shop;
import core.media.Images;
import core.reworked.managers.MessageManager;
import core.reworked.upgrades.*;
import org.newdawn.slick.GameContainer;

public class ShopItemButton extends Button{

    GameContainer sbg;
    private int cost;
    private Upgrade upgrade;

    public ShopItemButton(GameContainer sbg, int x, int y, int cost, String name, Upgrade upgrade)
    {
        super(x, y);
        this.sbg = sbg;
        this.cost = cost;
        text = name;
        this.upgrade = upgrade;
        sheet = Images.smallButton;
        image  = sheet.getSubImage(0,0);
        w = image.getWidth();
        h = image.getHeight();
    }

    public void onClick() {
        boolean hasEnoughCoins = Main.coinScore.getCoins() >= cost;
        boolean alreadyPurchased = Shop.upgradeCount(upgrade.getClass()) > 0 || Game.getPlayer().upgradeCount(upgrade.getClass()) > 0;

        if (hasEnoughCoins && !alreadyPurchased) {
            Main.coinScore.removeCoins(cost);
            Main.coinScore.saveCoinToFile();
            Shop.addPurchasedUpgrade(upgrade);
            MessageManager.show("Purchased: " + upgrade.getName());
        } else {
            if (!hasEnoughCoins && alreadyPurchased) {
                MessageManager.show("Cannot purchase: Not enough coins and this upgrade is already owned.");
            } else if (!hasEnoughCoins) {
                MessageManager.show("Cannot purchase: Not enough coins.");
            } else if (alreadyPurchased) {
                MessageManager.show("Cannot purchase: You can only own one of this upgrade at a time.");
            }
        }
    }

    protected void mouseOverAction() {
        if(upgrade instanceof JetPack) {
            MessageManager.showOnly("TIME: 35 sec. Access jetpack mode and special terrain w/ more coins.");
        } else if(upgrade instanceof ExtraLife){
            MessageManager.showOnly("Extra life will be added to player.");
        } else if(upgrade instanceof Magnet){
            MessageManager.showOnly("TIME: 20 sec. Coins will pull towards you no matter where you are on the map.");
        } else if(upgrade instanceof Multiplier){
            MessageManager.showOnly("TIME: 18 sec. Every coin collected will be worth double.");
        }
    }
}
