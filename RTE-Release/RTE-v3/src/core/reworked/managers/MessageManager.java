package core.reworked.managers;

import core.gameStates.Main;
import org.newdawn.slick.Color;
import org.newdawn.slick.Font;
import org.newdawn.slick.Graphics;
import core.media.Fonts;

public class MessageManager {

    private static class Message {
        String text;
        int duration;
        int timeAlive = 0;
        boolean singleFrame = false;

        Message(String text, int duration) {
            this.text = text;
            this.duration = duration;
        }

        Message(String text, boolean singleFrame) {
            this.text = text;
            this.duration = 1;
            this.singleFrame = singleFrame;
        }

        void update() {
            timeAlive++;
        }

        boolean isExpired() {
            return timeAlive >= duration;
        }

        float getAlpha() {
            return Math.max(0f, 1f - (timeAlive / (float) duration));
        }
    }

    private static Message currentMessage = null;

    public static void show(String text) {
        int baseDurationPerChar = 8;
        int minDuration = 60;
        int calculatedDuration = Math.max(minDuration, text.length() * baseDurationPerChar);
        show(text, calculatedDuration);
    }

    public static void show(String text, int duration) {
        currentMessage = new Message(text, duration);
    }

    public static void showOnly(String text) {
        currentMessage = new Message(text, true);
    }

    public static void update() {
        if (currentMessage != null) {
            currentMessage.update();
            if (currentMessage.isExpired()) {
                currentMessage = null;
            }
        }
    }

    public static void render(Graphics g) {
        if (currentMessage == null) return;

        Font font = Fonts.medium;
        g.setFont(font);

        int y = (int) (.5 * Main.GRID_CELL_SIZE);
        int x = (core.gameStates.Main.getScreenWidth() - font.getWidth(currentMessage.text)) / 2;

        g.setColor(new Color(1f, 1f, 1f, currentMessage.getAlpha()));
        g.drawString(currentMessage.text, x, y);

        // Clear single-frame message immediately after rendering
        if (currentMessage.singleFrame) {
            currentMessage = null;
        }
    }

    public static void clear() {
        currentMessage = null;
    }
}
