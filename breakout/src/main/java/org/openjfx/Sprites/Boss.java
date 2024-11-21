package org.openjfx.Sprites;

import org.openjfx.Main.BreakOut;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Boss extends Sprite{
    
    private int hp  = 100;
    private boolean invincible;

    //Coordonnées et dimension du boss
    private static final int posY = 50;
    private static final int width = 379/2;
    private static final int posX = BreakOut.getScreenWidth()/2 - width/2;
    private static final int height = 489/2;

    //Hitboxs de la Brique
    //réglages des dimensions
    private int lRWidth = width/8;
    private int lRHeight = height/6;

    private Hitbox up = new Hitbox(posX, posY, width, height/2);
    private Hitbox down = new Hitbox(posX, posY + height/2, width, height/2);

    private Hitbox left = new Hitbox(posX, posY + this.lRHeight/2, this.lRWidth, height - this.lRHeight);
    private Hitbox right = new Hitbox(posX + 7*this.lRWidth + 5, posY + this.lRHeight/2, this.lRWidth, height - this.lRHeight);

    public Boss(){
        super(posX, posY, width, height, "boss.png");
    }

    public int getHp() {
        return hp;
    }
    public boolean isInvincible() {
        return invincible;
    }
    public void setHp(int hp) {
        this.hp = hp;
    }
    public void setInvincible(boolean invincible) {
        this.invincible = invincible;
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
    /*@Override
    public void draw(GraphicsContext gc){
        gc.setFill(Color.RED);
        gc.fillRect(this.posX, this.posY, this.width, this.height);
    }*/
    public void drawH(GraphicsContext gc){
        up.drawHitbox(gc, "#F09000");
        down.drawHitbox(gc, "#38F000");
        left.drawHitbox(gc, "#0060F0");
        right.drawHitbox(gc, "#F642FF");
    }
}