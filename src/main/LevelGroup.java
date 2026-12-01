package main;

public class LevelGroup {
    private final Level[] levels;
    private int currentIndex = 0;

    public LevelGroup(Level... levels) {
        this.levels = levels;
    }

    public void nextLevel() {
        this.currentIndex += 1;
    }

    public Level get() {
        return this.levels[this.currentIndex];
    }

    public Level get(int index) {
        return this.levels[index];
    }
}
