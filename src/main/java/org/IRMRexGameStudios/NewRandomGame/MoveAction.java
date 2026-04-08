package org.IRMRexGameStudios.NewRandomGame;

import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

public class MoveAction extends AbstractAction {
    private final GamePanel gamePanel;
    private final int dx;
    private final int dy;

    public MoveAction(GamePanel gamePanel, int dx, int dy) {
        this.gamePanel = gamePanel;
        this.dx = dx;
        this.dy = dy;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        this.gamePanel.performMove(this.dx, this.dy);
    }
}
