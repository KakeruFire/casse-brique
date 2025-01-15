package org.openjfx.gamemanager;

import org.openjfx.gameHandler.BreakOut;

/**
 * Classe responsable de la gestion des sons dans le jeu.
 * Permet de jouer différents effets sonores en fonction des événements du jeu.
 * 
 * @version 1.0
 * @author Ouahid Houat
 */
public class SoundManager {

    /**
     * Joue le son associé à un échec (par exemple, lorsqu'une vie est perdue).
     * Utilise la méthode `playSound` avec l'identifiant spécifique au son d'échec.
     */
    public static void playFailureSound() {
        BreakOut.getEffect().playSound(3); // Joue un son d'échec
    }
}
