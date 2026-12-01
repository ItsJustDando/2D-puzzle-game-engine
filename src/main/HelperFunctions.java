package main;

import javafx.geometry.Insets;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.paint.Color;

public class HelperFunctions {
    public static Background background(Color col, CornerRadii rad, Insets insets) {
        return new Background(new BackgroundFill(col, rad, insets));
    }
}
