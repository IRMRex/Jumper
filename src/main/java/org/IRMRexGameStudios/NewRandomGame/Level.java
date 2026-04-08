package org.IRMRexGameStudios.NewRandomGame;

import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.List;

public class Level {
    public final List<Rectangle> platforms;
    public final Rectangle checkpoint;
    public final List<Rectangle> hazards;
    public final List<Rectangle> pushPlatforms;

    public Level(List<Rectangle> platforms, Rectangle checkpoint, List<Rectangle> hazards) {
        this(platforms, checkpoint, hazards, new ArrayList<>());
    }

    public Level(List<Rectangle> platforms, Rectangle checkpoint,
                 List<Rectangle> hazards, List<Rectangle> pushPlatforms) {
        this.platforms = platforms;
        this.checkpoint = checkpoint;
        this.hazards = hazards;
        this.pushPlatforms = pushPlatforms;
    }
}
