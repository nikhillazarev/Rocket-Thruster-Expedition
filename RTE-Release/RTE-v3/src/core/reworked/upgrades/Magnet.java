package core.reworked.upgrades;


import core.media.Images;

public class Magnet extends Upgrade{


    public Magnet()
    {
        super();
        timer = 10*60;
        maxTimer = timer;
        name = "MAGNET";
        image = Images.magnet;

    }



}
