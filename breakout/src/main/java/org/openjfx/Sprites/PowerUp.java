package org.openjfx.Sprites;

import org.openjfx.BreakOut;

/**
 * La classe <code>PowerUp</code> représente un power-up dans le jeu.
 * Un power-up est un objet qui peut être ramassé par le joueur et qui lui
 * accorde un avantage temporaire.
 * 
 * <h3>Créer un nouveau PowerUp</h3>
 * Ce guide décrit comment ajouter un nouveau type de power-up à cette classe.
 * 
 * <h4>Étapes pour créer un nouveau power-up :</h4>
 * <ol>
 * <li>
 * <strong>Définir le type du PowerUp :</strong>
 * Ajouter une nouvelle valeur dans l'énumération <code>PowerUpType</code>.
 * Exemple :
 * 
 * <pre>
 * public enum PowerUpType {
 *     EXTRA_LIFE,
 *     EXPAND_PLATFORM,
 *     YOUR_NEW_POWERUP; // Nouveau type de PowerUp
 * }
 * </pre>
 * 
 * </li>
 * <li>
 * <strong>Gérer l'effet du PowerUp :</strong>
 * Implémenter le comportement dans la méthode
 * <code>applyEffect(BreakOut game)</code>.
 * Exemple :
 * 
 * <pre>
 *          case YOUR_NEW_POWERUP:
 *              // Implémentez l'effet ici
 *              game.activateSpecialAbility();
 *              break;
 * </pre>
 * 
 * </li>
 * <li>
 * <strong>Ajouter une probabilité :</strong>
 * Si nécessaire, modifier le code de génération pour inclure le nouveau type et
 * lui assigner une probabilité.
 * Exemple :
 * 
 * <pre>
 * PowerUp.PowerUpType[] nonRandomTypes = {
 *         PowerUp.PowerUpType.EXTRA_LIFE,
 *         PowerUp.PowerUpType.EXPAND_PLATFORM,
 *         PowerUp.PowerUpType.SHRINK_PLATFORM,
 * 
 * };
 * </pre>
 * 
 * </li>
 * <li>
 * <strong>Tester le PowerUp :</strong>
 * Vérifier que le PowerUp s'affiche correctement et que son effet fonctionne
 * comme prévu.
 * </li>
 * </ol>
 * 
 * <h3>Attributs de la classe :</h3>
 * <ul>
 * <li><strong>isActive</strong> : Indique si le power-up est actif.</li>
 * <li><strong>activationTime</strong> : Le moment où le power-up a été
 * activé.</li>
 * <li><strong>type</strong> : Le type de power-up (défini dans
 * <code>PowerUpType</code>).</li>
 * <li><strong>duration</strong> : Durée pendant laquelle le power-up reste
 * actif (en millisecondes).</li>
 * </ul>
 * 
 * <h3>Méthodes Clés :</h3>
 * <ul>
 * <li><code>activate()</code> : Active le power-up.</li>
 * <li><code>deactivate()</code> : Désactive le power-up.</li>
 * <li><code>applyEffect(BreakOut game)</code> : Applique l'effet du power-up au
 * jeu.</li>
 * </ul>
 * 
 * @author Marc Younan
 * @version 3.0
 */
public class PowerUp extends Sprite {
    private boolean isActive; // Indique si le power-up est actif
    private long activationTime; // Heure d'activation du power-up
    private PowerUpType type; // Type de power-up
    private static final long duration = 10 * 100; // Durée d'activation du power-up en millisecondes (10 secondes)

    // Tableau statique pour stocker les power-ups
    private static final int MAX_POWER_UPS = 100;
    private static final PowerUp[] allPowerUps = new PowerUp[MAX_POWER_UPS];
    private static int powerUpCount = 0;
    private boolean isUsed;
    private static boolean isShrink, isExpand;

    /**
     * Énumération des types de power-ups disponibles.
     */
    public enum PowerUpType {
        EXTRA_LIFE, // Ajoute une vie au joueur
        EXPAND_PLATFORM, // Élargit la plateforme temporairement
        SHRINK_PLATFORM, // Contraire de Expand Platform
        RANDOM;

        @Override
        public String toString() {
            return switch (this) {
                case EXTRA_LIFE -> "Extra Life";
                case EXPAND_PLATFORM -> "Expand Platform";
                case SHRINK_PLATFORM -> "Shrink Platform";
                case RANDOM -> "Random Effect";
            };
        }
    }

    /**
     * Constructeur de la classe PowerUp.
     * Initialise les propriétés du power-up avec ses paramètres de position,
     * taille, image et type.
     *
     * @param posX    la position en X du power-up
     * @param posY    la position en Y du power-up
     * @param width   la largeur du power-up
     * @param height  la hauteur du power-up
     * @param imgName le nom du fichier d'image pour le power-up
     * @param type    le type de power-up
     */
    public PowerUp(int posX, int posY, int width, int height, String imgName, PowerUpType type) {
        super(posX, posY, width, height, imgName);
        this.type = type;
        this.isActive = false;
        allPowerUps[powerUpCount++] = this;
        isUsed = false;
    }

    /**
     * Renvoie le type de ce power-up.
     *
     * @return le type de power-up
     */
    public PowerUpType getType() {
        return type;
    }

    public boolean isUsed() {
        return isUsed;
    }

    public void setUsed(boolean newIsUsed) {
        isUsed = newIsUsed;
    }

    public static void setPowerUpCount(int i) {
        powerUpCount = i;
    }

    /**
     * Vérifie si le power-up est actif et si sa durée n'est pas encore expirée.
     *
     * @return true si le power-up est actif et dans les temps, false sinon
     */
    public boolean isActive(long loop) {
        return isActive && (loop - activationTime < duration);
    }

    public boolean equals(PowerUpType p) {
        return this.type.toString().equals(p.toString());
    }

    public static void allPowerUpsClear() {
        for (@SuppressWarnings("unused") PowerUp p : allPowerUps) {
            p = null;
        }
    }

    /**
     * Active le power-up et enregistre l'heure d'activation.
     */
    public void activate(long loop) {
        this.isActive = true;
        this.activationTime = loop;
        isUsed = true;
    }

    public long getActivationTime() {
        return activationTime;
    }

    public void setActivationTime(long activationTime) {
        this.activationTime = activationTime;
    }

    /**
     * Désactive le power-up.
     */
    public boolean deactivate(long loop) {
        if (this.isActive && isUsed) {
            if (loop == duration + activationTime) {
                this.isActive = false;
                switch (type) {
                    case EXPAND_PLATFORM:
                        resetExpand();
                        isExpand = false;
                        break;
                    case SHRINK_PLATFORM:
                        resetShrink();
                        isShrink = false;
                        break;
                    default:
                        break;
                }
                isUsed = false;
                return true;
            }
        }
        return false;
    }

    /**
     * Renvoie le temps restant avant l'expiration du power-up.
     *
     * @return le temps restant en millisecondes
     */
    public int getRemainingTime(long loop) {
        return (int) (duration - (loop - activationTime));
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
    public void applyEffect(long loop) {
        PowerUpType actualType = this.type;
        activate(loop);

        if (this.type == PowerUp.PowerUpType.RANDOM) {
            // Sélectionner un type aléatoire parmi les autres types (excluant RANDOM)
            PowerUpType[] types = PowerUpType.values();
            do {
                actualType = types[(int) (Math.random() * types.length)];
            } while (actualType == PowerUpType.RANDOM); // Éviter de sélectionner RANDOM lui-même
        }
        switch (actualType) {
            case EXTRA_LIFE:
                if (BreakOut.getNbDeVies() < 5)
                    BreakOut.setNbDeVies(BreakOut.getNbDeVies() + 1); // Augmente le nombre de vies
                break;
            case EXPAND_PLATFORM:
                if (isExpand) { // Si le power up est déjà actif
                    resetTimer(loop);
                }
                expand(loop);
                isExpand = true; // On actualise le booléen qui indique si le power up est actif
                break;
            case SHRINK_PLATFORM:
                if (isShrink) { // Si le power up est déjà actif
                    resetTimer(loop);
                }
                shrink(loop); // On l'active
                isShrink = true;
                break;
            default:
                break;
        }
        this.activate(loop); // Active le power-up après avoir appliqué son effet
    }

    /**
     * @return Retourne le tableau contenant tous les powerups
     */
    public static PowerUp[] getAllPowerUps() {
        return allPowerUps;
    }

    /**
     * @return Retourne le nombre de Powerup au total
     */
    public static int getPowerUpCount() {
        return powerUpCount;
    }

    public void expand(long loop) {
        if (isActive && loop == activationTime) {
            BreakOut.getInstance().getPlat().setWidth(BreakOut.getInstance().getPlat().getWidth() * 2);
        }
    }

    public void shrink(long loop) {
        if (isActive && loop == activationTime) {
            BreakOut.getInstance().getPlat().setWidth(BreakOut.getInstance().getPlat().getWidth() / 2);
        }
    }

    public void resetExpand() {
        BreakOut.getInstance().getPlat().setWidth(BreakOut.getInstance().getPlat().getWidth() / 2);
        isExpand = false;
    }

    public void resetShrink() {
        BreakOut.getInstance().getPlat().setWidth(BreakOut.getInstance().getPlat().getWidth() * 2);
        isShrink = false;
    }

    public void verifDoublePU(long loop) {
        if (isShrink && isExpand) {
            BreakOut.getInstance().getPlat().setWidth(Plateforme.getPWidth());
            reset();
            this.activationTime = 0;
        }
    }

    public static void reset() {
        isShrink = false;
        isExpand = false;
    }

    public boolean isSame(long loop) {
        switch (this.type) {
            case SHRINK_PLATFORM:
                if (!isShrink) {
                    this.applyEffect(loop);
                    isShrink = true;
                    return false;
                }
                return true;
            case EXPAND_PLATFORM:
                if (!isExpand) {
                    this.applyEffect(loop);
                    isExpand = true;
                    return false;
                }
                return true;
            default:
                break;
        }
        return false;
    }

    public void resetTimer(long loop){
        activationTime = loop; // Réinitialise le temps du Power Up qui est actif
    }
}
