package org.IRMRexGameStudios.NewRandomGame;

import javax.swing.JPanel;

public class enableHardMode extends JPanel {
    private hardModeLevels hardModeManager = new hardModeLevels();
    private boolean hardModeEnabled = false;

    public void enableHardMode(int panelWidth, int panelHeight) {
        this.hardModeManager.initLevels(panelWidth, panelHeight);
        this.hardModeEnabled = true;
    }

    public void disableHardMode() {
        this.hardModeEnabled = false;
    }

    public boolean isHardModeEnabled() {
        return this.hardModeEnabled;
    }

    public hardModeLevels getHardModeManager() {
        return this.hardModeManager;
    }
}
