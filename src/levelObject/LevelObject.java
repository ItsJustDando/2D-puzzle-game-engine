package levelObject;

import javafx.geometry.Rectangle2D;
import main.Level;

public class LevelObject {
    private final int x;
    private final int y;

    private final int w;
    private final int h;

    private Level myLevel;
    private boolean isSolid;

    protected LevelObject(int x, int y, int w, int h, boolean isSolid) {
        this.x = x;
        this.y = y;

        this.w = w;
        this.h = h;

        this.isSolid = isSolid;
    }

    protected LevelObject(int x, int y, int w, int h) {
        this(x, y, w, h, false);
    }

    public void setLevel(Level myLevel) {
        this.myLevel = myLevel;
    }

    public Level getLevel() {
        return this.myLevel;
    }

    public boolean isSolid() {
        return this.isSolid;
    }

    public void setSolid(boolean isSolid) {
        this.isSolid = isSolid;
    }
    
    public int getX() {
        return this.x;
    }

    public int getY() {
        return this.y;
    }

    public int getWidth() {
        return this.w;
    }

    public int getHeight() {
        return this.h;
    }
    
    public Rectangle2D getHitbox() {
        return new Rectangle2D(this.x, this.y, this.w, this.h);
    }
}
