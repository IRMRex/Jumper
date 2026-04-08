package org.IRMRexGameStudios.NewRandomGame;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class pause {
    private JFrame frame;
    private JButton resumeButton;
    private JButton restartButton;
    private JButton menuButton;
    private final GamePanel gamePanel;
    private final JFrame gameFrame;

    public pause(GamePanel gamePanel, JFrame gameFrame) {
        this.gamePanel = gamePanel;
        this.gameFrame = gameFrame;
    }

    public void showPauseMenu() {
        this.pauseGame();
    }

    public void resume() {
        if (this.frame != null) {
            this.frame.dispose();
        }
        this.gamePanel.resume();
    }

    private void pauseGame() {
        this.frame = new JFrame();
        this.frame.setTitle("Paused");
        this.frame.setSize(400, 250);
        this.frame.setDefaultCloseOperation(0);
        this.frame.setLocationRelativeTo(this.gameFrame);
        this.frame.setResizable(false);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        mainPanel.setBackground(new Color(50, 50, 50));

        JLabel titleLabel = new JLabel("GAME PAUSED");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setAlignmentX(0.5f);

        mainPanel.add(Box.createVerticalStrut(10));
        mainPanel.add(titleLabel);
        mainPanel.add(Box.createVerticalStrut(30));

        this.resumeButton = this.createButton("Resume Game");
        this.resumeButton.addActionListener(e -> {
            this.frame.dispose();
            this.gamePanel.resume();
        });
        mainPanel.add(this.resumeButton);
        mainPanel.add(Box.createVerticalStrut(10));

        this.restartButton = this.createButton("Restart Level");
        this.restartButton.addActionListener(e -> {
            this.frame.dispose();
            this.gamePanel.restartLevel();
        });
        mainPanel.add(this.restartButton);
        mainPanel.add(Box.createVerticalStrut(10));

        this.menuButton = this.createButton("Return to Menu");
        this.menuButton.addActionListener(e -> {
            this.frame.dispose();
            this.gamePanel.returnToMenu(this.gameFrame);
        });
        mainPanel.add(this.menuButton);

        this.frame.setContentPane(mainPanel);
        this.frame.setVisible(true);
    }

    private JButton createButton(String text) {
        JButton button = new JButton(text);
        button.setAlignmentX(0.5f);
        button.setMaximumSize(new Dimension(200, 40));
        button.setFont(new Font("Arial", Font.PLAIN, 14));
        button.setBackground(new Color(70, 130, 180));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return button;
    }
}
