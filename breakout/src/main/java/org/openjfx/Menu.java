package org.openjfx;

import javafx.scene.input.MouseEvent;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;
import javafx.util.Duration;

public class Menu {

    private static final int width = BreakOut.getScreenWidth();
	private static final int height = BreakOut.getScreenHeight();

    // Position et dimensions des boutons du menu
    Button btnPlay = new Button((width-150)/2, 250, 30);

    public void drawMenu(GraphicsContext gc) {
        // Fond noir pour le menu
        gc.setFill(Color.BLACK);
        gc.fillRect(0, 0, width, height);
        btnPlay.draw(gc, "Play");
    }

    
}