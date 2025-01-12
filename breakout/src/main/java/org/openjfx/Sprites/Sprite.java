package org.openjfx.Sprites;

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
     * <li><strong>boolean isCollide(Sprite sprite)</strong> :  Méthode qui test la collision entre this et un autre sprite</li>
     * <li><strong>boolean isCollide(Hitbox hitbox)</strong> :  Méthode qui test la collision entre this et une Hitbox</li>
     * </ul>
     * 
     * @author Elias Dai
     * @version 2.4
*/

public class Sprite extends Hitbox{
    protected Image image;//Son image
    protected Hitbox hitbox; //Sa hitbox

    private static ArrayList<Sprite> group = new ArrayList<Sprite>(); //Le groupe de Sprite. Pour en gérer plusieurs


    /**
     * Constructeur de la classe Sprite.
     * Initialise tous les attributs d'instance de Sprite si il n'y a pas de hitbox en paramètre (sa hitbox par défaut sera constitué de sa position et de ses dimensions).
     * @param posX La position en X du Sprite
     * @param posY La position en Y du Sprite
     * @param width La longueur du Sprite
     * @param height La hauteur du Sprite
     * @param imageName le nom de son image
     */
    public Sprite(double posX, double posY, int width, int height, String imageName) {
        super(posX, posY, width, height);
        this.hitbox = new Hitbox(posX, posY, width, height);
        if(!imageName.equals("")) this.setImage(imageName);
    }
    /**
     * Constructeur de la classe Sprite si il n'y a pas d'image et si il n'y a pas de hitbox en paramètre (sa hitbox par défaut sera constitué de sa position et de ses dimensions).
     * Initialise tous les attributs d'instance de Sprite.
     * @param posX La position en X du Sprite
     * @param posY La position en Y du Sprite
     * @param width La longueur du Sprite
     * @param height La hauteur du Sprite
     */
    public Sprite(double posX, double posY, int width, int height){
        this(posX, posY, width, height, "");
    }
    /**
     * Constructeur de la classe Sprite
     * Initialise tous les attributs d'instance de Sprite.
     * @param posX La position en X du Sprite
     * @param posY La position en Y du Sprite
     * @param width La longueur du Sprite
     * @param height La hauteur du Sprite
     * @param imageName le nom de son image
     * @param hitbox sa hitbox
     */
    public Sprite(double posX, double posY, int width, int height, String imageName, Hitbox hitbox){
        this(posX, posY, width, height, imageName);
        if(hitbox == null){
            this.hitbox = new Hitbox(posX, posY, width, height);
        }else{
            this.hitbox = hitbox;
        }
    }
    /**
     * Constructeur de la classe Sprite si il n'y a pas d'image
     * Initialise tous les attributs d'instance de Sprite.
     * @param posX La position en X du Sprite
     * @param posY La position en Y du Sprite
     * @param width La longueur du Sprite
     * @param height La hauteur du Sprite
     * @param hitbox sa hitbox
     */
    public Sprite(double posX, double posY, int width, int height, Hitbox hitbox){
        this(posX, posY, width, height, "", hitbox);
    }

    //On override les accesseurs disponibles dans Hibox pour que la position de la Hitbox soit modifier par rapport à celle du Sprite
    /**
     * Méthode qui modifie la position en x du Sprite. Elle conserve l'écart en x entre le Sprite et sa Hitbox
     * @param posX un double qui est la nouvelle position en x
     */
    @Override
    public void setPosX(double posX) {
        double diff = this.hitbox.getPosX() - this.posX;
        super.setPosX(posX);
        hitbox.posX = diff + posX;
    }
    /**
     * Méthode qui modifie la position en y du Sprite. Elle conserve l'écart en y entre le Sprite et sa Hitbox
     * @param posY un double qui est la nouvelle position en y
     */
    @Override
    public void setPosY(double posY) {
        double diff = this.hitbox.getPosY() - this.posY;
        super.setPosY(posY);
        hitbox.posY = diff + posY;
    }
    /**
     * Méthode qui modifie la largeur du Sprite. Elle conserve l'écart en x entre le Sprite et sa Hitbox
     * @param width un entier qui est la nouvelle largeur
     */
    @Override
    public void setWidth(int width) {
        super.setWidth(width);
        int diff = width - this.hitbox.width;
        this.hitbox.width += diff;
    }
    /**
     * Méthode qui modifie la hauteur du Sprite. Elle conserve l'écart en y entre le Sprite et sa Hitbox
     * @param height un entier qui est la nouvelle hauteur
     */
    @Override
    public void setHeight(int height) {
        super.setHeight(height);
        int diff = width - this.hitbox.width;
        this.hitbox.width += diff;
    }
    
    /**
     * Méthode qui permet d'obtenir l'arrayList group de Sprite
     * @return group le groupe
     */
    public static ArrayList<Sprite> getGroup() {
        return group;
    }
    /**
     * Méthode qui permet d'obtenir la valeur de l'attribut image
     * @return image
     */
    public Image getImage(){
        return this.image;
    }
    /**
     * Méthode qui permet d'obtenir la hitbox du Sprite
     * @return hitbox de type Hitbox qui est la hitbox du sprite
     */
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
    /**
     * Méthode qui change le champ image du sprite
     * @param imageName de type String qui est le nom de la nouvelle image
     */
    public void setImage(String imageName) {
        try {
            this.image = new Image(Files.newInputStream(Paths.get("src/main/resources/org/openjfx/Images/" + imageName)));
        } catch (Exception e) {
            e.getMessage();
        }
    }
    /**
     * Méthode qui change le champ image du sprite
     * @param imageName de type Image qui est la nouvelle image
     */
    public void setImage(Image image){
        this.image = image;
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
     * @param sprite de type Sprite qui est le sprite qui va rentrer en collision avec this
     * @return true si la collision a lieu, false sinon
     */
    public boolean isCollide(Sprite sprite){
        return this.hitbox.isCollide(sprite.hitbox);
    }
    /**
     * Méthode qui test la collision entre this et une Hitbox
     * @param hitbox de type Hitbox qui est la hitbox qui va rentrer en collision avec this
     * @return true si la collision a lieu, false sinon
     */
    @Override
    public boolean isCollide(Hitbox hitbox){
        return this.hitbox.isCollide(hitbox);
    }
}
