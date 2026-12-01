package levelObject.interactableLevelObject;

import java.util.LinkedList;

import javafx.scene.paint.Color;
import levelObject.LevelObject;
import levelObject.LevelObjectColor;
import levelObject.walls.InteractableWall;

public class InteractableLevelObject extends LevelObject {
    private final LinkedList<LevelObject> children = new LinkedList<LevelObject>();

    private final LevelObjectColor color;
    private Color currentColor;

    protected boolean state;

    private final InteractableLevelObjectType interactableType;

    protected InteractableLevelObject(
        int x, 
        int y, 
        int w, 
        int h,
        InteractableLevelObjectType interactableType,
        LevelObjectColor color,
        LevelObject... children
    ) {
        super(x, y, w, h);

        this.state = true;

        this.color = color;
        this.currentColor = this.color.getOn();

        this.interactableType = interactableType;

        for (LevelObject child : children) {
            if ((child instanceof InteractableWall)) {
                InteractableWall wallChild = (InteractableWall) child;
                wallChild.setLevelObjectColor(this.getColor());
                this.children.add(child);
            }
        }
    }

    public InteractableLevelObjectType getType() {
        return this.interactableType;
    }

    public void setColor(Color color) {
        this.currentColor = color;
    }

    public LevelObjectColor getColor() {
        return this.color;
    }

    public Color getCurrentColor() {
        return this.currentColor;
    }

    public LinkedList<LevelObject> getChildren() {
        return this.children;
    }

    public boolean getState() {
        return state;
    }

    public void setState(boolean state, boolean setChildrenState) {
        this.setColor(this.getColor().ofState(state));
        this.state = state;

        if (!setChildrenState) return;
        for(LevelObject child : this.getChildren()) {
            if (child instanceof InteractableWall) {
                InteractableWall wallChild = (InteractableWall) child;
                wallChild.setState(state);
            }
        }
    }

    public void setState(boolean state) {
        this.setState(state, true);
    }

    public void toggleState() {
        this.setState(!this.getState(), false);
        for(LevelObject child : this.getChildren()) {
            if (child instanceof InteractableWall) {
                InteractableWall wallChild = (InteractableWall) child;
                wallChild.toggleState();
            }
        }
    }

}
