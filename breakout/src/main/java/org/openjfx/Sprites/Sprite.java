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

    //Hitboxs
    //réglages des dimensions
    private int lRWidth;
    private int lRHeight;

    private Hitbox up;
    private Hitbox down;

    private Hitbox left;
    private Hitbox right;

    //Pour les coins:
    private Hitbox c1; //haut gauche
    private Hitbox c2; //haut droit
    private Hitbox c3; //bas gauche
    private Hitbox c4; //bas droit


    /**
     * Constructeur de la classe Sprite.
     * Initialise tous les attributs d'instance de Sprite si il n'y a pas de hitbox en paramètre (sa hitbox par défaut sera constitué de sa position et de ses dimensions).
     * @param posX La position en X du Sprite
     * @param posY La position en Y du Sprite
     * @param width La longueur du Sprite
     * @param height La hauteur du Sprite
     * @param imageName le nom de son image
     */
    public Sprite(int posX, int posY, int width, int height, String imageName) {
        super(posX, posY, width, height);
        this.hitbox = new Hitbox(posX, posY, width, height);
        if(!imageName.equals("")) this.setImage(imageName);

        up = new Hitbox(this.posX, this.posY, this.width, this.height/2);
        down = new Hitbox(this.posX, this.posY + this.height/2, this.width, this.height/2);

        left = new Hitbox(this.posX, this.posY + this.lRHeight, this.lRWidth, this.height - 2*this.lRHeight);
        right = new Hitbox(this.posX + 7*this.lRWidth, this.posY + this.lRHeight, this.lRWidth, this.height - 2*this.lRHeight);

        c1 = new Hitbox(this.posX, this.posY, this.lRWidth/2, this.lRHeight); //haut gauche
        c2 = new Hitbox((this.posX + this.width) - this.lRWidth/2, this.posY, this.lRWidth/2, this.lRHeight); //haut droit
        c3 = new Hitbox(this.posX, (this.posY + this.height) - this.lRHeight, this.lRWidth/2, this.lRHeight); //bas gauche
        c4 = new Hitbox((this.posX + this.width) - this.lRWidth/2, (this.posY + this.height) - this.lRHeight, this.lRWidth/2, this.lRHeight); //bas droit
    }
    /**
     * Constructeur de la classe Sprite si il n'y a pas d'image et si il n'y a pas de hitbox en paramètre (sa hitbox par défaut sera constitué de sa position et de ses dimensions).
     * Initialise tous les attributs d'instance de Sprite.
     * @param posX La position en X du Sprite
     * @param posY La position en Y du Sprite
     * @param width La longueur du Sprite
     * @param height La hauteur du Sprite
     */
    public Sprite(int posX, int posY, int width, int height){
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
    public Sprite(int posX, int posY, int width, int height, String imageName, Hitbox hitbox){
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
    public Sprite(int posX, int posY, int width, int height, Hitbox hitbox){
        this(posX, posY, width, height, "", hitbox);
    }

    //On override les accesseus disponible dans Hibox pour que la position de la Hitbox soit modifier par rapport à celle du Sprite
    /**
     * Méthode qui modifie la position en x du Sprite. Elle conserve l'écart en x entre le Sprite et sa Hitbox
     * @param posX un entier qui est la nouvelle position en x
     */
    @Override
    public void setPosX(int posX) {
        int diff = this.hitbox.getPosX() - this.posX;
        super.setPosX(posX);
        hitbox.posX = diff + posX;
    }
    /**
     * Méthode qui modifie la position en y du Sprite. Elle conserve l'écart en y entre le Sprite et sa Hitbox
     * @param posY un entier qui est la nouvelle position en y
     */
    @Override
    public void setPosY(int posY) {
        int diff = this.hitbox.getPosY() - this.posY;
        super.setPosY(posY);
        hitbox.posY = diff + posY;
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
     * Méthode permettant d'obtenir le champ up
     * @return up de type Hitbox qui est la hitbox de la partie supérieure de la brique
     */
    public Hitbox getUp(){
        return this.up;
    }
    /**
     * Méthode permettant d'obtenir le champ down
     * @return down de type Hitbox qui est la hitbox de la partie inférieure de la brique
     */
    public Hitbox getDown(){
        return this.down;
    }
    /**
     * Méthode permettant d'obtenir le champ left
     * @return left de type Hitbox qui est la hitbox de la partie gauche de la brique
     */
    public Hitbox getLeft(){
        return this.left;
    }
    /**
     * Méthode permettant d'obtenir le champ right
     * @return right de type Hitbox qui est la hitbox de la partie droite de la brique
     */
    public Hitbox getRight(){
        return this.right;
    }
    /**
     * Méthode permettant d'obtenir le champ c1
     * @return c1 de type Hitbox qui est la hitbox du coin en haut à gauche de la brique
     */
    public Hitbox getC1() {
        return c1;
    }
    /**
    * Méthode permettant d'obtenir le champ c2
    * @return c2 de type Hitbox qui est la hitbox du coin en haut à droite de la brique
    */
    public Hitbox getC2() {
        return c2;
    }
    /**
     * Méthode permettant d'obtenir le champ c3
     * @return c3 de type Hitbox qui est la hitbox du coin en bas à gauche de la brique
     */
    public Hitbox getC3() {
        return c3;
    }
    /**
    * Méthode permettant d'obtenir le champ c4
    * @return c4 de type Hitbox qui est la hitbox du coin en bas à droite de la brique
    */
    public Hitbox getC4() {
        return c4;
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
    /**
     * Méthode qui permet d'afficher les hitbox du boss
     * @param gc de type GraphicsContext qui permet de savoir sur quel GraphicsContext affiché les hitbox
     */
    public void drawH(GraphicsContext gc){
        up.drawHitbox(gc, "#F09000");
        down.drawHitbox(gc, "#38F000");
        left.drawHitbox(gc, "#0060F0");
        right.drawHitbox(gc, "#F642FF");
        c1.drawHitbox(gc, "#800AC2");
        c2.drawHitbox(gc, "#800AC2");
        c3.drawHitbox(gc, "#800AC2");
        c4.drawHitbox(gc, "#800AC2");
    }
}
