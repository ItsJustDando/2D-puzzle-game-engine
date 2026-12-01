package main;

import java.util.LinkedList;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.shape.ArcType;
import javafx.stage.Stage;
import levelObject.LevelGoal;
import levelObject.LevelObjectColor;
import levelObject.interactableLevelObject.Button;
import levelObject.interactableLevelObject.InteractableLevelObject;
import levelObject.interactableLevelObject.Switch;
import levelObject.walls.InteractableWall;
import levelObject.walls.Wall;

public class Main extends Application {
    private final int gameW = 600;
    private final int gameH = 600;

    private final int playerSpeed = 2;

    private LinkedList<String> keysDown = new LinkedList<String>();

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        Canvas canvas = new Canvas(gameW, gameH);
        GraphicsContext canvasGC = canvas.getGraphicsContext2D();

        Group root = new Group();
        root.getChildren().add(canvas);
        
        primaryStage.setTitle("Puzzle Game");
        primaryStage.setResizable(false);
        primaryStage.setScene(new Scene(root));
        primaryStage.getScene().setFill(Color.valueOf("#343434"));
        primaryStage.show();

        // create objects for testing
        Level level1 = new Level(
            176, 228, // goal pos
            40, 190, // player spawn point
            new Button(176, 320, LevelObjectColor.RED, 6,
                new InteractableWall(296, 294, 454, 306, true)
            ),
            new Wall(100, 149, 456, 161), // middle horizontal wall
            new Wall(444, -10, 456, 610), // far right wall
            new Wall(100, 294, 306, 306), // bottom horizontal wall
            new Wall(94, 100, 106, 500), // far left wall
            new Wall(-10, 100, 106, 112) // top horizontal wall
        );

        Level finalLevel = new Level();

        Player player = new Player(400, 200, canvas.getWidth(), canvas.getHeight());
        player.setLevel(level1);

        LevelGroup levels = new LevelGroup(level1, finalLevel);

        primaryStage.getScene().setOnKeyPressed(event -> {
            String key = event.getText();

            if (key.equals(" ")) {
                //System.out.println("space was pressed, checking for interaction");
                player.doInteract();
            }

            if (keysDown.indexOf(key) == -1) {
                if (key.equals("w") || key.equals("a") || key.equals("s") || key.equals("d")) {
                    keysDown.add(key);
                }
            }
        });

        primaryStage.getScene().setOnKeyReleased(event -> {
            String key = event.getText();
            int keyIndex = keysDown.indexOf(key);
            if (keyIndex != -1) {
                keysDown.remove(keyIndex);
            }
        });

        AnimationTimer stepEvent = new AnimationTimer() {
            @Override
            public void handle(long now) {
                if (keysDown.size() > 0) {
                    for (String k : keysDown) {
                        if (k.equals("w")) {
                            player.move(0, -playerSpeed);
                        } else if (k.equals("a")) {
                            player.move(-playerSpeed, 0);
                        } else if (k.equals("s")) {
                            player.move(0, playerSpeed);
                        } else if (k.equals("d")) {
                            player.move(playerSpeed, 0);
                        }
                    }
                }

                //levels.get().checkInteractableWallCollisions();
                
                if (levels.get().getGoal().toNextLevel()) {
                    levels.nextLevel();
                    player.setLevel(levels.get());
                    System.out.println("next level");
                }

                updateGame(canvasGC, player, levels.get());
            }
        };
        stepEvent.start();
        updateGame(canvasGC, player, level1);
    }

    public void updateGame(GraphicsContext canvasGC, Player player, Level level) {
        canvasGC.clearRect(0, 0, gameW, gameH);

        LinkedList<InteractableLevelObject> levelObjects = level.getLevelObjects();
        for (InteractableLevelObject obj : levelObjects) {
            switch (obj.getType()) {
                case SWITCH:
                    canvasGC.setFill(Color.BLACK);
                    canvasGC.fillRoundRect(obj.getX(), obj.getY(), obj.getWidth(), obj.getHeight(), 6, 6);

                    canvasGC.setFill(obj.getCurrentColor());
                    canvasGC.fillRoundRect(obj.getX(), obj.getY(), obj.getWidth(), obj.getHeight(), 6, 6);
                    break;

                case BUTTON:
                    Button buttonObj = (Button) obj;
                    canvasGC.setFill(Color.BLACK);
                    canvasGC.fillOval(buttonObj.getX(), buttonObj.getY(), buttonObj.getWidth(), buttonObj.getHeight());

                    double cooldownTime = buttonObj.getCooldownTime();
                    double angle = ((cooldownTime - buttonObj.getCooldown()) / cooldownTime) * 360;
                    canvasGC.setFill(buttonObj.getCurrentColor());
                    canvasGC.fillArc(buttonObj.getX(), buttonObj.getY(), buttonObj.getWidth(), buttonObj.getHeight(), 90, angle, ArcType.ROUND);

                    canvasGC.setFill(Color.WHITE);
                    canvasGC.fillText(Integer.toString((int)Math.ceil(buttonObj.getCooldown())), buttonObj.getX()+buttonObj.getWidth()/2, buttonObj.getY()+buttonObj.getHeight()/2);
                    break;
            }
        }

        LinkedList<Wall> levelWalls = level.getLevelWalls();
        for (Wall wall : levelWalls) {
            switch (wall.getType()) {
                case BASIC:
                    canvasGC.setFill(Color.BLACK);
                    canvasGC.fillRect(wall.getX(), wall.getY(), wall.getWidth(), wall.getHeight());

                    canvasGC.setFill(Color.GRAY);
                    canvasGC.fillRect(wall.getX()+2, wall.getY()+2, wall.getWidth()-4, wall.getHeight()-4);
                    break;
            
                case INTERACTABLE:
                    InteractableWall intWall = (InteractableWall) wall;

                    canvasGC.setFill(Color.BLACK);
                    canvasGC.fillRect(intWall.getX(), intWall.getY(), intWall.getWidth(), intWall.getHeight());

                    canvasGC.setFill(intWall.getCurrentColor());
                    canvasGC.fillRect(intWall.getX()+2, intWall.getY()+2, intWall.getWidth()-4, intWall.getHeight()-4);
                    break;
            }
        }

        // Color[] testColor = {Color.LIGHTGRAY, Color.GRAY, Color.DARKGRAY, Color.DIMGRAY};
        // for (int i = 0; i < testColor.length; i++) {
        //     canvasGC.setFill(testColor[i]);
        //     canvasGC.fillRect(40*i, gameH-40, 40, 40);
        // }

        LevelGoal levelGoal = level.getGoal();
        canvasGC.setFill(Color.BLACK);
        canvasGC.fillOval(levelGoal.getX(), levelGoal.getY(), levelGoal.getWidth(), levelGoal.getHeight());
        
        canvasGC.setFill(Color.WHITE);
        canvasGC.fillRoundRect(player.getX(), player.getY(), player.getSize(), player.getSize(), 6, 6);
    }

}
