package org.IRMRexGameStudios.NewRandomGame;

import java.awt.Rectangle;
import java.util.List;

public class PhysicsEngine {
    private static final double GRAVITY = 0.85;
    private static final double JUMP_IMPULSE = -14.0;
    private static final int H_SPEED = 4;
    private static final long DESCEND_DURATION_MS = 300L;
    private static final long LEFT_FORCE_COOLDOWN_MS = 150L;
    private final PhysicsState state;
    private final int SQUARE_SIZE = 40;

    public PhysicsEngine(int startX, int startY) {
        this.state = new PhysicsState(startX, startY, 0.0);
    }

    public void leftForce() {
        long currentTime = System.currentTimeMillis();
        if (currentTime - this.state.lastLeftForceTime >= 150L) {
            this.state.velX += 21.99;
            this.state.velY += -21.5;
            this.state.lastLeftForceTime = currentTime;
        }
    }

    public void update(List<Rectangle> platforms, int panelWidth, int panelHeight,
                       boolean leftPressed, boolean rightPressed) {
        this.update(platforms, null, panelWidth, panelHeight, leftPressed, rightPressed);
    }

    public void update(List<Rectangle> platforms, List<Rectangle> pushPlatforms,
                       int panelWidth, int panelHeight,
                       boolean leftPressed, boolean rightPressed) {
        if (panelHeight <= 0) return;

        int horiz = 0;
        if (leftPressed) horiz -= 4;
        if (rightPressed) horiz += 4;

        this.state.squareX += horiz;
        this.state.squareX += (int) this.state.velX;
        this.state.velX *= 0.95;

        if (this.state.squareX < 0) this.state.squareX = 0;
        if (this.state.squareX + 40 > panelWidth) this.state.squareX = panelWidth - 40;

        double prevY = this.state.squareY;
        double prevBottom = prevY + 40.0;
        this.state.velY += 0.85;
        this.state.squareY = (int) ((double) this.state.squareY + this.state.velY);
        double newBottom = this.state.squareY + 40;

        if (this.state.descendingThroughPlatform) {
            long elapsed = System.currentTimeMillis() - this.state.descendStartTime;
            if (elapsed > 300L) {
                this.state.descendingThroughPlatform = false;
                this.state.velX = 0.0;
            }
        }

        if (platforms != null && this.state.velY > 0.0 && !this.state.descendingThroughPlatform) {
            for (Rectangle p : platforms) {
                boolean horizOverlap = this.state.squareX + 40 > p.x && this.state.squareX < p.x + p.width;
                if (!horizOverlap || !(prevBottom <= (double) p.y) || !(newBottom >= (double) p.y)) continue;
                this.state.squareY = p.y - 40;
                this.state.velY = 0.0;
                break;
            }
        }

        if (pushPlatforms != null) {
            for (Rectangle pushP : pushPlatforms) {
                boolean horizOverlap = this.state.squareX + 40 > pushP.x && this.state.squareX < pushP.x + pushP.width;
                boolean vertOverlap = this.state.squareY + 40 > pushP.y && this.state.squareY < pushP.y + pushP.height;
                if (!horizOverlap || !vertOverlap) continue;

                if (prevBottom <= (double) pushP.y && newBottom >= (double) pushP.y) {
                    this.state.squareY = pushP.y - 40;
                    this.state.velY = 0.0;
                } else if (this.state.squareY >= pushP.y + pushP.height && (double) this.state.squareY <= prevY) {
                    this.state.squareY = pushP.y + pushP.height;
                    this.state.velY = 0.0;
                } else {
                    this.state.squareX = (this.state.squareX + 20 < pushP.x + pushP.width / 2)
                            ? pushP.x - 40
                            : pushP.x + pushP.width;
                }
                this.leftForce();
                break;
            }
        }

        if (this.state.squareY + 40 > panelHeight) {
            this.state.squareY = panelHeight - 40;
            this.state.velY = 0.0;
            this.state.velX = 0.0;
        }
        if (this.state.squareY < 0) {
            this.state.squareY = 0;
            this.state.velY = 0.0;
        }
    }

    public void jump() {
        this.state.velY = -14.0;
    }

    public void moveHorizontal(int dx) {
        this.state.squareX += dx;
    }

    public void initiateDescend() {
        this.state.velY = 2.0;
        this.state.descendingThroughPlatform = true;
        this.state.descendStartTime = System.currentTimeMillis();
    }

    public boolean isOnGround(List<Rectangle> platforms, int panelHeight) {
        if (panelHeight <= 0) return false;
        if (platforms != null) {
            for (Rectangle p : platforms) {
                boolean horizOverlap = this.state.squareX + 40 > p.x && this.state.squareX < p.x + p.width;
                if (!horizOverlap || this.state.squareY + 40 != p.y) continue;
                return true;
            }
        }
        return this.state.squareY + 40 >= panelHeight;
    }

    public int getX() { return this.state.squareX; }
    public int getY() { return this.state.squareY; }
    public double getVelY() { return this.state.velY; }
    public void setX(int x) { this.state.squareX = x; }
    public void setY(int y) { this.state.squareY = y; }
    public void setVelY(double vy) { this.state.velY = vy; }

    public void reset(int x, int y) {
        this.state.squareX = x;
        this.state.squareY = y;
        this.state.velY = 0.0;
        this.state.velX = 0.0;
        this.state.descendingThroughPlatform = false;
        this.state.lastLeftForceTime = 0L;
    }

    public int getSquareSize() {
        return 40;
    }

    public static class PhysicsState {
        public int squareX;
        public int squareY;
        public double velY;
        public double velX;
        public boolean descendingThroughPlatform;
        public long descendStartTime;
        public long lastLeftForceTime;

        public PhysicsState(int x, int y, double vy) {
            this.squareX = x;
            this.squareY = y;
            this.velY = vy;
            this.velX = 0.0;
            this.descendingThroughPlatform = false;
            this.descendStartTime = 0L;
            this.lastLeftForceTime = 0L;
        }
    }
}
