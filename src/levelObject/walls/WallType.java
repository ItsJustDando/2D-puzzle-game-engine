package levelObject.walls;

public enum WallType {
    BASIC("basic"),
    INTERACTABLE("interactable");

    private final String val;

    private WallType(String val) {
        this.val = val;
    }

    public String get() {
        return this.val;
    }
}
