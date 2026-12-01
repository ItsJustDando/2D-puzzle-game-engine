package levelObject;

import javafx.scene.paint.Color;

public enum LevelObjectColor {
    NONE(null, null),
    RED(Color.valueOf("#FF0000FF"), Color.valueOf("#FF000080")),
    GREEN(Color.GREEN, Color.DARKGREEN),
    BLUE(Color.SLATEBLUE, Color.DARKSLATEBLUE);

    private final Color onColor;
    private final Color offColor;

    private LevelObjectColor(Color onColor, Color offColor) {
        this.onColor = onColor;
        this.offColor = offColor;
    }

    public Color getOn() {
        return this.onColor;
    }

    public Color getOff() {
        return this.offColor;
    }

    public Color ofState(boolean state) {
        if (state) return this.onColor;
        return this.offColor;
    }
}
