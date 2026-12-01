package levelObject.interactableLevelObject;

import javafx.animation.AnimationTimer;
import levelObject.LevelObject;
import levelObject.LevelObjectColor;

public class Button extends InteractableLevelObject {
    private double cooldown;
    private double cooldownTime;

    private final AnimationTimer recoilTimer = new AnimationTimer() {
        @Override
        public void handle(long now) {
            if (Math.round(cooldown+0.5) == 0.00) {
                recoilButton();
            } else {
                cooldown -= 0.02;
            }
        }
    };

    public Button(int x, int y, LevelObjectColor color, double cooldownTime, LevelObject... children) {
        super(x, y, 32, 32, InteractableLevelObjectType.BUTTON, color, children);
        this.cooldown = 0;
        this.cooldownTime = cooldownTime;
    }

    public Button(int x, int y, LevelObjectColor color, LevelObject... children) {
        this(x, y, color, 2, children);
    }

    public double getCooldown() {
        return this.cooldown;
    }

    public void setCooldown(double cooldown) {
        this.cooldown = cooldown;
    }

    public double getCooldownTime() {
        return this.cooldownTime;
    }

    public void setCooldownTime(double cooldownTime) {
        this.cooldownTime = cooldownTime;
    }

    private void recoilButton() {
        this.toggleState();
        recoilTimer.stop();
        System.out.println("button recoiled");
    }

    public void pushButton() {
        this.toggleState();
        this.setCooldown(this.cooldownTime);
        recoilTimer.start();
        System.out.println("button pushed");
    }
}
