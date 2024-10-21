package org.openjfx.Sprites;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import java.nio.file.Files;
import java.nio.file.Paths;
import javax.swing.text.html.ImageView;

public class Sprite {
    protected int posX, posY;
    protected int width, height;
    protected Image image;
    protected ImageView imgV;

    public Sprite(int posX, int posY, int width, int height, String imageName) {
        this.posX = posX;
        this.posY = posY;
        this.width = width;
        this.height = height;
        this.setImage(imageName);
    }

    public int getPosX() {
        return posX;
    }

    public ImageView getImgvV() {
        return imgV;
    }

    public int getPosY() {
        return posY;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public void setPosX(int posX) {
        this.posX = posX;
    }

    public void setPosY(int posY) {
        this.posY = posY;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    // Affiche le sprite
    public void draw(GraphicsContext gc) {
        gc.drawImage(image, posX, posY, width, height);
    }

    public void setImage(String imageName) {
        // Image
        try {
            this.image = new Image(
                    Files.newInputStream(Paths.get("src/main/resources/org/openjfx/Images/" + imageName)));

        } catch (Exception e) {
            
        }
    }
}
