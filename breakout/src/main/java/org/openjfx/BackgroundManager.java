package org.openjfx;

import javafx.scene.image.Image;

import org.openjfx.Main.BreakOut;

import javafx.scene.canvas.GraphicsContext;

public class BackgroundManager {
    private Image background;

    public void setBackground(String path) {
        background = new Image(path);
    }
    

    public void drawBackground(GraphicsContext gc) {
        if (background != null) {
            gc.drawImage(background, 0, 0, BreakOut.getScreenWidth(), BreakOut.getScreenHeight());
        }
    }
}
