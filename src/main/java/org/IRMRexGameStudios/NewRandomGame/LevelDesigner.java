package org.IRMRexGameStudios.NewRandomGame;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Stack;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.filechooser.FileNameExtensionFilter;

public class LevelDesigner
extends JFrame {
    private DesignerPanel designerPanel;
    private JLabel infoLabel;
    private JComboBox<String> modeCombo;
    private JButton exportButton;
    private JButton loadButton;
    private JButton saveButton;
    private JButton clearButton;
    private JButton undoButton;

    public LevelDesigner() {
        this.setTitle("Level Designer - Game Level Editor");
        this.setDefaultCloseOperation(3);
        this.setSize(1000, 700);
        this.setLocationRelativeTo(null);
        this.setResizable(false);
        JPanel topPanel = new JPanel();
        topPanel.setBackground(new Color(240, 240, 240));
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        this.modeCombo = new JComboBox<String>(new String[]{"Platform", "Hazard", "Checkpoint", "Left Push Block"});
        this.modeCombo.setFont(new Font("Arial", 0, 12));
        topPanel.add(new JLabel("Mode: "));
        topPanel.add(this.modeCombo);
        this.exportButton = new JButton("Export Code");
        this.exportButton.addActionListener(e -> this.exportCode());
        this.exportButton.setFont(new Font("Arial", 1, 11));
        this.loadButton = new JButton("Load Level");
        this.loadButton.addActionListener(e -> this.loadLevel());
        this.loadButton.setFont(new Font("Arial", 0, 11));
        this.saveButton = new JButton("Save Level");
        this.saveButton.addActionListener(e -> this.saveLevel());
        this.saveButton.setFont(new Font("Arial", 0, 11));
        this.clearButton = new JButton("Clear All");
        this.clearButton.addActionListener(e -> this.clearLevel());
        this.clearButton.setFont(new Font("Arial", 0, 11));
        this.undoButton = new JButton("Undo");
        this.undoButton.addActionListener(e -> this.undo());
        this.undoButton.setFont(new Font("Arial", 0, 11));
        topPanel.add(this.exportButton);
        topPanel.add(this.saveButton);
        topPanel.add(this.loadButton);
        topPanel.add(this.clearButton);
        topPanel.add(this.undoButton);
        this.infoLabel = new JLabel("Click and drag to place objects. Right-click to delete. Mode: Platform");
        this.infoLabel.setFont(new Font("Arial", 0, 11));
        this.infoLabel.setForeground(new Color(70, 70, 70));
        topPanel.add(Box.createHorizontalStrut(50));
        topPanel.add(this.infoLabel);
        this.add((Component)topPanel, "North");
        this.designerPanel = new DesignerPanel();
        this.add((Component)this.designerPanel, "Center");
        this.setVisible(true);
    }

    private void exportCode() {
        String code = this.designerPanel.generateJavaCode();
        JTextArea textArea = new JTextArea(code);
        textArea.setEditable(false);
        textArea.setFont(new Font("Courier New", 0, 10));
        JScrollPane scrollPane = new JScrollPane(textArea);
        JDialog dialog = new JDialog(this, "Generated Java Code", true);
        dialog.setSize(600, 500);
        dialog.setLocationRelativeTo(this);
        dialog.add(scrollPane);
        JPanel bottomPanel = new JPanel();
        JButton copyButton = new JButton("Copy to Clipboard");
        copyButton.addActionListener(e -> {
            StringSelection selection = new StringSelection(code);
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection, null);
            JOptionPane.showMessageDialog(dialog, "Code copied to clipboard!");
        });
        bottomPanel.add(copyButton);
        dialog.add((Component)bottomPanel, "South");
        dialog.setVisible(true);
    }

    private void saveLevel() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setFileFilter(new FileNameExtensionFilter("Level Files (*.lvl)", "lvl"));
        int result = fileChooser.showSaveDialog(this);
        if (result == 0) {
            try {
                File file = fileChooser.getSelectedFile();
                if (!file.getName().endsWith(".lvl")) {
                    file = new File(file.getAbsolutePath() + ".lvl");
                }
                this.designerPanel.saveLevelToFile(file);
                JOptionPane.showMessageDialog(this, "Level saved successfully!");
            }
            catch (IOException e) {
                JOptionPane.showMessageDialog(this, "Error saving level: " + e.getMessage(), "Error", 0);
            }
        }
    }

    private void loadLevel() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setFileFilter(new FileNameExtensionFilter("Level Files (*.lvl)", "lvl"));
        int result = fileChooser.showOpenDialog(this);
        if (result == 0) {
            try {
                File file = fileChooser.getSelectedFile();
                this.designerPanel.loadLevelFromFile(file);
                JOptionPane.showMessageDialog(this, "Level loaded successfully!");
            }
            catch (IOException e) {
                JOptionPane.showMessageDialog(this, "Error loading level: " + e.getMessage(), "Error", 0);
            }
        }
    }

    private void clearLevel() {
        int result = JOptionPane.showConfirmDialog(this, "Clear all objects from the level?", "Confirm", 0);
        if (result == 0) {
            this.designerPanel.clearLevel();
        }
    }

    private void undo() {
        this.designerPanel.undo();
    }

    class DesignerPanel
    extends JPanel {
        private final int GRID_SIZE = 20;
        private final int CANVAS_WIDTH = 800;
        private final int CANVAS_HEIGHT = 600;
        private List<RectObject> platforms = new ArrayList<RectObject>();
        private List<RectObject> hazards = new ArrayList<RectObject>();
        private List<RectObject> leftPushBlocks = new ArrayList<RectObject>();
        private RectObject checkpoint = null;
        private Stack<LevelSnapshot> history = new Stack();
        private RectObject selectedObject = null;
        private RectObject draggingObject = null;
        private Point dragStart = null;
        private int dragOffsetX;
        private int dragOffsetY;
        private boolean isDrawing = false;
        private Point drawStart = null;

        public DesignerPanel() {
            this.setBackground(new Color(200, 220, 240));
            this.setPreferredSize(new Dimension(800, 640));
            this.addMouseListener(new MouseAdapter(){

                @Override
                public void mousePressed(MouseEvent e) {
                    DesignerPanel.this.saveSnapshot();
                    Point p = e.getPoint();
                    p.y -= 40;
                    if (e.getButton() == 3) {
                        DesignerPanel.this.deleteObjectAt(p);
                    } else {
                        RectObject obj = DesignerPanel.this.getObjectAt(p);
                        if (obj != null) {
                            DesignerPanel.this.selectedObject = obj;
                            DesignerPanel.this.draggingObject = obj;
                            DesignerPanel.this.dragStart = p;
                            DesignerPanel.this.dragOffsetX = p.x - obj.rect.x;
                            DesignerPanel.this.dragOffsetY = p.y - obj.rect.y;
                        } else {
                            DesignerPanel.this.selectedObject = null;
                            DesignerPanel.this.isDrawing = true;
                            DesignerPanel.this.drawStart = p;
                        }
                    }
                    DesignerPanel.this.repaint();
                }

                @Override
                public void mouseDragged(MouseEvent e) {
                    Point p = e.getPoint();
                    p.y -= 40;
                    if (DesignerPanel.this.draggingObject != null) {
                        DesignerPanel.this.draggingObject.rect.x = Math.max(0, Math.min(p.x - DesignerPanel.this.dragOffsetX, 800 - DesignerPanel.this.draggingObject.rect.width));
                        DesignerPanel.this.draggingObject.rect.y = Math.max(0, Math.min(p.y - DesignerPanel.this.dragOffsetY, 600 - DesignerPanel.this.draggingObject.rect.height));
                    } else if (DesignerPanel.this.isDrawing) {
                        DesignerPanel.this.repaint();
                    }
                }

                @Override
                public void mouseReleased(MouseEvent e) {
                    Point p = e.getPoint();
                    p.y -= 40;
                    if (DesignerPanel.this.isDrawing && DesignerPanel.this.drawStart != null) {
                        int x = Math.min(DesignerPanel.this.drawStart.x, p.x);
                        int y = Math.min(DesignerPanel.this.drawStart.y, p.y);
                        int width = Math.abs(p.x - DesignerPanel.this.drawStart.x);
                        int height = Math.abs(p.y - DesignerPanel.this.drawStart.y);
                        if (width > 10 && height > 10) {
                            String mode = (String) LevelDesigner.this.modeCombo.getSelectedItem();
                            RectObject obj = new RectObject(new Rectangle(x, y, width, height), mode);
                            if (mode.equals("Checkpoint")) {
                                DesignerPanel.this.checkpoint = obj;
                            } else if (mode.equals("Platform")) {
                                DesignerPanel.this.platforms.add(obj);
                            } else if (mode.equals("Hazard")) {
                                DesignerPanel.this.hazards.add(obj);
                            } else if (mode.equals("Left Push Block")) {
                                DesignerPanel.this.leftPushBlocks.add(obj);
                            }
                        }
                        DesignerPanel.this.isDrawing = false;
                        DesignerPanel.this.drawStart = null;
                    }
                    DesignerPanel.this.draggingObject = null;
                    DesignerPanel.this.repaint();
                }
            });
            this.addMouseMotionListener(new MouseMotionAdapter(){

                @Override
                public void mouseMoved(MouseEvent e) {
                    Point p = e.getPoint();
                    p.y -= 40;
                    RectObject obj = DesignerPanel.this.getObjectAt(p);
                    DesignerPanel.this.setCursor(obj != null ? Cursor.getPredefinedCursor(12) : Cursor.getDefaultCursor());
                }
            });
            this.addKeyListener(new KeyAdapter(){

                @Override
                public void keyPressed(KeyEvent e) {
                    if (e.getKeyCode() == 127 && DesignerPanel.this.selectedObject != null) {
                        DesignerPanel.this.deleteObject(DesignerPanel.this.selectedObject);
                        DesignerPanel.this.selectedObject = null;
                        DesignerPanel.this.repaint();
                    } else if (e.getKeyCode() == 90 && e.isControlDown()) {
                        DesignerPanel.this.undo();
                    }
                }
            });
            this.setFocusable(true);
        }

        private RectObject getObjectAt(Point p) {
            if (this.checkpoint != null && this.checkpoint.rect.contains(p)) {
                return this.checkpoint;
            }
            for (RectObject obj : this.leftPushBlocks) {
                if (!obj.rect.contains(p)) continue;
                return obj;
            }
            for (RectObject obj : this.hazards) {
                if (!obj.rect.contains(p)) continue;
                return obj;
            }
            for (RectObject obj : this.platforms) {
                if (!obj.rect.contains(p)) continue;
                return obj;
            }
            return null;
        }

        private void deleteObjectAt(Point p) {
            RectObject obj = this.getObjectAt(p);
            if (obj != null) {
                this.deleteObject(obj);
            }
        }

        private void deleteObject(RectObject obj) {
            if (obj == this.checkpoint) {
                this.checkpoint = null;
            }
            this.platforms.remove(obj);
            this.hazards.remove(obj);
            this.leftPushBlocks.remove(obj);
        }

        private void saveSnapshot() {
            this.history.push(new LevelSnapshot(this.platforms, this.hazards, this.leftPushBlocks, this.checkpoint));
        }

        private void undo() {
            if (!this.history.isEmpty()) {
                LevelSnapshot snapshot = this.history.pop();
                this.platforms = new ArrayList<RectObject>(snapshot.platforms);
                this.hazards = new ArrayList<RectObject>(snapshot.hazards);
                this.leftPushBlocks = new ArrayList<RectObject>(snapshot.leftPushBlocks);
                this.checkpoint = snapshot.checkpoint;
                this.repaint();
            }
        }

        private void clearLevel() {
            this.platforms.clear();
            this.hazards.clear();
            this.leftPushBlocks.clear();
            this.checkpoint = null;
            this.history.clear();
            this.repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D)g;
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2d.translate(0, 40);
            g2d.drawRect(0, 0, 799, 599);
            g2d.setColor(new Color(200, 200, 200));
            g2d.setStroke(new BasicStroke(0.5f));
            int i = 0;
            while (i <= 800) {
                g2d.drawLine(i, 0, i, 600);
                i += 20;
            }
            i = 0;
            while (i <= 600) {
                g2d.drawLine(0, i, 800, i);
                i += 20;
            }
            g2d.setColor(new Color(100, 150, 100));
            for (RectObject platform : this.platforms) {
                g2d.fillRect(platform.rect.x, platform.rect.y, platform.rect.width, platform.rect.height);
                if (platform != this.selectedObject) continue;
                g2d.setColor(Color.YELLOW);
                g2d.setStroke(new BasicStroke(2.0f));
                g2d.drawRect(platform.rect.x, platform.rect.y, platform.rect.width - 1, platform.rect.height - 1);
                g2d.setColor(new Color(100, 150, 100));
            }
            g2d.setColor(new Color(200, 50, 50));
            for (RectObject hazard : this.hazards) {
                g2d.fillRect(hazard.rect.x, hazard.rect.y, hazard.rect.width, hazard.rect.height);
                if (hazard != this.selectedObject) continue;
                g2d.setColor(Color.YELLOW);
                g2d.setStroke(new BasicStroke(2.0f));
                g2d.drawRect(hazard.rect.x, hazard.rect.y, hazard.rect.width - 1, hazard.rect.height - 1);
                g2d.setColor(new Color(200, 50, 50));
            }
            g2d.setColor(new Color(150, 100, 200));
            for (RectObject block : this.leftPushBlocks) {
                g2d.fillRect(block.rect.x, block.rect.y, block.rect.width, block.rect.height);
                g2d.setColor(new Color(100, 50, 150));
                g2d.setStroke(new BasicStroke(1.0f));
                g2d.drawLine(block.rect.x + 5, block.rect.y + block.rect.height / 2, block.rect.x + block.rect.width - 5, block.rect.y + block.rect.height / 2);
                g2d.setColor(new Color(150, 100, 200));
                if (block != this.selectedObject) continue;
                g2d.setColor(Color.YELLOW);
                g2d.setStroke(new BasicStroke(2.0f));
                g2d.drawRect(block.rect.x, block.rect.y, block.rect.width - 1, block.rect.height - 1);
                g2d.setColor(new Color(150, 100, 200));
            }
            if (this.checkpoint != null) {
                g2d.setColor(new Color(50, 150, 200));
                g2d.fillRect(this.checkpoint.rect.x, this.checkpoint.rect.y, this.checkpoint.rect.width, this.checkpoint.rect.height);
                g2d.setColor(Color.WHITE);
                g2d.drawString("GOAL", this.checkpoint.rect.x + 5, this.checkpoint.rect.y + 20);
                if (this.checkpoint == this.selectedObject) {
                    g2d.setColor(Color.YELLOW);
                    g2d.setStroke(new BasicStroke(2.0f));
                    g2d.drawRect(this.checkpoint.rect.x, this.checkpoint.rect.y, this.checkpoint.rect.width - 1, this.checkpoint.rect.height - 1);
                }
            }
            if (this.isDrawing) {
                // empty if block
            }
            g2d.translate(0, -40);
            g2d.setColor(new Color(70, 70, 70));
            g2d.setFont(new Font("Arial", 0, 10));
            g2d.drawString("Green: Platforms | Red: Hazards | Blue: Checkpoint | Purple: Left Push Block", 10, 20);
            g2d.drawString("Drag to draw | Click & drag to move | Right-click to delete | Delete key to remove selected", 10, 35);
        }

        public String generateJavaCode() {
            StringBuilder code = new StringBuilder();
            int levelNumber = 1;
            code.append("// Generated by Level Designer\n\n");
            code.append("List<Rectangle> lvl").append(levelNumber).append(" = new ArrayList<>();\n");
            for (RectObject platform : this.platforms) {
                code.append("lvl").append(levelNumber).append(".add(new Rectangle(").append(platform.rect.x).append(", ").append(platform.rect.y).append(", ").append(platform.rect.width).append(", ").append(platform.rect.height).append("));\n");
            }
            if (this.checkpoint != null) {
                code.append("Rectangle clear").append(levelNumber).append(" = new Rectangle(").append(this.checkpoint.rect.x).append(", ").append(this.checkpoint.rect.y).append(", ").append(this.checkpoint.rect.width).append(", ").append(this.checkpoint.rect.height).append(");\n");
            }
            if (!this.hazards.isEmpty()) {
                code.append("List<Rectangle> hazards").append(levelNumber).append(" = new ArrayList<>();\n");
                for (RectObject hazard : this.hazards) {
                    code.append("hazards").append(levelNumber).append(".add(new Rectangle(").append(hazard.rect.x).append(", ").append(hazard.rect.y).append(", ").append(hazard.rect.width).append(", ").append(hazard.rect.height).append("));\n");
                }
            } else {
                code.append("List<Rectangle> hazards").append(levelNumber).append(" = new ArrayList<>();\n");
            }
            if (!this.leftPushBlocks.isEmpty()) {
                code.append("List<Rectangle> leftPushBlocks").append(levelNumber).append(" = new ArrayList<>();\n");
                for (RectObject block : this.leftPushBlocks) {
                    code.append("leftPushBlocks").append(levelNumber).append(".add(new Rectangle(").append(block.rect.x).append(", ").append(block.rect.y).append(", ").append(block.rect.width).append(", ").append(block.rect.height).append("));\n");
                }
            }
            code.append("levels.add(new Level(lvl").append(levelNumber).append(", clear").append(levelNumber).append(", hazards").append(levelNumber);
            if (!this.leftPushBlocks.isEmpty()) {
                code.append(", leftPushBlocks").append(levelNumber);
            }
            code.append("));\n");
            return code.toString();
        }

        public void saveLevelToFile(File file) throws IOException {
            try (PrintWriter writer = new PrintWriter(new FileWriter(file))) {
                writer.println(this.platforms.size());
                for (RectObject p : this.platforms) {
                    writer.println(p.rect.x + "," + p.rect.y + "," + p.rect.width + "," + p.rect.height);
                }
                writer.println(this.hazards.size());
                for (RectObject h : this.hazards) {
                    writer.println(h.rect.x + "," + h.rect.y + "," + h.rect.width + "," + h.rect.height);
                }
                writer.println(this.leftPushBlocks.size());
                for (RectObject b : this.leftPushBlocks) {
                    writer.println(b.rect.x + "," + b.rect.y + "," + b.rect.width + "," + b.rect.height);
                }
                if (this.checkpoint != null) {
                    writer.println("1");
                    writer.println(this.checkpoint.rect.x + "," + this.checkpoint.rect.y + "," + this.checkpoint.rect.width + "," + this.checkpoint.rect.height);
                } else {
                    writer.println("0");
                }
            }
        }

        public void loadLevelFromFile(File file) throws IOException {
            this.platforms.clear();
            this.hazards.clear();
            this.leftPushBlocks.clear();
            this.checkpoint = null;
            try (Scanner scanner = new Scanner(file)) {
                int platformCount = scanner.nextInt();
                scanner.nextLine();
                for (int i = 0; i < platformCount; i++) {
                    String[] parts = scanner.nextLine().split(",");
                    this.platforms.add(new RectObject(new Rectangle(Integer.parseInt(parts[0]), Integer.parseInt(parts[1]), Integer.parseInt(parts[2]), Integer.parseInt(parts[3])), "Platform"));
                }
                int hazardCount = scanner.nextInt();
                scanner.nextLine();
                for (int i = 0; i < hazardCount; i++) {
                    String[] parts = scanner.nextLine().split(",");
                    this.hazards.add(new RectObject(new Rectangle(Integer.parseInt(parts[0]), Integer.parseInt(parts[1]), Integer.parseInt(parts[2]), Integer.parseInt(parts[3])), "Hazard"));
                }
                int blockCount = scanner.nextInt();
                scanner.nextLine();
                for (int i = 0; i < blockCount; i++) {
                    String[] parts = scanner.nextLine().split(",");
                    this.leftPushBlocks.add(new RectObject(new Rectangle(Integer.parseInt(parts[0]), Integer.parseInt(parts[1]), Integer.parseInt(parts[2]), Integer.parseInt(parts[3])), "Left Push Block"));
                }
                int checkpointCount = scanner.nextInt();
                if (checkpointCount > 0) {
                    scanner.nextLine();
                    String[] parts = scanner.nextLine().split(",");
                    this.checkpoint = new RectObject(new Rectangle(Integer.parseInt(parts[0]), Integer.parseInt(parts[1]), Integer.parseInt(parts[2]), Integer.parseInt(parts[3])), "Checkpoint");
                }
            }
            this.repaint();
        }
    }

    static class LevelSnapshot {
        List<RectObject> platforms;
        List<RectObject> hazards;
        List<RectObject> leftPushBlocks;
        RectObject checkpoint;

        LevelSnapshot(List<RectObject> platforms, List<RectObject> hazards, List<RectObject> leftPushBlocks, RectObject checkpoint) {
            this.platforms = new ArrayList<RectObject>(platforms);
            this.hazards = new ArrayList<RectObject>(hazards);
            this.leftPushBlocks = new ArrayList<RectObject>(leftPushBlocks);
            this.checkpoint = checkpoint;
        }
    }

    static class RectObject {
        Rectangle rect;
        String type;

        RectObject(Rectangle rect, String type) {
            this.rect = rect;
            this.type = type;
        }
    }
}

