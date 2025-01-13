package org.openjfx.Phase2;

import org.openjfx.Sprites.Hitbox;
import org.openjfx.Sprites.Sprite;

import javafx.scene.canvas.GraphicsContext;

public class Player extends Sprite {

    private static final int playerDim = 50; // Dimension du joueur
    private static final long invincibilityDuration = 300; // Durée de l'invincibilité
    private long loopStart; //Tour de boucle du début de l'invincibilité
    private long loopStop; //Tour de boucle de la fin de l'invincibilité

    private boolean invincible = false; //Si le joueur est invincible ou non

    /**
     * Constructeur de la classe Player qui initialise les principaux attributs de la classe
     */
    public Player() {
        super(0, 0, playerDim, playerDim, "cake.png",
                new Hitbox(playerDim / 2, playerDim / 2, playerDim / 4, playerDim / 4));
    }

    public boolean isInvincible() {
        return invincible;
    }

    public void setInvincible(boolean invincible) {
        this.invincible = invincible;
    }

    public static int getPlayerdim() {
        return playerDim;
    }

    /**
     * Méthode a utiliser si le joueur s'est fait toucher
     * 
     * @param loop
     */
    public void getShooted(long loop) {
        this.loopStop = loop + invincibilityDuration;
        this.loopStart = loop;
        this.invincible = true;
    }

    /**
     * Méthode qui permet de rénitialiser les attributs de player à leur état
     * initiaux
     */
    public void reset() {
        this.loopStart = 0;
        this.loopStop = 0;
        this.invincible = false;

    }

    /**
     * Méthode qui si le joueur est invincible, de le rendre vincible après le délai
     * d'invincibilité
     * 
     * @param loop
     */
    public void resetInvincibility(long loop) {
        if (this.invincible) {
            loopStart++;
            if (loopStart == loopStop) {
                this.reset();
            }
        }
    }

    /**
     * Méthode permettant d'afficher le joueur, si il est invincible, il va
     * clignoter
     * 
     * @param gc
     * @param loop
     */
    public void draw(GraphicsContext gc, long loop) {
        if (this.invincible) {
            if (loop % 10 != 0) {
                super.draw(gc);
                this.drawHitbox(gc);
            }
        } else {
            super.draw(gc);
            this.drawHitbox(gc);
        }
    }

}
