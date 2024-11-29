package org.openjfx.Sprites;

import org.openjfx.Main.BreakOut;
import org.openjfx.Main.GameManager;
import org.openjfx.Levels;
import org.openjfx.Sound;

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
 *         PowerUp.PowerUpType.YOUR_NEW_POWERUP // Ajouter ici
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
    private static final long duration = 10 * 1000; // Durée d'activation du power-up en millisecondes (10 secondes)

    // Tableau statique pour stocker les power-ups
    private static final int MAX_POWER_UPS = Levels.getBrickCols() * Levels.getBrickRows();
    private static final PowerUp[] allPowerUps = new PowerUp[MAX_POWER_UPS];
    private static int powerUpCount = 0;

    /**
     * Énumération des types de power-ups disponibles.
     */
    public enum PowerUpType {
        EXTRA_LIFE, // Ajoute une vie au joueur
        EXPAND_PLATFORM, // Élargit la plateforme temporairement
        REDUCE_PLATFORM,
        DEATH_BOMB,
        RANDOM;

        @Override
        public String toString() {
            return switch (this) {
                case EXTRA_LIFE -> "Extra Life";
                case EXPAND_PLATFORM -> "Expand Platform";
                case REDUCE_PLATFORM -> "Reduce Platform";
                case DEATH_BOMB -> "Death Bomb";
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
        super(posX, posY, width, height, imgName, new Hitbox(posX, posY, width, height));
        this.type = type;
        this.isActive = false;
        allPowerUps[powerUpCount++] = this;
    }
    public static void resetPowerUpCount(){
        powerUpCount = 0;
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
        PowerUpType actualType = this.type;

        if (this.type == PowerUp.PowerUpType.RANDOM) {
            // Sélectionner un type aléatoire parmi les autres types (excluant RANDOM)
            PowerUpType[] types = PowerUpType.values();
            do {
                actualType = types[(int) (Math.random() * types.length)];
            } while (actualType == PowerUpType.RANDOM); // Éviter de sélectionner RANDOM lui-même
        }
        switch (actualType) {
            case EXTRA_LIFE:
                if (game.getNbDeVies() < 5)
                    game.setNbDeVies(game.getNbDeVies() + 1); // Augmente le nombre de vies
                break;
            case EXPAND_PLATFORM:
                expanding(game);
                break;
            case REDUCE_PLATFORM:
                reducing(game);
                break;
            case DEATH_BOMB:
                int NbDeVies = BreakOut.getNbDeVies() - 1;
                BreakOut.setNbDeVies(NbDeVies);

                if (NbDeVies < 1) {
                    // Si plus de vies, fin du jeu et retour au menu Game Over
                    BreakOut.setGameStarted(false);
                    BreakOut.setNbDeVies(3); // Réinitialise les vies pour la prochaine partie
                    GameManager.resetGame(BreakOut.getScore(), false);
                }
                break;
            default:
                break;
        }
        // TODO : Sound.playPowerUpSound();
        this.activate(); // Active le power-up après avoir appliqué son effet
    }

    private void expanding(BreakOut game) {
        // Sauvegarde de la hauteur originale
        int originalWidth = game.getPlat().getWidth();

        // Doubler la taille de la plateforme
        game.getPlat().setWidth(originalWidth * 2);

        // Activer le power-up
        this.activate();

        // Rétablir la taille après la durée spécifiée
        new Thread(() -> {
            try {
                // Attendre la durée du power-up
                Thread.sleep(duration);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            // Rétablir la taille originale et désactiver le power-up
            if (!this.isActive()) {
                game.getPlat().setWidth(game.getPlat().getWidth() / 2);
                this.deactivate();
            }
        }).start();
    }

    private void reducing(BreakOut game) {
        // Sauvegarde de la taile originale
        int originalWidth = game.getPlat().getWidth();

        // Diviser par 2 la taille de la plateforme
        game.getPlat().setWidth(originalWidth / 2);

        // Activer le power-up
        this.activate();

        // Rétablir la taille après la durée spécifiée
        new Thread(() -> {
            try {
                // Attendre la durée du power-up
                Thread.sleep(duration);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            // Rétablir la taille originale et désactiver le power-up
            if (!this.isActive()) {
                game.getPlat().setWidth(game.getPlat().getWidth() * 2);
                this.deactivate();
            }
        }).start();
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
}
