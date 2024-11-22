package org.openjfx.Sprites;

import javafx.scene.text.Font;

import org.openjfx.Main.BreakOut;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Boss extends Sprite{
    
    private int hp  = 100;
    private int hpMax = 100;
    private boolean invincible;

    //Coordonnées et dimension du boss
    private static final int posY = 50;
    private static final int width = 379/2;
    private static final int posX = BreakOut.getScreenWidth()/2 - width/2;
    private static final int height = 489/2;

    //Hitboxs du boss
    //réglages des dimensions
    private int lRWidth = width/8;
    private int lRHeight = height/5;

    private Hitbox up = new Hitbox(posX, posY, width, height/2);
    private Hitbox down = new Hitbox(posX, posY + height/2, width, height/2);

    private Hitbox left = new Hitbox(posX, posY + this.lRHeight/5, this.lRWidth, height - (int) 1.25*this.lRHeight/3);
    private Hitbox right = new Hitbox(posX + 7*this.lRWidth + 5, posY + this.lRHeight/5, this.lRWidth, height - (int) 1.25*this.lRHeight/3);

    private static final int bh = 10; //hauteur de bottom, si on l'augmente le final flash met plus de dégât au boss
    private Hitbox bottom = new Hitbox(posX, posY + height - bh, width,bh);//Hitbox pour le final flash

    public Boss(){
        super(posX, posY, width, height, "boss.png");
        this.invincible = true;
    }

    //!------------------------------GETTER ET SETTER---------------------------------------------
    public int getHp() {
        return hp;
    }
    public boolean isInvincible() {
        return invincible;
    }
    public void setHp(int hp) {
        this.hp = hp;
    }
    public void decrementHp(){
        this.hp--;
        if(this.hp <= 0){
            this.hp = 0;
        }
    }
    public void setInvincible(boolean invincible) {
        this.invincible = invincible;
    }
    /**
     * Méthode permettant d'obtenir le champ up
     * @return up de type Hitbox qui est la hitbox de la partie supérieure du boss
     */
    public Hitbox getUp(){
        return this.up;
    }
    /**
     * Méthode permettant d'obtenir le champ down
     * @return down de type Hitbox qui est la hitbox de la partie inférieure du boss
     */
    public Hitbox getDown(){
        return this.down;
    }
    /**
     * Méthode permettant d'obtenir le champ left
     * @return left de type Hitbox qui est la hitbox de la partie gauche du boss
     */
    public Hitbox getLeft(){
        return this.left;
    }
    /**
     * Méthode permettant d'obtenir le champ right
     * @return right de type Hitbox qui est la hitbox de la partie droite du boss
     */
    public Hitbox getRight(){
        return this.right;
    }
    public Hitbox getBottom() {
        return bottom;
    }
    public void resetHp(){
        this.hp = this.hpMax;
    }
    public void reset(){
        resetHp();
        this.invincible = true;
    }
    //!---------------------------Méthode d'affichage-------------------------------------
    public void drawH(GraphicsContext gc){
        up.drawHitbox(gc, "#F09000");
        down.drawHitbox(gc, "#38F000");
        left.drawHitbox(gc, "#0060F0");
        right.drawHitbox(gc, "#F642FF");
        bottom.drawHitbox(gc, "#4BFCFF");
    }
    public void drawHealthBar(GraphicsContext gc){
        int x = BreakOut.getScreenWidth() - 220;
        int y = BreakOut.getScreenHeight() - 40;
        int h = 20;

        //Texte au dessus de la barre de vie
        gc.setFill(Color.web("#FF0AC2"));
        gc.setFont(Font.font("arial", 20));
        gc.fillText("Boss: ", x + gc.getFont().getSize(), y  - gc.getFont().getSize());
        //Fond de la barre de vie
        gc.setFill(Color.web("#445B64"));
        gc.fillRect(x, y, 2*this.hpMax, h);
        //Barre de vie
        gc.setFill(Color.rgb(255 - (this.hp*2), Math.max(this.hp*2, 0),0));
        gc.fillRect(x, y, this.hp*2 , h);
    }
}