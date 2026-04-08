package org.IRMRexGameStudios.NewRandomGame;

import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.JFrame;
import javax.swing.KeyStroke;

public class InputHandler {
    private boolean leftPressed = false;
    private boolean rightPressed = false;
    private final GamePanel gamePanel;
    private final JFrame gameFrame;
    private final int STEP = 8;

    public InputHandler(GamePanel gamePanel, JFrame gameFrame) {
        this.gamePanel = gamePanel;
        this.gameFrame = gameFrame;
    }

    public void setupKeyBindings() {
        this.gamePanel.getInputMap(2).put(KeyStroke.getKeyStroke("pressed A"), "pressLeft");
        this.gamePanel.getInputMap(2).put(KeyStroke.getKeyStroke("released A"), "releaseLeft");
        this.gamePanel.getInputMap(2).put(KeyStroke.getKeyStroke("pressed LEFT"), "pressLeft");
        this.gamePanel.getInputMap(2).put(KeyStroke.getKeyStroke("released LEFT"), "releaseLeft");

        this.gamePanel.getActionMap().put("pressLeft", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                InputHandler.this.leftPressed = true;
            }
        });
        this.gamePanel.getActionMap().put("releaseLeft", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                InputHandler.this.leftPressed = false;
            }
        });

        this.gamePanel.getInputMap(2).put(KeyStroke.getKeyStroke("pressed D"), "pressRight");
        this.gamePanel.getInputMap(2).put(KeyStroke.getKeyStroke("released D"), "releaseRight");
        this.gamePanel.getInputMap(2).put(KeyStroke.getKeyStroke("pressed RIGHT"), "pressRight");
        this.gamePanel.getInputMap(2).put(KeyStroke.getKeyStroke("released RIGHT"), "releaseRight");

        this.gamePanel.getActionMap().put("pressRight", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                InputHandler.this.rightPressed = true;
            }
        });
        this.gamePanel.getActionMap().put("releaseRight", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                InputHandler.this.rightPressed = false;
            }
        });

        this.gamePanel.getInputMap(2).put(KeyStroke.getKeyStroke("SPACE"), "moveUp");
        this.gamePanel.getActionMap().put("moveUp", new MoveAction(this.gamePanel, 0, -1));

        this.gamePanel.getInputMap(2).put(KeyStroke.getKeyStroke("DOWN"), "moveDown");
        this.gamePanel.getActionMap().put("moveDown", new MoveAction(this.gamePanel, 0, 8));

        this.gamePanel.getInputMap(2).put(KeyStroke.getKeyStroke("S"), "descendPlatform");
        this.gamePanel.getActionMap().put("descendPlatform", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                InputHandler.this.gamePanel.initiateDescend();
            }
        });

        this.gamePanel.getInputMap(2).put(KeyStroke.getKeyStroke("pressed ESCAPE"), "pausePressed");
        this.gamePanel.getActionMap().put("pausePressed", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (!InputHandler.this.gamePanel.isPaused()) {
                    InputHandler.this.gamePanel.pause();
                    pause pauseMenu = new pause(InputHandler.this.gamePanel, InputHandler.this.gameFrame);
                    pauseMenu.showPauseMenu();
                }
            }
        });
    }

    public boolean isLeftPressed() {
        return this.leftPressed;
    }

    public boolean isRightPressed() {
        return this.rightPressed;
    }
}
