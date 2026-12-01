package main;

import java.util.LinkedList;

import javafx.geometry.Rectangle2D;
import levelObject.LevelGoal;
import levelObject.LevelObject;
import levelObject.interactableLevelObject.Button;
import levelObject.interactableLevelObject.InteractableLevelObject;
import levelObject.interactableLevelObject.Switch;
import levelObject.walls.Wall;

public class Player {
    private int x;
    private int y;

    private Level currentLevel = null;

    private final int size = 24;

    private int gameWidth;
    private int gameHeight;

    public Player(int x, int y, double gameW, double gameH) {
        this.x = x;
        this.y = y;

        this.gameWidth = (int)gameW;
        this.gameHeight = (int)gameH;
    }

    public void setLevel(Level level) {
        this.currentLevel = level;
        this.setX(this.currentLevel.getPlayerX());
        this.setY(this.currentLevel.getPlayerY());
    }

    public Level getLevel() {
        return this.currentLevel;
    }

    public int getSize() {
        return this.size;
    }

    public int getX() {
        return this.x;
    }

    public int getY() {
        return this.y;
    }

    public void setPos(int x, int y) {
        this.x = x;
        this.y = y;
    } 

    public void setX(int x) {
        this.setPos(x, this.y);
    }

    public void setY(int y) {
        this.setPos(this.x, y);
    }

    public void move(int xChange, int yChange) {
        int newX = this.x+xChange;
        int newY = this.y+yChange;

        if ((newX < 0) || (newX+this.size > gameWidth)) {
            return;
        }

        if ((newY < 0) || (newY+this.size > gameHeight)) {
            return;
        }

        for (Wall wall : this.currentLevel.getLevelWalls()) {
            if (!wall.isSolid()) continue;
            
            Rectangle2D thisFutureHitbox = new Rectangle2D(newX, newY, this.getSize(), this.getSize());
            if (thisFutureHitbox.intersects(wall.getHitbox())) {
                return;
            }
        }

        this.setPos(newX, newY);
    }

    public Rectangle2D getHitbox() {
        return new Rectangle2D(this.x, this.y, this.getSize(), this.getSize());
    }

    public boolean isTouching(LevelObject other) {
        Rectangle2D otherHitbox = other.getHitbox();
        Rectangle2D thisHitbox = this.getHitbox();

        if (thisHitbox.intersects(otherHitbox)) {
            return true;
        }

        return false;
    }

    public void doInteract() {
        if (this.currentLevel == null) {
            return;
        }

        LevelGoal currentLevelGoal = this.getLevel().getGoal();
        if (this.isTouching(currentLevelGoal)) {
            currentLevelGoal.nextLevel();
        }
        
        LinkedList<InteractableLevelObject> levelObjects = this.getLevel().getLevelObjects();
        for (InteractableLevelObject obj : levelObjects) {
            if (this.isTouching(obj)) {
                switch (obj.getType()) {
                    case SWITCH:
                        Switch switchObj = (Switch) obj;
                        switchObj.toggleState();
                    break;
    
                    case BUTTON:
                        Button buttonObj = (Button) obj;
                        buttonObj.pushButton();
                    break;
                }
            }
        }
    }
}
