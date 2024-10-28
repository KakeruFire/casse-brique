package org.openjfx.Sprites;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import java.nio.file.Files;
import java.nio.file.Paths;

/**
     * La classe Sprite représente un Sprite du jeu
     * 
     * <h4>Voici les principales méthodes de la classe: </h4>
     * <ul>
     * <li><strong>draw(GraphicsContext</strong> :  Méthode qui affiche le sprite selon ses attributs</li>
     * </ul>
     * 
     * @author Elias Dai
     * @version 1.2
*/

public class Sprite {
    protected int posX, posY;//position en x et en y
    protected int width, height;//largeur et hauteur du sprite
    protected Image image;//Son image

    /**
     * Constructeur de la classe Sprite.
     * Initialise tous les attributs d'instance de Sprite.
     */
    public Sprite(int posX, int posY, int width, int height, String imageName) {
        this.posX = posX;
        this.posY = posY;
        this.width = width;
        this.height = height;
        if(imageName != "") this.setImage(imageName);
    }
    /**
     * Constructeur de la classe Sprite si il n'y a pas d'image.
     * Initialise tous les attributs d'instance de Sprite.
     */
    public Sprite(int posX, int posY, int width, int height){
        this(posX, posY, width, height, "");
    }

    public int getPosX() {
        return posX;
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
    public Image getImage(){
        return this.image;
    }

    /**
    * Méthode qui affiche le sprite selon ses attributs
    * @param gc le GraphicsContext ou le sprite sera affiché
    */
    public void draw(GraphicsContext gc) {
        if(this.image != null) gc.drawImage(image, posX, posY, width, height);
    }

    public void setImage(String imageName) {
        try {
            this.image = new Image(Files.newInputStream(Paths.get("src/main/resources/org/openjfx/Images/" + imageName)));

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
