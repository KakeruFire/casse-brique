package org.openjfx.Sprites;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

/**
 * La classe Hitbox permet de créer une boîte de collision.<br>
 * <strong>Il ne faut pas la confondre avec Sprite : </strong> on peut certe affiché une hitbox mais ce n'est que pour savoir où elle se situe et qu'elles sont ses dimensions.
 * <h3>Les principales méthodes de la classe: </h3>
 * <ul>
 * <li><strong>drawHitbox(GraphicsContext gc)</strong> Méthode qui affiche la Hitbox selon ses attributs</li>
 * <li><strong>drawHitbox(GraphicsContext gc, String hexa)</strong> Méthode qui affiche la Hitbox selon ses attributs</li>
 * <li><strong>boolean isCollide(Hitbox hitbox)</strong>  Méthode qui informe si this touche une autre hitbox.</li>
 * </ul>
 * @author Elias Dai
 * @version 2.3
 */
public class Hitbox{
    protected double posX, posY;//position en x et en y
    protected int width, height;//largeur et hauteur de la hitbox

    /**
     * Constructeur de la classe Hitbox. 
     * Initialise tous les attributs d'instance de Hitbox
     * 
     * @param posX sa position en x
     * @param posY sa position en y
     * @param width sa largeur
     * @param height sa hauteur
     */
    public Hitbox(double posX, double posY, int width, int height){
        this.posX = posX;
        this.posY = posY;
        this.width = width;
        this.height = height;
    }
    /**
     * Méthode qui permet d'obtenir posX qui est la position en x de la hitbox
     * @return posX
     */
    public double getPosX() {
        return posX;
    }
    /**
     * Méthode qui permet d'obtenir posY qui est la position en y de la hitbox
     * @return posY
     */
    public double getPosY() {
        return posY;
    }
    /**
     * Méthode qui permet d'obtenir width qui est la largeur de la hitbox
     * @return width
     */
    public int getWidth() {
        return width;
    }
    /**
     * Méthode qui permet d'obtenir height qui est la longueur de la hitbox
     * @return height
     */
    public int getHeight() {
        return height;
    }
    /**
     * Méthode qui permet de modifier le champ posX
     * @param posX la nouvelle position en x
     */
    public void setPosX(double posX) {
        this.posX = posX;
    }
    /**
     * Méthode qui permet de modifier le champ posY
     * @param posY la nouvelle position en y
     */
    public void setPosY(double posY) {
        this.posY = posY;
    }
    /**
     * Méthode qui permet de modifier le champ width
     * @param width la nouvelle largeur
     */
    public void setWidth(int width) {
        this.width = width;
    }
    /**
     * Méthode qui permet de modifier le champ height
     * @param height la nouvelle hauteur
     */
    public void setHeight(int height) {
        this.height = height;
    }

    /**
    * Méthode qui affiche la Hitbox selon ses attributs
    * @param gc le GraphicsContext où la hitbox sera affiché
    * @param hexa un String qui est le code hexadécimal de la couleur de la Hitbox
    */
    public void drawHitbox(GraphicsContext gc, String hexa){
        gc.setFill(Color.web(hexa));
        gc.fillRect(this.posX, this.posY, this.width, this.height);

    }
    /**
    * Méthode qui affiche la Hitbox selon ses attributs
    * @param gc le GraphicsContext où la hitbox sera affiché
    */
    public void drawHitbox(GraphicsContext gc){
        gc.setFill(Color.RED);
        gc.fillRect(this.posX, this.posY, this.width, this.height);

    }
    /**
     * Méthode qui informe si this est en collision avec une autre hitbox.
     * @param hitbox la hitbox dont on veut savoir si elle est en contact avec this.
     * @return true si on la touche et false sinon.
     */
    public boolean isCollide(Hitbox hitbox){
        return this.posX <= hitbox.posX + hitbox.width &&
        this.posX + this.width >= hitbox.posX &&
        this.posY <= hitbox.posY + hitbox.height &&
        this.height + this.posY >= hitbox.posY;
    }
}
