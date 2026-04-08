package org.IRMRexGameStudios.NewRandomGame;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.Graphics;
import java.awt.Rectangle;
import java.util.List;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.Timer;

public class GamePanel extends JPanel {
    private final PhysicsEngine physics;
    private InputHandler input;
    private final GameRenderer renderer;
    private final LevelManager levelManager;
    private final Timer physicsTimer;
    private int health = 3;
    private long lastDamageTime = 0L;
    private List<Rectangle> platforms;
    private boolean platformsInitialized = false;
    private boolean paused = false;
    private enableHardMode hardModeManager;
    private boolean hardModeActive = false;

    public GamePanel() {
        this.setPreferredSize(new Dimension(800, 600));
        this.setBackground(Color.DARK_GRAY);
        this.setFocusable(true);
        this.physics = new PhysicsEngine(50, 50);
        this.input = new InputHandler(this, null);
        this.renderer = new GameRenderer();
        this.levelManager = new LevelManager();
        this.hardModeManager = new enableHardMode();
        this.input.setupKeyBindings();
        this.physicsTimer = new Timer(16, e -> this.physicsStep());
        this.physicsTimer.start();
    }

    public void setGameFrame(JFrame gameFrame) {
        this.input = new InputHandler(this, gameFrame);
        this.input.setupKeyBindings();
    }

    @Override
    public void addNotify() {
        super.addNotify();
        this.requestFocusInWindow();
        if (!this.platformsInitialized) {
            this.levelManager.initLevels(
                this.getWidth() > 0 ? this.getWidth() : this.getPreferredSize().width,
                this.getHeight() > 0 ? this.getHeight() : this.getPreferredSize().height
            );
            this.loadLevel();
            this.platformsInitialized = true;
        }
    }

    private Level getCurrentLevel() {
        if (this.hardModeActive) {
            return this.hardModeManager.getHardModeManager().getCurrentLevel();
        }
        return this.levelManager.getCurrentLevel();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Level currentLevel = this.getCurrentLevel();
        this.renderer.render(g, this.physics.getX(), this.physics.getY(), this.platforms, currentLevel,
                this.health, this.getWidth(), this.getHeight());
    }

    private void physicsStep() {
        int panelWidth = this.getWidth();
        int panelHeight = this.getHeight();
        if (panelHeight > 0 && !this.paused) {
            Level currentLevel = this.getCurrentLevel();
            this.physics.update(this.platforms,
                    currentLevel != null ? currentLevel.pushPlatforms : null,
                    panelWidth, panelHeight,
                    this.input.isLeftPressed(), this.input.isRightPressed());
            this.checkHazards();
            this.checkCheckpoint();
            this.repaint();
        }
    }

    private void checkHazards() {
        Level lvl = this.getCurrentLevel();
        if (lvl != null && lvl.hazards != null && !lvl.hazards.isEmpty()) {
            Rectangle playerRect = new Rectangle(
                    this.physics.getX(), this.physics.getY(),
                    this.physics.getSquareSize(), this.physics.getSquareSize());
            for (Rectangle h : lvl.hazards) {
                if (!playerRect.intersects(h)) continue;
                this.applyDamage(1);
                if (this.health <= 3) {
                    this.physics.setVelY(-30.0);
                } else {
                    this.physics.setVelY(-20.0);
                }
                break;
            }
        }
    }

    private void checkCheckpoint() {
        Level lvl = this.getCurrentLevel();
        if (lvl != null && lvl.checkpoint != null) {
            Rectangle playerRect = new Rectangle(
                    this.physics.getX(), this.physics.getY(),
                    this.physics.getSquareSize(), this.physics.getSquareSize());
            if (playerRect.intersects(lvl.checkpoint)) {
                this.nextLevel();
            }
        }
    }

    private void nextLevel() {
        if (this.hardModeActive) {
            this.hardModeManager.getHardModeManager().nextLevel();
        } else {
            this.levelManager.nextLevel();
        }
        if (this.health < 9) {
            this.health++;
        }
        this.loadLevel();
    }

    private void applyDamage(int amount) {
        long now = System.currentTimeMillis();
        if (now - this.lastDamageTime >= 1000L) {
            this.lastDamageTime = now;
            this.health -= amount;
            if (this.health <= 0) {
                this.health = 0;
                this.handleGameOver();
            } else {
                System.out.println("Ouch! Health now: " + this.health);
            }
        }
    }

    private void handleGameOver() {
        this.physicsTimer.stop();
        System.out.println("Game over. You died.");
    }

    private void loadLevel() {
        Level lvl = this.getCurrentLevel();
        if (lvl != null) {
            this.platforms = lvl.platforms;
            this.resetSquare();
        }
    }

    public void initiateDescend() {
        if (this.physics.isOnGround(this.platforms, this.getHeight())) {
            this.physics.initiateDescend();
        }
    }

    public void resetSquare() {
        if (this.platforms != null && !this.platforms.isEmpty()) {
            Rectangle p = this.platforms.get(0);
            int x = Math.max(0, Math.min(p.x + 10, this.getWidth() - this.physics.getSquareSize()));
            int y = p.y - this.physics.getSquareSize() - 1;
            this.physics.reset(x, y);
        } else {
            this.physics.reset(50, 50);
        }
        this.repaint();
    }

    public void performMove(int dx, int dy) {
        this.physics.moveHorizontal(dx);
        if (dy < 0 && this.physics.isOnGround(this.platforms, this.getHeight())) {
            this.physics.jump();
        }
        int x = this.physics.getX();
        if (x < 0) {
            this.physics.setX(0);
        }
        if (x + this.physics.getSquareSize() > this.getWidth()) {
            this.physics.setX(this.getWidth() - this.physics.getSquareSize());
        }
        this.repaint();
    }

    public boolean isPaused() {
        return this.paused;
    }

    public void pause() {
        this.paused = true;
    }

    public void resume() {
        this.paused = false;
        this.requestFocusInWindow();
    }

    public void restartLevel() {
        this.resetSquare();
        this.paused = false;
        this.requestFocusInWindow();
    }

    public void returnToMenu(JFrame gameFrame) {
        this.physicsTimer.stop();
        gameFrame.dispose();
        EventQueue.invokeLater(() -> new MainFrame());
    }

    public void enableHardMode() {
        this.hardModeActive = true;
        this.hardModeManager.enableHardMode(this.getWidth(), this.getHeight());
        Level hardLevel = this.hardModeManager.getHardModeManager().getCurrentLevel();
        if (hardLevel != null) {
            this.platforms = hardLevel.platforms;
            this.resetSquare();
            System.out.println("Hard Mode Enabled!");
        }
    }
}
