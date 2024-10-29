package org.openjfx.Sprites;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

/**
 * La classe Hitbox permet de créer une boîte de collision.<br>
 * <strong>Il ne faut pas la confondre avec Sprite : </strong> on peut certe affiché une hitbox mais ce n'est que pour savoir où elle se situe et qu'elles sont ses dimensions.
 * <h3>Les principales méthodes de la classe: </h3>
 * <ul>
 * <li><strong>drawHitbox(GraphicsContext gc)</strong> Méthode qui affiche la Hitbox selon ses attributs</li>
 * </ul>
 */
public class Hitbox{
    protected int posX, posY;//position en x et en y
    protected int width, height;//largeur et hauteur du sprite

    public Hitbox(int posX, int posY, int width, int height){
        this.posX = posX;
        this.posY = posY;
        this.width = width;
        this.height = height;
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
    /**
    * Méthode qui affiche la Hitbox selon ses attributs
    * @param gc le GraphicsContext ou la hitbox sera affiché
    */
    public void drawHitbox(GraphicsContext gc){
        gc.setFill(Color.RED);
        gc.fillRect(this.posX, this.posY, this.width, this.height);

    }
    /**
     * Méthode qui informe si la hitbox (this) en touche une autre.
     * @param hitbox la hitbox dont on veut savoir si elle est en contact avec la hitbox (this).
     * @return true si on la touche et false sinon.
     */
    public boolean isCollide(Hitbox hitbox){
        return this.isCollideSub(hitbox)|| hitbox.isCollideSub(this);
    }
    private boolean isCollideSub(Hitbox hitbox){
        return (this.posX <= hitbox.posX && this.posX + this.width <= hitbox.posX + hitbox.width)&&
        (this.posY <= hitbox.posY && this.posY + this.height <= hitbox.posY + hitbox.height) || (// <-- Si la hitbox est dans l'autre
        (this.posX + this.width <= hitbox.posX && this.posX + this.width <= hitbox.posX + hitbox.width) ||
        (this.posY <= hitbox.posY && this.posY + this.height <= hitbox.posY + hitbox.height) ||
        (this.posX <= hitbox.posX && this.posX + this.width <= hitbox.posX + hitbox.width) ||
        (this.posY + this.height <= hitbox.posY && this.posY + this.height <= hitbox.posY + hitbox.height));//<-- Si un des points de la hitbox est dans l'autre
    }
}
