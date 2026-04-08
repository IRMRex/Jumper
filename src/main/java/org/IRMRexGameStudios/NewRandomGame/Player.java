package org.IRMRexGameStudios.NewRandomGame;

import java.awt.Rectangle;
import java.util.List;

public class Player {
    public int squareX;
    public int squareY;
    public double velY;
    public boolean descendingThroughPlatform;
    public long descendStartTime;
    public int health;
    public final int playerId;
    public boolean alive;
    private static final int SQUARE_SIZE = 40;
    private static final long DESCEND_DURATION_MS = 300L;
    private static final double GRAVITY = 0.85;
    private static final double JUMP_IMPULSE = -14.0;
    private static final int H_SPEED = 4;
    private static final int MAX_HEALTH = 9;

    public Player(int playerId, int startX, int startY, int initialHealth) {
        this.playerId = playerId;
        this.squareX = startX;
        this.squareY = startY;
        this.velY = 0.0;
        this.descendingThroughPlatform = false;
        this.descendStartTime = 0L;
        this.health = initialHealth;
        this.alive = true;
    }

    public void update(List<Rectangle> platforms, int panelWidth, int panelHeight,
                       boolean leftPressed, boolean rightPressed) {
        if (panelHeight <= 0 || !this.alive) return;

        int horiz = 0;
        if (leftPressed) horiz -= 4;
        if (rightPressed) horiz += 4;

        this.squareX += horiz;
        if (this.squareX < 0) this.squareX = 0;
        if (this.squareX + 40 > panelWidth) this.squareX = panelWidth - 40;

        double prevY = this.squareY;
        double prevBottom = prevY + 40.0;
        this.velY += 0.85;
        this.squareY = (int) ((double) this.squareY + this.velY);
        double newBottom = this.squareY + 40;

        if (this.descendingThroughPlatform) {
            long elapsed = System.currentTimeMillis() - this.descendStartTime;
            if (elapsed > 300L) {
                this.descendingThroughPlatform = false;
            }
        }

        if (platforms != null && this.velY > 0.0 && !this.descendingThroughPlatform) {
            for (Rectangle p : platforms) {
                boolean horizOverlap = this.squareX + 40 > p.x && this.squareX < p.x + p.width;
                if (!horizOverlap || !(prevBottom <= (double) p.y) || !(newBottom >= (double) p.y)) continue;
                this.squareY = p.y - 40;
                this.velY = 0.0;
                break;
            }
        }

        if (this.squareY + 40 > panelHeight) {
            this.squareY = panelHeight - 40;
            this.velY = 0.0;
        }
        if (this.squareY < 0) {
            this.squareY = 0;
            this.velY = 0.0;
        }
    }

    public void jump() {
        this.velY = -14.0;
    }

    public void moveHorizontal(int dx) {
        this.squareX += dx;
    }

    public void initiateDescend() {
        this.velY = 2.0;
        this.descendingThroughPlatform = true;
        this.descendStartTime = System.currentTimeMillis();
    }

    public boolean isOnGround(List<Rectangle> platforms, int panelHeight) {
        if (panelHeight <= 0) return false;
        if (platforms != null) {
            for (Rectangle p : platforms) {
                boolean horizOverlap = this.squareX + 40 > p.x && this.squareX < p.x + p.width;
                if (!horizOverlap || this.squareY + 40 != p.y) continue;
                return true;
            }
        }
        return this.squareY + 40 >= panelHeight;
    }

    public void applyDamage(int amount) {
        this.health -= amount;
        if (this.health <= 0) {
            this.health = 0;
            this.alive = false;
        }
    }

    public void heal(int amount) {
        this.health = Math.min(this.health + amount, 9);
    }

    public void reset(List<Rectangle> platforms, int panelWidth, int panelHeight) {
        if (platforms != null && !platforms.isEmpty()) {
            Rectangle p = platforms.get(0);
            int x = Math.max(0, Math.min(p.x + 10 + this.playerId * 50, panelWidth - 40));
            int y = p.y - 40 - 1;
            this.squareX = x;
            this.squareY = y;
        } else {
            this.squareX = 50 + this.playerId * 50;
            this.squareY = 50;
        }
        this.velY = 0.0;
        this.descendingThroughPlatform = false;
        this.alive = true;
    }

    public int getSquareSize() {
        return 40;
    }
}
