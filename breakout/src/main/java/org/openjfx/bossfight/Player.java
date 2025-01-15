package org.openjfx.bossfight;

import org.openjfx.Sprites.Hitbox;
import org.openjfx.Sprites.Sprite;

import javafx.scene.canvas.GraphicsContext;

/**
* La classe Joueur représente le joueur de la phase 2 du combat de boss
* 
* <h4>Voici les principales méthodes de la classe: </h4>
* <ul>
* <li><strong>getShooted(long loop)</strong> : Méthode a utiliser si le joueur s'est fait toucher
* Elle permet de le rendre invincible temporairement</li>
* <li><strong>reset()</strong> : Méthode qui permet de rénitialiser les attributs de player à leur état
* initiaux</li>
* <li><strong>resetInvincibility()</strong> : Méthode qui si le joueur est invincible, de le rendre vincible après le délai
* d'invincibilité</li>
* <li><strong>draw(GraphicsContext gc, long loop)</strong> : Méthode permettant d'afficher le joueur, si il est invincible, il va
* clignoter</li>
* </ul>
* 
* @author Elias Dai
* @version 1.2
*/
public class Player extends Sprite {

    private static final int playerDim = 50; // Dimension du joueur
    private static final long INVINCIBILITY_DURATION = 300; // Durée de l'invincibilité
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
     /**
     * Méthode pour obtenir le champ invincible qui informe de 
     * si le joueur est invincible ou non
     * 
     * @return un booléen qui est la valeur de invincible
     */
    public boolean isInvincible() {
        return invincible;
    }
    /**
     * Méthode qui permet de modifier le champ invincible
     * @param invincible un booléen qui sera le nouveau invincible
     */
    public void setInvincible(boolean invincible) {
        this.invincible = invincible;
    }
    /**
     * Méthode pour obtenir le champ playerDim qui est la dimension
     * du joueur
     * 
     * @return un entier qui est la valeur de playerDim
     */
    public static int getPlayerdim() {
        return playerDim;
    }
    /**
     * Méthode pour obtenir le champ loopStart qui est le tour
     * de boucle auquel le joueur est devenu invincible
     * 
     * @return un entier qui est la valeur de loopStart
     */
    public long getLoopStart() {
        return loopStart;
    }
    /**
     * Méthode pour obtenir le champ loopStop qui est le tour
     * de boucle auquel le joueur doit redevenir vincible
     * 
     * @return un entier qui est la valeur de loopStop
     */
    public long getLoopStop() {
        return loopStop;
    }
    /**
     * Méthode qui permet de modifier le champ loopStart qui est le tour
     * de boucle auquel le joueur est devenu invincible
     * @param loopStart un entier qui sera le nouveau loopStart
     */
    public void setLoopStart(long loopStart) {
        this.loopStart = loopStart;
    }
    /**
     * Méthode qui permet de modifier le champ loopStop qui est le tour
     * de boucle auquel le joueur doit redevenir vincible
     * @param loopStop un entier qui sera le nouveau loopStop
     */
    public void setLoopStop(long loopStop) {
        this.loopStop = loopStop;
    }
    /**
     * Méthode pour obtenir le champ INVINCIBILITY_DURATION qui est
     * le temps d'invincibilité
     * 
     * @return un entier qui est la valeur de loopStop
     */
    public static long getInvincibilityDuration() {
        return INVINCIBILITY_DURATION;
    }
    /**
     * Méthode a utiliser si le joueur s'est fait toucher
     * Elle permet de le rendre invincible temporairement
     * 
     * @param loop le tour de boucle actuel
     */
    public void getShooted(long loop) {
        this.loopStop = loop + INVINCIBILITY_DURATION;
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
     */
    public void resetInvincibility() {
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
     * @param gc le GraphicsContext ou le joueur sera affiché
     * @param loop le tour de boucle actuel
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
