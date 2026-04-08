package org.IRMRexGameStudios.NewRandomGame;

import java.awt.BorderLayout;
import java.awt.Component;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class MainFrame {
    private JFrame frame;
    private JButton startButton;
    private GamePanel panel;
    private JFrame gameFrame;
    private JPanel Panel;
    private JLabel welcomeLabel;
    private JButton hardMode;
    private JButton levelDesignerButton;

    public MainFrame() {
        this.initialize();
    }

    private void initialize() {
        this.frame = new JFrame();
        this.frame.setTitle("Jumper Menu 26W14A");
        this.frame.setSize(800, 600);
        this.frame.setDefaultCloseOperation(3);

        this.welcomeLabel = new JLabel("Welcome to Jumper! Click the button below to start.");

        this.startButton = new JButton("Normal mode");
        this.startButton.setFocusable(false);
        this.startButton.setAlignmentX(0.5f);
        this.startButton.addActionListener(e -> {
            if (this.gameFrame == null || !this.gameFrame.isDisplayable()) {
                this.panel = new GamePanel();
                this.gameFrame = new JFrame("Jumper");
                this.gameFrame.setDefaultCloseOperation(2);
                this.panel.setGameFrame(this.gameFrame);
                this.frame.dispose();
                this.gameFrame.setLayout(new BorderLayout());
                this.gameFrame.add((Component) this.panel, "Center");
                this.gameFrame.pack();
                this.gameFrame.setLocationRelativeTo(null);
                this.gameFrame.setVisible(true);
                this.panel.requestFocusInWindow();
            } else {
                this.gameFrame.toFront();
                this.gameFrame.requestFocus();
            }
            if (this.panel != null) {
                this.panel.resetSquare();
            }
        });

        this.hardMode = new JButton("Hard mode");
        this.hardMode.setFocusable(false);
        this.hardMode.setAlignmentX(0.5f);
        this.hardMode.addActionListener(e -> {
            if (this.gameFrame == null || !this.gameFrame.isDisplayable()) {
                this.panel = new GamePanel();
                this.gameFrame = new JFrame("Jumper - Hard Mode");
                this.gameFrame.setDefaultCloseOperation(2);
                this.panel.setGameFrame(this.gameFrame);
                this.frame.dispose();
                this.gameFrame.setLayout(new BorderLayout());
                this.gameFrame.add((Component) this.panel, "Center");
                this.gameFrame.pack();
                this.gameFrame.setLocationRelativeTo(null);
                this.gameFrame.setVisible(true);
                this.panel.requestFocusInWindow();
            } else {
                this.gameFrame.toFront();
                this.gameFrame.requestFocus();
            }
            if (this.panel != null) {
                this.panel.resetSquare();
                this.panel.enableHardMode();
            }
        });

        this.levelDesignerButton = new JButton("Level Designer");
        this.levelDesignerButton.setFocusable(false);
        this.levelDesignerButton.setAlignmentX(0.5f);
        this.levelDesignerButton.addActionListener(e -> new LevelDesigner());

        this.frame.setLayout(new BorderLayout());
        this.Panel = new JPanel();
        this.Panel.setLayout(new BoxLayout(this.Panel, 1));
        this.Panel.add(this.welcomeLabel);
        this.Panel.add(this.startButton);
        this.Panel.add(this.hardMode);
        this.Panel.add(this.levelDesignerButton);
        this.frame.add((Component) this.Panel, "South");
        this.frame.setLocationRelativeTo(null);
        this.frame.setVisible(true);
    }
}
