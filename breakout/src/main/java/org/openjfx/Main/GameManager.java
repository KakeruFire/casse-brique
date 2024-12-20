package org.openjfx.Main;

import org.openjfx.Multiplayer.BrickMulti;
import org.openjfx.Multiplayer.LevelsMulti;
import org.openjfx.Multiplayer.MultiJoueur;
import org.openjfx.Score;
import org.openjfx.Sound;
import org.openjfx.Phase2.BFPhase2;
import org.openjfx.Sprites.Balle;
import org.openjfx.Sprites.Brick;
import org.openjfx.Sprites.Plateforme;
import org.openjfx.Sprites.StartWithBalle;

/**
 * La classe GameManager gère les principales fonctionnalités de gestion du jeu,
 * comme le chargement des niveaux,
 * la gestion des états de pause, la réinitialisation du jeu et la mise à jour
 * après une perte de vie.
 *
 * <h4>Voici les principales méthodes de la classe :</h4>
 * <ul>
 * <li><strong>resetGame(Score score, boolean won)</strong> : Réinitialise le
 * jeu après une victoire ou une défaite.</li>
 * <li><strong>reloadLevel(Balle balle, Plateforme plateforme, boolean
 * lose)</strong> : Gère le rechargement du niveau après une perte de vie.</li>
 * <li><strong>chargerNiveau()</strong> : Charge un niveau spécifique du
 * jeu.</li>
 * <li><strong>pauseGame()</strong> : Met le jeu en pause.</li>
 * <li><strong>resumeGame()</strong> : Reprend le jeu après une pause.</li>
 * </ul>
 *
 * @author Ouahid Houat
 * @version 1.0
 */
public class GameManager {

    /**
     * Réinitialise l'état du jeu après une victoire ou une défaite.
     * Met à jour le score, retourne au menu principal et définit l'état de fin de
     * partie.
     *
     * @param score Le score actuel du joueur.
     * @param won   Un booléen indiquant si le joueur a gagné (true) ou perdu
     *              (false).
     */
    public static void resetGame(Score score, boolean won) {
        score.onGameOver(); // Met à jour le score final
        BreakOut.setLoop(0); // Remet le compteur de boucle à zéro
        BreakOut.setInMenu(true); // Retourne dans le menu
        BreakOut.setInWhichMenu(5); // Passe au menu Game Over
        BreakOut.setIsGameOver(!won); // Met à jour l'état de victoire/défaite
    }

    /**
     * Reconfigure le niveau actuel après une perte de vie.
     * Si le joueur a encore des vies, la balle est repositionnée, sinon le jeu
     * continue avec une mise à jour des vies.
     *
     * @param balle      La balle utilisée dans le jeu.
     * @param plateforme La plateforme utilisée dans le jeu.
     * @param lose       Un booléen indiquant si le joueur a perdu une vie (true) ou
     *                   non (false).
     */
    public static void reloadLevel(Balle balle, Plateforme plateforme, boolean lose) {
        if (lose) {
            BreakOut.getInstance().perteDeVies(); // Diminue le nombre de vies
            if (BreakOut.getNbDeVies() > 0) {
                BreakOut.getEffect().playSound(3); // Joue un son d'échec
                balle.resetPosition(plateforme); // Replace la balle à la position initiale
                balle.updatePosition(plateforme, false); // Synchronise la position de la balle avec la plateforme
                Balle.setIsStuck(true); // La balle reste collée à la plateforme
                StartWithBalle.setIsMoving(false); // La balle n'est pas en mouvement
                balle.replaceBall(); // Réinitialise la position de la balle
                plateforme.reset();
            }
        }
    }

    /**
     * Charge le niveau actuel et initialise ses paramètres, comme les vies, le
     * score et les briques.
     * Définit également la position initiale de la balle et de la plateforme.
     */
    public static void chargerNiveau() {
        resumeGame(); // Reprend le jeu si une pause est en cours
        if (BreakOut.isBossFight()) {
            // Initialisation de la phase1 du bossFight
            BFPhase1.reset();
        } else if (BreakOut.isBossSpace()) {
            BFPhase2.reset();
        } else if (BreakOut.isMultiplayer()) {
            MultiJoueur.reset();
        } else {
            // TODO déplacer ce qu'il faut déplacer ici
        }
        int indexLvl = BreakOut.getCurrentLvl(); // Obtient l'indice du niveau actuel
        BreakOut.resetNbDeVies(); // Réinitialise le nombre de vies
        Sound.playMusicLvl(indexLvl); // Joue la musique du niveau
        BreakOut.getOst().resetMusic(); // Réinitialise la musique
        Brick.brickInit(indexLvl); // Initialise les briques du niveau
        BreakOut.getInstance().getFinalFlash().reset(); // Réinitialise les effets visuels
        BreakOut.getScore().resetScore(); // Réinitialise le score
        if (!BreakOut.getGameStarted() && BreakOut.getInMenu()) {
            BreakOut.setGameStarted(true); // Marque le jeu comme démarré
            BreakOut.setInMenu(false); // Sort du menu
        }
        Balle balle = BreakOut.getInstance().getBalle();
        Plateforme plateforme = BreakOut.getInstance().getPlat();
        plateforme.setWidth(Plateforme.getPWidth());
        BreakOut.getInstance().getActivePowerUps().clear();
        if (!BreakOut.isMultiplayer()) {
            Balle.setIsStuck(true);
            StartWithBalle.setIsMoving(false);
            balle.resetPosition(plateforme);
            balle.updatePosition(plateforme, false);
            balle.replaceBall();
            plateforme.reset();
        }
        BreakOut.setLoop(0);

    }

    /**
     * Met le jeu en pause en modifiant l'état correspondant.
     */
    public static void pauseGame() {
        BreakOut.setIsPaused(true);
    }

    /**
     * Reprend le jeu après une pause en modifiant l'état correspondant.
     */
    public static void resumeGame() {
        BreakOut.setIsPaused(false);
    }

}
