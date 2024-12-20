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
 * @version 1.4
 */
public abstract class BallCollider extends Sprite {

    protected static final int lRWidth = 10;
    protected static final int lRHeight = 3;

    // Hitboxs du ballCollider
    protected Hitbox up; // Celle pour le haut
    protected Hitbox down; // Le bas

    protected Hitbox left; // le côté gauche
    protected Hitbox right; // le côté droit

    protected Hitbox c1; // Le coin en haut à gauche
    protected Hitbox c2; // en haut à droite
    protected Hitbox c3; // en bas à gauche
    protected Hitbox c4; // en bas à droite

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
     * Méthode qui permet d'initialiser les hitboxs du ballcollider
     */
    public void initHitboxes() {
        // Hitboxs du ballCollider
        // réglages des dimensions
        int w = Math.max(lRWidth, this.width / 4);

        int cWidth = w / 2;
        double c = (this.posX + this.width) - cWidth;
        double d = (this.posY + this.height) - lRHeight;

        up = new Hitbox(this.posX, this.posY, this.width, this.height / 2);
        down = new Hitbox(this.posX, this.posY + this.height / 2, this.width, this.height / 2);

        left = new Hitbox(this.posX, this.posY + lRHeight, w, this.height - 2 * lRHeight);
        right = new Hitbox(this.posX + (this.width - w), this.posY + lRHeight, w, this.height - 2 * lRHeight);

        c1 = new Hitbox(this.posX, this.posY, cWidth, lRHeight);
        c2 = new Hitbox(c, this.posY, cWidth, lRHeight);
        c3 = new Hitbox(this.posX, d, cWidth, lRHeight);
        c4 = new Hitbox(c, d, cWidth, lRHeight);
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
     * Méthode permettant d'obtenir le champ c1
     * 
     * @return c1 de type Hitbox qui est la hitbox du coin en haut à gauche du
     *         ballCollider
     */
    public Hitbox getC1() {
        return c1;
    }

    /**
     * Méthode permettant d'obtenir le champ c2
     * 
     * @return c2 de type Hitbox qui est la hitbox du coin en haut à droite du
     *         ballCollider
     */
    public Hitbox getC2() {
        return c2;
    }

    /**
     * Méthode permettant d'obtenir le champ c3
     * 
     * @return c3 de type Hitbox qui est la hitbox du coin en bas à gauche du
     *         ballCollider
     */
    public Hitbox getC3() {
        return c3;
    }

    /**
     * Méthode permettant d'obtenir le champ c4
     * 
     * @return c4 de type Hitbox qui est la hitbox du coin en bas à droite du
     *         ballCollider
     */
    public Hitbox getC4() {
        return c4;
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
        c1.drawHitbox(gc, "#800AC2");
        c2.drawHitbox(gc, "#800AC2");
        c3.drawHitbox(gc, "#800AC2");
        c4.drawHitbox(gc, "#800AC2");
    }
}
