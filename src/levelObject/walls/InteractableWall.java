package levelObject.walls;

import javafx.scene.paint.Color;
import levelObject.LevelObjectColor;

public class InteractableWall extends Wall {
    private LevelObjectColor color = LevelObjectColor.NONE;
    private Color currentColor = this.color.getOn();

    private boolean state = false;

    public InteractableWall(int x1, int y1, int x2, int y2, boolean isSolid) {
        super(x1, y1, x2, y2, WallType.INTERACTABLE, isSolid);
        this.setState(isSolid);
    }

    public void setColor(Color color) {
        this.currentColor = color;
    }

    public void setLevelObjectColor(LevelObjectColor color) {
        this.color = color;
        this.setState(this.getState());
    }

    public LevelObjectColor getColor() {
        return this.color;
    }

    public Color getCurrentColor() {
        return this.currentColor;
    }

    public boolean getState() {
        return state;
    }

    public void setState(boolean state) {
        this.setColor(this.getColor().ofState(state));
        this.setSolid(state);
        this.state = state;
    }

    public void toggleState() {
        this.setState(!this.getState());
    }
}
