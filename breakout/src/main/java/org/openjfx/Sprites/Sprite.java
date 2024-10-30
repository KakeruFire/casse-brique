package org.openjfx.Sprites;

import java.lang.reflect.Array;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;

/**
     * La classe Sprite représente un Sprite du jeu et elle hérite de hitbox car un Sprite est une 'boîte'.
     * Ne pas confondre Sprite et Hitbox bien que ces classes aient les même attribus
     * 
     * <h4>Voici les principales méthodes de la classe: </h4>
     * <ul>
     * <li><strong>draw(GraphicsContext gc)</strong> :  Méthode qui affiche le sprite selon ses attributs</li>
     * <li><strong>drawHitbox(GraphicsContext gc)</strong> :  Méthode qui affiche la hitbox du sprite selon ses attributs</li>
     * <li><strong>add()</strong> :  Méthode qui ajoute le sprite dans group</li>
     * <li><strong>kill()</strong> :  Méthode qui supprime le sprite de group</li>
     * <li><strong>isCollide(Sprite sprite)</strong> :  Méthode qui test la collision entre this et un autre sprite</li>
     * </ul>
     * 
     * @author Elias Dai
     * @version 2.1
*/

public class Sprite extends Hitbox{
    protected Image image;//Son image
    protected Hitbox hitbox; //Sa hitbox

    private static ArrayList<Sprite> group = new ArrayList<Sprite>(); //Le groupe de Sprite. Pour en gérer plusieurs

    /**
     * Constructeur de la classe Sprite.
     * Initialise tous les attributs d'instance de Sprite si il n'y a pas de hitbox en paramètre.
     */
    public Sprite(int posX, int posY, int width, int height, String imageName) {
        super(posX, posY, width, height);
        this.hitbox = new Hitbox(posX, posY, width, height);
        if(imageName != "") this.setImage(imageName);
    }
    /**
     * Constructeur de la classe Sprite si il n'y a pas d'image et si il n'y a pas de hitbox en paramètre.
     * Initialise tous les attributs d'instance de Sprite.
     */
    public Sprite(int posX, int posY, int width, int height){
        this(posX, posY, width, height, "");
    }
    /**
     * Constructeur de la classe Sprite
     * Initialise tous les attributs d'instance de Sprite.
     */
    public Sprite(int posX, int posY, int width, int height, String imageName, Hitbox hitbox){
        this(posX, posY, width, height, imageName);
        this.hitbox = hitbox;
    }
    /**
     * Constructeur de la classe Sprite si il n'y a pas d'image
     * Initialise tous les attributs d'instance de Sprite.
     */
    public Sprite(int posX, int posY, int width, int height, Hitbox hitbox){
        this(posX, posY, width, height, "", hitbox);
    }

    public static ArrayList<Sprite> getGroup() {
        return group;
    }

    public Image getImage(){
        return this.image;
    }
    public Hitbox getHitbox() {
        return hitbox;
    }

    /**
    * Méthode qui affiche le sprite selon ses attributs
    * @param gc le GraphicsContext ou le sprite sera affiché
    */
    public void draw(GraphicsContext gc) {
        if(this.image != null) gc.drawImage(image, posX, posY, width, height);
    }
    /**
    * Méthode qui affiche la hitbox du sprite selon ses attributs
    * @param gc le GraphicsContext ou la hitbox sera affiché
    */
    @Override
    public void drawHitbox(GraphicsContext gc){
        this.hitbox.drawHitbox(gc);
    }

    public void setImage(String imageName) {
        try {
            this.image = new Image(Files.newInputStream(Paths.get("src/main/resources/org/openjfx/Images/" + imageName)));

        } catch (Exception e) {
        }
    }
    /**
     * Méthode qui ajoute le sprite dans group
     */
    public void add(){
        group.add(this);
    }
    /**
     * Méthode qui supprime le sprite de group
     */
    public void kill(){
        group.remove(this);
    }
    /**
     * Méthode qui test la collision entre this et un autre sprite
     * @param sprite le sprite qui va rentrer en collision avec this
     * @return true si la collision a lieu, false sinon
     */
    public boolean isCollide(Sprite sprite){
        return this.hitbox.isCollide(sprite.hitbox);
    }
}
