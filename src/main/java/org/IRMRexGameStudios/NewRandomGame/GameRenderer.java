package org.IRMRexGameStudios.NewRandomGame;

import java.awt.AlphaComposite;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.util.List;

public class GameRenderer {
    private final BufferedImage playerSprite = this.createPlayerSprite(40, 40);
    private final int SQUARE_SIZE = 40;
    private final int MAX_HEALTH = 9;

    public void render(Graphics g, int squareX, int squareY, List<Rectangle> platforms,
                       Level currentLevel, int health, int panelWidth, int panelHeight) {
        if (this.playerSprite != null) {
            g.drawImage(this.playerSprite, squareX, squareY, null);
        } else {
            g.setColor(Color.CYAN);
            g.fillRect(squareX, squareY, 40, 40);
        }

        if (platforms != null) {
            g.setColor(new Color(120, 72, 0));
            for (Rectangle p : platforms) {
                g.fillRect(p.x, p.y, p.width, p.height);
            }
        }

        if (currentLevel != null && currentLevel.pushPlatforms != null) {
            g.setColor(new Color(255, 200, 0));
            for (Rectangle p : currentLevel.pushPlatforms) {
                g.fillRect(p.x, p.y, p.width, p.height);
            }
        }

        if (currentLevel != null && currentLevel.hazards != null) {
            g.setColor(Color.RED);
            for (Rectangle h : currentLevel.hazards) {
                g.fillRect(h.x, h.y, h.width, h.height);
            }
        }

        if (currentLevel != null && currentLevel.checkpoint != null) {
            g.setColor(Color.GREEN);
            g.fillRect(currentLevel.checkpoint.x, currentLevel.checkpoint.y,
                    currentLevel.checkpoint.width, currentLevel.checkpoint.height);
        }

        this.drawHealthHUD(g, health);
    }

    private void drawHealthHUD(Graphics g, int health) {
        int px = 8;
        int py = 8;
        int size = 12;
        for (int i = 0; i < 9; i++) {
            if (i < health) {
                g.setColor(Color.RED);
                g.fillRect(px + i * (size + 4), py, size, size);
            } else {
                g.setColor(Color.DARK_GRAY);
                g.drawRect(px + i * (size + 4), py, size, size);
            }
        }
    }

    private BufferedImage createPlayerSprite(int w, int h) {
        BufferedImage img = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = img.createGraphics();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setComposite(AlphaComposite.Clear);
        g2.fillRect(0, 0, w, h);
        g2.setComposite(AlphaComposite.SrcOver);

        int headSize = (int) ((double) w * 0.4);
        int headX = (w - headSize) / 2;
        int headY = 2;
        int bodyW = (int) ((double) w * 0.5);
        int bodyH = (int) ((double) h * 0.38);
        int bodyX = (w - bodyW) / 2;
        int bodyY = headY + headSize + 2;

        g2.setColor(new Color(40, 110, 200));
        g2.fillRoundRect(bodyX, bodyY, bodyW, bodyH, 6, 6);

        g2.setColor(new Color(255, 220, 180));
        g2.fillOval(headX, headY, headSize, headSize);

        g2.setColor(Color.BLACK);
        int eyeY = headY + headSize / 3;
        g2.fillOval(headX + headSize / 4 - 2, eyeY, 3, 3);
        g2.fillOval(headX + headSize * 3 / 4 - 2, eyeY, 3, 3);

        g2.setColor(new Color(60, 60, 60));
        int legW = (int) ((double) w * 0.18);
        int legH = (int) ((double) h * 0.32);
        int leftLegX = bodyX + 2;
        int rightLegX = bodyX + bodyW - legW - 2;
        int legY = bodyY + bodyH;
        g2.fillRect(leftLegX, legY, legW, legH);
        g2.fillRect(rightLegX, legY, legW, legH);

        g2.setColor(new Color(40, 110, 200));
        g2.fillRect(bodyX - 6, bodyY + 4, 6, 14);
        g2.fillRect(bodyX + bodyW, bodyY + 4, 6, 14);

        g2.setColor(new Color(0, 0, 0, 100));
        g2.drawOval(headX, headY, headSize, headSize);
        g2.drawRoundRect(bodyX, bodyY, bodyW, bodyH, 6, 6);

        g2.dispose();
        return img;
    }

    public BufferedImage getPlayerSprite() {
        return this.playerSprite;
    }
}
