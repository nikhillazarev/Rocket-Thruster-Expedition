package core.reworked.upgrades;


import core.gameStates.Game;
import core.media.Images;

public class JetPack extends Upgrade{

    public JetPack()
    {
        super();
        timer = 35*60;
        maxTimer = timer;
        name = "JETPACK";
        image = Images.jetPack;
    }

    public void update()
    {
        super.update();
        if(timer < 8 * 60)
        {
            Game.setShouldBeJetPackChunks(false);
        }
        else
        {
            Game.setShouldBeJetPackChunks(true);
        }
    }
}
