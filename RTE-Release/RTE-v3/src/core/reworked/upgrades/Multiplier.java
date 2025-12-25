package core.reworked.upgrades;


import core.media.Images;

public class Multiplier extends Upgrade{

    public Multiplier()
    {
        super();
        timer = 18*45;
        maxTimer = timer;
        name = "MULTIPLIER";
        image = Images.multiplier;
    }
}
