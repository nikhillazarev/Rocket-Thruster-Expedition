package core.reworked.map;

import core.gameStates.Main;
import org.newdawn.slick.Color;
import org.newdawn.slick.Graphics;

public class Grid {

    public Grid()
    {

    }

    public void update()
    {

    }

    public void render(Graphics g)
    {
        if(Main.showGrid) {

            for (int i = 0; i < Main.GRID_CELLS_HEIGHT; i++) {
                for (int j = 0; j < Main.GRID_CELLS_WIDTH; j++) {
                    g.setColor(Color.red);
                    g.drawRect(j * Main.GRID_CELL_SIZE, i * Main.GRID_CELL_SIZE, Main.GRID_CELL_SIZE, Main.GRID_CELL_SIZE);
                }
            }
        }
    }
}
