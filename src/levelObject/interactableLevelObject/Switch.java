package levelObject.interactableLevelObject;

import levelObject.LevelObject;
import levelObject.LevelObjectColor;

public class Switch extends InteractableLevelObject {

    public Switch(int x, int y, LevelObjectColor color, LevelObject... children) {
        super(x, y, 32, 32, InteractableLevelObjectType.SWITCH, color, children);
    }
}
