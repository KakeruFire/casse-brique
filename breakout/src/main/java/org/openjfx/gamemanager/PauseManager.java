package org.openjfx.gamemanager;

import org.openjfx.gameHandler.BreakOut;

/**
 * Classe responsable de la gestion de la pause dans le jeu.
 * Elle permet de mettre le jeu en pause et de le reprendre.
 * 
 * @version 1.5
 * @author Ouahid Houat
 */
public class PauseManager {

    /**
     * Met le jeu en pause.
     * Change l'état du jeu pour indiquer qu'il est en pause.
     */
    public static void pauseGame() {
        BreakOut.setIsPaused(true); // Définit l'état du jeu sur "en pause"
    }

    /**
     * Reprend le jeu après une pause.
     * Change l'état du jeu pour indiquer qu'il n'est plus en pause.
     */
    public static void resumeGame() {
        BreakOut.setIsPaused(false); // Définit l'état du jeu sur "non en pause"
    }
}
