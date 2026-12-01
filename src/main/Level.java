package main;

import java.util.LinkedList;

import levelObject.LevelGoal;
import levelObject.LevelObject;
import levelObject.interactableLevelObject.InteractableLevelObject;
import levelObject.walls.InteractableWall;
import levelObject.walls.Wall;

public class Level {
    private LinkedList<InteractableLevelObject> levelObjects = new LinkedList<InteractableLevelObject>();
    private LinkedList<Wall> levelWalls = new LinkedList<Wall>();
    private LevelGoal levelGoal;

    private int playerX;
    private int playerY;

    public Level(int goalX, int goalY, int playerX, int playerY,  LevelObject... objs) {
        this.levelGoal = new LevelGoal(goalX, goalY);
        this.playerX = playerX;
        this.playerY = playerY;
        
        for (LevelObject o : objs) {
            if (o instanceof InteractableLevelObject) {
                o.setLevel(this);
                InteractableLevelObject intLvlObj = (InteractableLevelObject) o;
                for (LevelObject child : intLvlObj.getChildren()) {
                    if (child instanceof Wall) {
                        levelWalls.add((Wall) child);
                    }
                }
                levelObjects.add(intLvlObj);
            } else if (o instanceof Wall) {
                Wall wallObj = (Wall) o;
                levelWalls.add(wallObj);
            }
        }
    }

    public Level() {
        this(-100, -100, 200, 200);
    }

    public LevelGoal getGoal() {
        return this.levelGoal;
    }

    public int getPlayerX() {
        return this.playerX;
    }

    public int getPlayerY() {
        return this.playerY;
    }

    public LinkedList<InteractableLevelObject> getLevelObjects() {
        return this.levelObjects;
    }

    public LinkedList<Wall> getLevelWalls() {
        return this.levelWalls;
    }

    public void checkInteractableWallCollisions(Player player) {
        for (Wall wall : this.getLevelWalls()) {
            if (wall instanceof InteractableWall) {
                InteractableWall intWall = (InteractableWall) wall;
                if (intWall.getState()) {
                    continue;
                }

                if (player.isTouching(intWall)) {
                    
                }
            }
        }
    }
}
