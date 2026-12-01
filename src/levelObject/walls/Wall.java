package levelObject.walls;

import levelObject.LevelObject;

public class Wall extends LevelObject {
    private final WallType wallType;

    public Wall(int x1, int y1, int x2, int y2) {
        super(x1, y1, x2-x1, y2-y1, true);
        this.wallType = WallType.BASIC;
    }

    protected Wall(int x1, int y1, int x2, int y2, WallType wallType, boolean isSolid) {
        super(x1, y1, x2-x1, y2-y1, isSolid);
        this.wallType = wallType;
    }

    public WallType getType() {
        return this.wallType;
    }
}
