package org.openjfx.Sprites;

import org.openjfx.BreakOut;

import javafx.application.Platform;

/**
 * La classe <code>PowerUp</code> représente un power-up dans le jeu. Un power-up est un objet qui peut être ramassé par le joueur
 * et qui lui accorde un avantage temporaire. Il existe différents types de power-ups, chacun ayant un effet spécifique sur le jeu.
 *
 * <h4>Attributs :</h4>
 * <ul>
 *   <li><strong>isActive</strong> : Indique si le power-up est actuellement actif.</li>
 *   <li><strong>activationTime</strong> : Le moment où le power-up a été activé.</li>
 *   <li><strong>type</strong> : Le type de power-up, basé sur l'énumération <code>PowerUpType</code>.</li>
 *   <li><strong>duration</strong> : La durée pendant laquelle un power-up reste actif (en millisecondes). Par défaut, elle est fixée à 10 secondes.</li>
 * </ul>
 *
 * <h4>Méthodes :</h4>
 * <ul>
 *   <li><strong>activate</strong> : Active le power-up et enregistre l'heure d'activation.</li>
 *   <li><strong>deactivate</strong> : Désactive le power-up.</li>
 *   <li><strong>isActive</strong> : Vérifie si le power-up est actif et si sa durée n'est pas encore expirée.</li>
 *   <li><strong>getRemainingTime</strong> : Renvoie le temps restant avant l'expiration du power-up.</li>
 *   <li><strong>updatePosition</strong> : Met à jour la position du power-up, généralement pour simuler la chute du power-up.</li>
 *   <li><strong>applyEffect</strong> : Applique l'effet du power-up sur le jeu, en fonction de son type.</li>
 * </ul>
 * 
 * @author Marc Younan
 * @version 2.6
 */
public class PowerUp extends Sprite {
    private boolean isActive;         // Indique si le power-up est actif
    private long activationTime;      // Heure d'activation du power-up
    private PowerUpType type;         // Type de power-up
    private static final long duration = 10 * 1000; // Durée d'activation du power-up en millisecondes (10 secondes)

    /**
     * Constructeur de la classe PowerUp.
     * Initialise les propriétés du power-up avec ses paramètres de position, taille, image et type.
     *
     * @param posX la position en X du power-up
     * @param posY la position en Y du power-up
     * @param width la largeur du power-up
     * @param height la hauteur du power-up
     * @param imgName le nom du fichier d'image pour le power-up
     * @param type le type de power-up
     */
    public PowerUp(int posX, int posY, int width, int height, String imgName, PowerUpType type) {
        super(posX, posY, width, height, imgName, new Hitbox(posX, posY, width, height));
        this.type = type;
        this.isActive = false;
    }
    
    /**
     * Renvoie le type de ce power-up.
     *
     * @return le type de power-up
     */
    public PowerUpType getType() {
        return type;
    }

    /**
     * Vérifie si le power-up est actif et si sa durée n'est pas encore expirée.
     *
     * @return true si le power-up est actif et dans les temps, false sinon
     */
    public boolean isActive() {
        return isActive && (System.currentTimeMillis() - activationTime < duration);
    }

    /**
     * Active le power-up et enregistre l'heure d'activation.
     */
    public void activate() {
        this.isActive = true;
        this.activationTime = System.currentTimeMillis();
    }

    /**
     * Désactive le power-up.
     */
    public void deactivate() {
        this.isActive = false;
    }
    
    /**
     * Renvoie le temps restant avant l'expiration du power-up.
     *
     * @return le temps restant en millisecondes
     */
    public int getRemainingTime() {
        return (int) (duration - (System.currentTimeMillis() - activationTime));
    }

    /**
     * Met à jour la position du power-up (ici, il chute vers le bas).
     * La position en Y du power-up est modifiée pour simuler la chute.
     */
    public void updatePosition() {
        this.setPosY(this.getPosY() + 1); // Vitesse de chute
    }

    /**
     * Applique l'effet du power-up sur le jeu en fonction de son type.
     * Par exemple, le power-up "EXTRA_LIFE" ajoute une vie au joueur.
     * 
     * @param game le jeu sur lequel appliquer l'effet
     */
    public void applyEffect(BreakOut game) {
        switch (this.type) {
            case EXTRA_LIFE:
                game.setNbDeVies(game.getNbDeVies() + 1); // Augmente le nombre de vies
                break;
            // case EXPAND_PLATFORM :
            //     expanding(game);
            //     break;
        }
        this.activate(); // Active le power-up après avoir appliqué son effet
    }
}
