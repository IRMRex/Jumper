package org.IRMRexGameStudios.NewRandomGame;

import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.List;

public class LevelManager {
    private final List<Level> levels = new ArrayList<>();
    private int currentLevelIndex = 0;

    public LevelManager() {
        this.levels.clear();
    }

    public void initLevels(int panelWidth, int panelHeight) {
        int pw = panelWidth;
        int ph = panelHeight;

        ArrayList<Rectangle> lvl1 = new ArrayList<>();
        lvl1.add(new Rectangle(0, ph - 20, pw, 20));
        lvl1.add(new Rectangle(100, ph - 110, 200, 16));
        lvl1.add(new Rectangle(350, ph - 210, 160, 16));
        Rectangle clear1 = new Rectangle(560, ph - 250 - 16, 40, 40);
        ArrayList<Rectangle> hazards1 = new ArrayList<>();

        ArrayList<Rectangle> lvl2 = new ArrayList<>();
        lvl2.add(new Rectangle(0, ph - 20, pw, 20));
        lvl2.add(new Rectangle(110, ph - 100, 160, 16));
        lvl2.add(new Rectangle(320, ph - 190, 220, 16));
        lvl2.add(new Rectangle(560, ph - 200, 140, 16));
        Rectangle clear2 = new Rectangle(680, ph - 380 - 16, 40, 40);
        ArrayList<Rectangle> hazards2 = new ArrayList<>();
        hazards2.add(new Rectangle(400, ph - 200 - 10, 40, 20));

        ArrayList<Rectangle> lvl3 = new ArrayList<>();
        lvl3.add(new Rectangle(0, ph - 20, pw, 20));
        lvl3.add(new Rectangle(150, ph - 110, 110, 16));
        lvl3.add(new Rectangle(300, ph - 220, 180, 16));
        lvl3.add(new Rectangle(530, ph - 300, 160, 16));
        Rectangle clear3 = new Rectangle(700, ph - 350 - 16, 40, 40);
        ArrayList<Rectangle> hazards3 = new ArrayList<>();
        hazards3.add(new Rectangle(150, ph - 130, 40, 20));

        ArrayList<Rectangle> lvl4 = new ArrayList<>();
        lvl4.add(new Rectangle(0, ph - 20, pw, 20));
        lvl4.add(new Rectangle(110, ph - 130, 160, 16));
        lvl4.add(new Rectangle(320, ph - 200, 160, 16));
        lvl4.add(new Rectangle(520, ph - 240, 140, 16));
        Rectangle clear4 = new Rectangle(700, ph - 300 - 16, 40, 40);
        ArrayList<Rectangle> hazards4 = new ArrayList<>();
        hazards4.add(new Rectangle(360, ph - 210, 20, 10));

        ArrayList<Rectangle> lvl5 = new ArrayList<>();
        lvl5.add(new Rectangle(0, ph - 30, pw, 30));
        lvl5.add(new Rectangle(200, ph - 140, 150, 18));
        lvl5.add(new Rectangle(400, ph - 250, 150, 16));
        Rectangle clear5 = new Rectangle(550, ph - 300 - 16, 40, 40);
        ArrayList<Rectangle> hazards5 = new ArrayList<>();
        hazards5.add(new Rectangle(250, ph - 150 - 10, 60, 20));
        hazards5.add(new Rectangle(400, ph - 260 - 10, 60, 25));

        ArrayList<Rectangle> lvl6 = new ArrayList<>();
        lvl6.add(new Rectangle(0, ph - 30, pw, 30));
        lvl6.add(new Rectangle(200, ph - 145, 150, 18));
        Rectangle clear6 = new Rectangle(300, ph - 300 - 16, 40, 40);
        ArrayList<Rectangle> hazards6 = new ArrayList<>();

        ArrayList<Rectangle> lvl7 = new ArrayList<>();
        lvl7.add(new Rectangle(0, ph - 30, pw, 30));
        lvl7.add(new Rectangle(200, ph - 140, 150, 18));
        Rectangle clear7 = new Rectangle(300, ph - 400 - 16, 40, 40);
        ArrayList<Rectangle> hazards7 = new ArrayList<>();
        hazards7.add(new Rectangle(250, ph - 150 - 10, 60, 20));

        ArrayList<Rectangle> lvl8 = new ArrayList<>();
        lvl8.add(new Rectangle(0, ph - 30, pw, 30));
        lvl8.add(new Rectangle(200, ph - 140, 150, 18));
        lvl8.add(new Rectangle(400, ph - 250, 150, 16));
        Rectangle clear8 = new Rectangle(600, ph - 400 - 16, 40, 40);
        ArrayList<Rectangle> hazards8 = new ArrayList<>();
        hazards8.add(new Rectangle(250, ph - 150 - 10, 60, 20));

        ArrayList<Rectangle> lvl9 = new ArrayList<>();
        lvl9.add(new Rectangle(0, ph - 30, pw, 30));
        lvl9.add(new Rectangle(200, ph - 140, 150, 18));
        lvl9.add(new Rectangle(400, ph - 250, 150, 16));
        Rectangle clear9 = new Rectangle(650, ph - 450 - 16, 40, 40);
        ArrayList<Rectangle> hazards9 = new ArrayList<>();
        ArrayList<Rectangle> push9 = new ArrayList<>();
        push9.add(new Rectangle(250, ph - 200, 50, 18));

        ArrayList<Rectangle> lvl10 = new ArrayList<>();
        lvl10.add(new Rectangle(0, ph - 30, pw, 30));
        lvl10.add(new Rectangle(200, ph - 140, 150, 18));
        lvl10.add(new Rectangle(400, ph - 250, 150, 16));
        Rectangle clear10 = new Rectangle(650, ph - 600 - 16, 40, 40);
        ArrayList<Rectangle> hazards10 = new ArrayList<>();
        hazards10.add(new Rectangle(250, ph - 150 - 10, 60, 20));
        ArrayList<Rectangle> push10 = new ArrayList<>();
        push10.add(new Rectangle(250, ph - 200, 50, 18));
        push10.add(new Rectangle(450, ph - 480, 50, 18));

        ArrayList<Rectangle> lvl11 = new ArrayList<>();
        lvl11.add(new Rectangle(1, 542, 795, 30));
        lvl11.add(new Rectangle(102, 461, 55, 16));
        lvl11.add(new Rectangle(242, 503, 78, 17));
        lvl11.add(new Rectangle(182, 402, 58, 17));
        lvl11.add(new Rectangle(262, 362, 62, 16));
        lvl11.add(new Rectangle(363, 360, 80, 17));
        Rectangle clear11 = new Rectangle(401, 319, 40, 34);
        ArrayList<Rectangle> hazards11 = new ArrayList<>();
        hazards11.add(new Rectangle(322, 501, 62, 17));
        hazards11.add(new Rectangle(363, 341, 17, 16));

        ArrayList<Rectangle> lvl12 = new ArrayList<>();
        lvl12.add(new Rectangle(0, 570, pw, 30));
        lvl12.add(new Rectangle(81, 480, 61, 20));
        lvl12.add(new Rectangle(177, 441, 49, 17));
        lvl12.add(new Rectangle(229, 443, 76, 14));
        lvl12.add(new Rectangle(301, 301, 59, 20));
        lvl12.add(new Rectangle(323, 442, 78, 17));
        lvl12.add(new Rectangle(403, 401, 36, 17));
        lvl12.add(new Rectangle(442, 343, 47, 20));
        lvl12.add(new Rectangle(382, 302, 40, 36));
        Rectangle clear12 = new Rectangle(321, 263, 39, 31);
        ArrayList<Rectangle> hazards12 = new ArrayList<>();
        hazards12.add(new Rectangle(241, 423, 56, 15));
        hazards12.add(new Rectangle(323, 462, 76, 73));
        ArrayList<Rectangle> push12 = new ArrayList<>();
        push12.add(new Rectangle(180, 401, 43, 17));

        this.levels.clear();
        this.levels.add(new Level(lvl1, clear1, hazards1));
        this.levels.add(new Level(lvl2, clear2, hazards2));
        this.levels.add(new Level(lvl3, clear3, hazards3));
        this.levels.add(new Level(lvl4, clear4, hazards4));
        this.levels.add(new Level(lvl5, clear5, hazards5));
        this.levels.add(new Level(lvl6, clear6, hazards6));
        this.levels.add(new Level(lvl7, clear7, hazards7));
        this.levels.add(new Level(lvl8, clear8, hazards8));
        this.levels.add(new Level(lvl9, clear9, hazards9, push9));
        this.levels.add(new Level(lvl10, clear10, hazards10, push10));
        this.levels.add(new Level(lvl11, clear11, hazards11));
        this.levels.add(new Level(lvl12, clear12, hazards12, push12));
    }

    public Level getCurrentLevel() {
        if (this.currentLevelIndex >= 0 && this.currentLevelIndex < this.levels.size()) {
            return this.levels.get(this.currentLevelIndex);
        }
        return null;
    }

    public void nextLevel() {
        this.currentLevelIndex++;
        if (this.currentLevelIndex >= this.levels.size()) {
            System.out.println("You win! All levels complete.");
            this.currentLevelIndex = 0;
        }
    }

    public void resetToLevel(int index) {
        if (index >= 0 && index < this.levels.size()) {
            this.currentLevelIndex = index;
        }
    }

    public int getCurrentLevelIndex() {
        return this.currentLevelIndex;
    }

    public int getTotalLevels() {
        return this.levels.size();
    }

    public List<Level> getAllLevels() {
        return this.levels;
    }
}
