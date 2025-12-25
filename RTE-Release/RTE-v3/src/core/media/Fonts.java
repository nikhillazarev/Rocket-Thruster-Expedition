package core.media;

import org.newdawn.slick.TrueTypeFont;

import java.awt.*;
import java.io.File;

public class Fonts {

    public static TrueTypeFont medium;
    public static TrueTypeFont big;
    public static TrueTypeFont big2;
    public static TrueTypeFont small;
    public static TrueTypeFont tiny;

    public static void loadFonts() {
        try {
            Font pixelFont = Font.createFont(Font.TRUETYPE_FONT, new File("res/Fonts/PixelLarge.TTF"));
            pixelFont = pixelFont.deriveFont(50f);
            big2 = new TrueTypeFont(pixelFont, false);

            big = new TrueTypeFont(new Font("Tahoma", Font.BOLD, 33), false);
            medium = new TrueTypeFont(new Font("Tahoma", Font.BOLD, 23), false);
            small = new TrueTypeFont(new Font("Tahoma", Font.PLAIN, 19), false);
            tiny = new TrueTypeFont(new Font("Tahoma", Font.PLAIN, 16), false);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


}