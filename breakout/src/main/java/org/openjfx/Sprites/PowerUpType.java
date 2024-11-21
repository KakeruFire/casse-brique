package org.openjfx.Sprites;

/**
 * L'énumération <code>PowerUpType</code> définit les différents types de power-ups disponibles dans le jeu.
 * Chaque type de power-up correspond à un effet spécifique qui peut être activé pendant le jeu, offrant des avantages au joueur.
 *
 * <h4>Types de Power-Ups :</h4>
 * <ul>
 *   <li><strong>EXTRA_LIFE :</strong> Augmente le nombre de vies du joueur.</li>
 *   <li><strong>EXPAND_PLATFORM :</strong> Élargit temporairement la plateforme du joueur.</li>
 * </ul>
 * 
 * Cette énumération fournit également une méthode <code>toString()</code> permettant de récupérer une version lisible du nom du power-up.
 *
 * @author Marc Younan
 * @version 1.0
 */
public enum PowerUpType {
    /**
     * Le type de power-up qui permet d'ajouter une vie supplémentaire au joueur.
     */
    EXTRA_LIFE,       // Augmente le nombre de vies du joueur

    /**
     * Le type de power-up qui permet d'élargir temporairement la plateforme du joueur.
     */
    EXPAND_PLATFORM;  // Élargit la plateforme temporairement

    /**
     * Retourne une version lisible du type de power-up.
     * Cette méthode renvoie une chaîne de caractères descriptive correspondant à chaque type de power-up.
     * 
     * @return Une chaîne représentant le type de power-up, comme "Extra Life" ou "Expand Platform".
     * @throws IllegalArgumentException Si un type de power-up inconnu est rencontré.
     */
    @Override
    public String toString() {
        switch(this) {
            case EXTRA_LIFE: return "Extra Life";
            case EXPAND_PLATFORM: return "Expand Platform"; // Correction de la ligne commentée
            default: throw new IllegalArgumentException();
        }
    }
}
