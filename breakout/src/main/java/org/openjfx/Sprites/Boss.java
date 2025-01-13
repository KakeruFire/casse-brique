package org.openjfx.Sprites;

import javafx.scene.text.Font;

import org.openjfx.gameHandler.BreakOut;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

/**
 * La classe Boss hérite de BallCollider et permet de représenter le boss du jeu
 * 
 * <h4>Voici les principales méthodes de la classe:</h4>
 * <ul>
 * <li><strong>resetHp()</strong> : Méthode qui permet de rénitialiser les
 * points de vie du boss</li>
 * <li><strong>reset()</strong> : Méthode qui permet de rénitialiser les points
 * de vie du boss et son invincibilité</li>
 * <li><strong>drawH(GraphicsContext gc)</strong> : Méthode qui permet
 * d'afficher les hitbox du boss</li>
 * <li><strong>drawHealthBar(GraphicsContext gc)</strong> : Méthode qui permet
 * d'afficher la barre de vie du boss</li>
 * </ul>
 * 
 * @author Elias Dai
 * @version 1.2
 */
public class Boss extends BallCollider {

    protected int hp = 50; // Point de vie du boss
    protected int hpMax = 50; // Point de vie max du boss
    private boolean invincible;
    private boolean dead = false; // si le boss a été tué

    // Coordonnées et dimension du boss
    private static final int posY = 50;
    private static final int width = 379 / 2;
    private static final int posX = BreakOut.getScreenWidth() / 2 - width / 2;
    private static final int height = 489 / 2;

    private static final int bh = 10; // hauteur de bottom, si on l'augmente le final flash met plus de dégât au boss
    private Hitbox bottom = new Hitbox(posX, posY + height - bh, width, bh);// Hitbox pour le final flash

    public Boss() {
        super(posX, posY, width, height, "boss.png");
        this.invincible = true;
    }

    // !------------------------------GETTER ET
    // SETTER---------------------------------------------
    /**
     * Méthode qui permet d'obtenir la valeur du champ hp qui est le nombre de point
     * de vie du boss
     * 
     * @return un entier qui est la valeur du champ hp
     */
    public int getHp() {
        return hp;
    }

    /**
     * Méthode qui permet d'obtenir la valeur du champ hpMax qui est le nombre de
     * point de vie max du boss
     * 
     * @return un entier qui est la valeur du champ hpMax
     */
    public int getHpMax() {
        return hpMax;
    }

    /**
     * Méthode qui permet d'obtenir la valeur du champ invincible qui informe de si
     * le boss est invincible ou non
     * 
     * @return un booléen qui est la valeur du champ invincible
     */
    public boolean isInvincible() {
        return invincible;
    }

    /**
     * Méthode qui permet de modifier le champ hp qui est le nombre de point de vie
     * du boss
     * NB: il est impossible que les pv du boss soient négatif ou supérieur à hpMax
     * 
     * @param hp
     */
    public void setHp(int hp) {
        if (hp < 0) {
            hp = 0;
        }
        if (hp > hpMax) {
            hp = hpMax;
        }
        this.hp = hp;
    }

    /**
     * Méthode qui permet de diminuer les points de vie de 1 point
     * NB: impossible de mettre ses points de vie à une valeur négative
     */
    public void decrementHp() {
        this.hp--;
        if (this.hp <= 0) {
            this.hp = 0;
        }
    }

    /**
     * Méthode qui permet de modifier le champ invincible qui permet de rendre le
     * boss invincible
     * 
     * @param invincible un booléen qui est la nouvelle valeur de invincible
     */
    public void setInvincible(boolean invincible) {
        this.invincible = invincible;
    }

    /**
     * Méthode permettant d'obtenir le champ bottom
     * 
     * @return right de type Hitbox qui est la hitbox de la partie droite du boss
     */
    public Hitbox getBottom() {
        return bottom;
    }

    /**
     * Méthode qui permet de rénitialiser les points de vie du boss
     */
    public void resetHp() {
        this.hp = this.hpMax;
    }

    /**
     * Méthode qui permet de rénitialiser les points de vie du boss et son
     * invincibilité
     */
    public void reset() {
        resetHp();
        this.invincible = true;
    }

    /**
     * Méthode qui permet d'obtenir le champ dead, qui permet de savoir si le boss
     * est mort.
     */
    public boolean isDead() {
        return dead;
    }

    /**
     * Méthode qui permet de modifier le champ dead qui permet de dire si le boss
     * est mort.
     * 
     * @param dead un booléen qui est la nouvelle valeur de dead
     */
    public void setDead(boolean dead) {
        this.dead = dead;
    }

    // !---------------------------Méthode
    // d'affichage-------------------------------------
    /**
     * Méthode qui permet d'afficher les hitbox du boss
     * 
     * @param gc de type GraphicsContext qui permet de savoir sur quel
     *           GraphicsContext affiché les hitbox
     */
    @Override
    public void drawH(GraphicsContext gc) {
        up.drawHitbox(gc, "#F09000");
        down.drawHitbox(gc, "#38F000");
        left.drawHitbox(gc, "#0060F0");
        right.drawHitbox(gc, "#F642FF");
        // c1.drawHitbox(gc, "#800AC2");
        // c2.drawHitbox(gc, "#800AC2");
        // c3.drawHitbox(gc, "#800AC2");
        // c4.drawHitbox(gc, "#800AC2");
        // bottom.drawHitbox(gc, "#ffff");
    }

    /**
     * Méthode qui permet d'afficher la barre de vie du boss
     * 
     * @param gc de type GraphicsContext qui permet de savoir sur quel
     *           GraphicsContext affiché la barre de vie
     */
    public void drawHealthBar(GraphicsContext gc) {
        int x = BreakOut.getScreenWidth() - 220;
        int y = BreakOut.getScreenHeight() - 40;
        int h = 20;

        // Texte au dessus de la barre de vie
        gc.setFill(Color.web("#FF0AC2"));
        gc.setFont(Font.font("arial", 20));
        gc.fillText("Boss: ", x + gc.getFont().getSize(), y - gc.getFont().getSize());
        // Fond de la barre de vie
        gc.setFill(Color.web("#445B64"));
        gc.fillRect(x, y, 2 * this.hpMax, h);
        // Barre de vie
        gc.setFill(Color.rgb(255 - (this.hp * 4), Math.max(this.hp * 4, 0), 0));
        gc.fillRect(x, y, this.hp * 4, h);
    }
}