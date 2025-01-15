package org.openjfx.Sprites;

import javafx.scene.canvas.GraphicsContext;

/**
 * La classe BallCollider hérite de Sprite et permet de représenter un sprite
 * pouvant avoir des collisions avec un objet de type Balle
 * 
 * <h4>Voici les principales méthodes de la classe:</h4>
 * <ul>
 * <li><strong>initHitboxes()</strong> : Méthode qui permet d'initialiser les
 * hitboxs du ballcollider</li>
 * <li><strong>drawH(GraphicsContext gc)</strong> : Méthode qui permet
 * d'afficher les hitbox du ballcollider</li>
 * </ul>
 * 
 * @author Elias Dai
 * @version 1.6
 */
public abstract class BallCollider extends Sprite {

    protected int hWidth = 3;//Largeur des hitbox des côté
    protected int hHeight = 3;//Hauteur des hitbox du haut et du bas

    // Hitboxs du ballCollider
    protected Hitbox up; // Celle pour le haut
    protected Hitbox down; // Le bas

    protected Hitbox left; // le côté gauche
    protected Hitbox right; // le côté droit

    /**
     * Constructeur de la classe BallCollider qui initialise certains des attributs
     * de Sprite
     * 
     * @param posX      La position en X du Sprite
     * @param posY      La position en Y du Sprite
     * @param width     La longueur du Sprite
     * @param height    La hauteur du Sprite
     * @param imageName le nom de son image
     */
    public BallCollider(int posX, int posY, int width, int height, String imageName) {
        super(posX, posY, width, height, imageName);
        this.initHitboxes();
    }

    /**
     * Méthode permettant d'obtenir le champ up
     * 
     * @return up de type Hitbox qui est la hitbox de la partie supérieure du
     *         ballCollider
     */
    public Hitbox getUp() {
        return this.up;
    }

    /**
     * Méthode permettant d'obtenir le champ down
     * 
     * @return down de type Hitbox qui est la hitbox de la partie inférieure du
     *         ballCollider
     */
    public Hitbox getDown() {
        return this.down;
    }

    /**
     * Méthode permettant d'obtenir le champ left
     * 
     * @return left de type Hitbox qui est la hitbox de la partie gauche du
     *         ballCollider
     */
    public Hitbox getLeft() {
        return this.left;
    }

    /**
     * Méthode permettant d'obtenir le champ right
     * 
     * @return right de type Hitbox qui est la hitbox de la partie droite du
     *         ballCollider
     */
    public Hitbox getRight() {
        return this.right;
    }

    /**
     * Méthode qui modifie la position en x du ballcollider. Elle conserve l'écart
     * en x entre le Sprite et ses hitbox
     * 
     * @param posX un entier qui est la nouvelle position en x
     */
    @Override
    public void setPosX(double posX) {
        super.setPosX(posX);
        this.initHitboxes();
    }

    /**
     * Méthode qui modifie la position en y du ballcollider. Elle conserve l'écart
     * en y entre le Sprite et ses hitbox
     * 
     * @param posY un entier qui est la nouvelle position en y
     */
    @Override
    public void setPosY(double posY) {
        super.setPosY(posY);
        this.initHitboxes();
    }

    /**
     * Méthode qui permet d'afficher les hitbox du ballCollider
     * 
     * @param gc de type GraphicsContext qui permet de savoir sur quel
     *           GraphicsContext affiché les hitbox
     */
    public void drawH(GraphicsContext gc) {
        up.drawHitbox(gc, "#F09000");
        down.drawHitbox(gc, "#38F000");
        left.drawHitbox(gc, "#0060F0");
        right.drawHitbox(gc, "#F642FF");

    }

    /**
     * Méthode qui permet d'initialiser les hitboxs du ballcollider
     */
    public void initHitboxes() {
        // Hitboxs du ballCollider:
        up = new Hitbox(this.posX, this.posY, this.width, hHeight);
        down = new Hitbox(this.posX, this.posY + this.height - hHeight, this.width, hHeight);

        left = new Hitbox(this.posX, this.posY + hHeight, hWidth, this.height - 2 * hHeight);
        right = new Hitbox(this.posX + (this.width - hWidth), this.posY + hHeight, hWidth,
                this.height - 2 * hHeight);
    }
}
