package levelObject;

public class LevelGoal extends LevelObject {
    private boolean toNextLevel = false;

    public LevelGoal(int x, int y) {
        super(x-24, y-24, 48, 48);
    }

    public boolean toNextLevel() {
        return this.toNextLevel;
    }

    public void nextLevel() {
        this.toNextLevel = true;
    }
}
