package core.button;


import core.media.Fonts;
import core.media.Sounds;
import org.newdawn.slick.*;
import org.newdawn.slick.state.StateBasedGame;

public class Button {

    protected int x;
    protected int y;
    public int w;
    public int h;
    protected int curCol;
    private int frameTimer;
    protected int gameState;
    protected String text;
    protected SpriteSheet sheet;
    protected Image image;
    protected boolean animate;
    protected Font font;

    Game game;
    StateBasedGame sbg;

    public Button(int x, int y) {
        this.x = x;
        this.y = y;
        text = "";
        font = Fonts.medium;
        animate = false;
    }

    public void mousePressed(int mX, int mY)
    {
        if(isMouseOver(mX, mY))
        {
            onClick();
        }
    }

    public boolean isMouseOver(int mX, int mY)
    {
        return mX >= x && mX < x + w && mY >= y && mY < y + h;
    }

    protected void mouseOverAction()
    {

    }
    protected void onClick() {
        sbg.enterState(gameState);
        Sounds.click.play();
    }

    public void update(GameContainer gc)
    {
        if (animate)
        {
            int rowLength = 4;
            int fps = 20;

            if (frameTimer % fps == 0) {

                curCol = (curCol + 1) % rowLength;
                frameTimer = 0;
            }

            // Prevent invalid frame selection
            if (curCol >= 0 && curCol < rowLength) {
                image = sheet.getSubImage(curCol, 0);
            } else {
                System.out.println("Invalid frame index curCol=" + curCol);
            }
            frameTimer++;
        }

        int mouseX = gc.getInput().getMouseX();
        int mouseY = gc.getInput().getMouseY();

        if (isMouseOver(mouseX, mouseY)) {
            mouseOverAction();
        }
    }

    public void render(Graphics g, GameContainer gc)
    {
        if(image != null)
        {
            int mX = gc.getInput().getMouseX();
            int mY = gc.getInput().getMouseY();

            if (isMouseOver(mX, mY))
            {
                image.draw(x, y, new Color(255, 255, 255));
            }
            else
            {
                image.draw(x, y, new Color (200, 200, 200));
            }
        }

        if (!text.isEmpty()) {
            g.setColor(Color.white);
            g.setFont(font);
            g.drawString(text,
                    x + (w - font.getWidth(text)) / 2,
                    y + (h - font.getHeight(text)) / 2
            );
        }
    }
}