package levelObject.interactableLevelObject;

public enum InteractableLevelObjectType {
    SWITCH("switch"),
    BUTTON("button");

    private final String val;

    private InteractableLevelObjectType(String val) {
        this.val = val;
    }

    public String get() {
        return this.val;
    }
}
