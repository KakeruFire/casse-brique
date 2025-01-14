package org.openjfx.gamemanager;

import org.openjfx.gameHandler.BreakOut;
import org.openjfx.menu.WorldMenu;


/**
 * La classe GameManager gère les principales fonctionnalités de gestion du jeu,
 * comme le chargement des niveaux,
 * la gestion des états de pause, la réinitialisation du jeu et la mise à jour
 * après une perte de vie.
 *
 * <h4>Voici les principales méthodes de la classe :</h4>
 * <ul>
 * <li><strong>resetGame(boolean won)</strong> : Réinitialise le
 * jeu après une victoire ou une défaite.</li>
 * <li><strong>reloadLevel(Balle balle, Plateforme plateforme, boolean
 * lose)</strong> : Gère le rechargement du niveau après une perte de vie.</li>
 * <li><strong>chargerNiveau()</strong> : Charge un niveau spécifique du
 * jeu.</li>
 * <li><strong>pauseGame()</strong> : Met le jeu en pause.</li>
 * <li><strong>resumeGame()</strong> : Reprend le jeu après une pause.</li>
 * </ul>
 * 
 * Les responsabilités spécifiques de gestion des niveaux et des sons ont été
 * déplacées vers les classes LevelManager et SoundManager respectivement.
 * La gestion des états de pause a été déplacée vers la classe PauseManager.
 * 
 * @author Ouahid Houat
 * @version 2.0
 */
public class GameManager {

    /**
     * Réinitialise l'état du jeu après une victoire ou une défaite.
     * Met à jour le score, retourne au menu principal et définit l'état de fin de
     * partie.
     *
     * @param won   Un booléen indiquant si le joueur a gagné (true) ou perdu
     *              (false).
     */
    public static void resetGame(boolean won) {
        BreakOut.getScore().onGameOver(BreakOut.getCurrentLvl()+1, WorldMenu.getInWhichWorld()); // Met à jour le score final
        BreakOut.setLoop(0); // Remet le compteur de boucle à zéro
        BreakOut.setInWhichMenu(5); // Passe au menu Game Over
        BreakOut.setInMenu(true); // Retourne dans le menu
        BreakOut.setIsGameOver(!won); // Met à jour l'état de victoire/défaite
    }

    /**
     * Gère le rechargement du niveau après une perte de vie.
     * Utilise la classe LevelManager pour effectuer les opérations nécessaires.
     *
     * @param lose       Un booléen indiquant si le joueur a perdu une vie.
     */
    public static void reloadLevel(boolean lose) {
        LevelManager.reloadLevel(lose);
    }

    /**
     * Charge un niveau spécifique du jeu.
     * Utilise la classe LevelManager pour effectuer les opérations nécessaires.
     */
    public static void chargerNiveau() {
        LevelManager.chargerNiveau();
    }

    /**
     * Met le jeu en pause.
     * Utilise la classe PauseManager pour effectuer les opérations nécessaires.
     */
    public static void pauseGame() {
        PauseManager.pauseGame();
    }

    /**
     * Reprend le jeu après une pause.
     * Utilise la classe PauseManager pour effectuer les opérations nécessaires.
     */
    public static void resumeGame() {
        PauseManager.resumeGame();
    }
}
