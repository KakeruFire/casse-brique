package org.openjfx.gamemanager;

import org.openjfx.Phase2.BFPhase2;
import org.openjfx.Multiplayer.MultiJoueur;
import org.openjfx.Sound;
import org.openjfx.Sprites.Balle;
import org.openjfx.Sprites.Brick;
import org.openjfx.Sprites.Plateforme;
import org.openjfx.Sprites.StartWithBalle;
import org.openjfx.gameHandler.BFPhase1;
import org.openjfx.gameHandler.BreakOut;
import org.openjfx.menu.WorldMenu;

/**
 * Classe responsable de la gestion des niveaux dans le jeu.
 * Cette classe contient des méthodes pour recharger un niveau après une perte 
 * et pour initialiser les différents composants d'un niveau.
 * 
 * @version 2.3
 * @author Ouahid Houat
 */
public class LevelManager {

    /**
     * Recharge le niveau actuel après une perte de vie.
     * Si le joueur a encore des vies restantes, la balle est replacée à 
     * sa position initiale, et le jeu reprend.
     * 
     * @param lose Indique si une vie a été perdue (true) ou non (false).
     */
    public static void reloadLevel(boolean lose) {
        Balle balle = BreakOut.getBall();
        Plateforme plateforme = BreakOut.getPlat();
        if (lose) {
            BreakOut.perteDeVies(); // Diminue le nombre de vies
            if (BreakOut.getNbDeVies() > 0) {
                SoundManager.playFailureSound(); // Joue un son d'échec
                balle.resetPosition(plateforme); // Replace la balle à la position initiale
                balle.updatePosition(plateforme, false); // Synchronise la position de la balle avec la plateforme
                Balle.setIsStuck(true); // La balle reste collée à la plateforme
                StartWithBalle.setIsMoving(false); // La balle n'est pas en mouvement
                balle.replaceBall(); // Réinitialise la position de la balle
                plateforme.reset(); // Réinitialise la plateforme
            }
        }
    }

    /**
     * Charge et initialise les composants nécessaires pour un niveau.
     * Cette méthode configure les briques, la musique, la vitesse de la balle,
     * et réinitialise les éléments visuels et les scores. Elle gère également 
     * les différents modes de jeu, tels que les combats de boss ou le mode multijoueur.
     */
    public static void chargerNiveau() {
        PauseManager.resumeGame(); // Reprend le jeu si une pause est en cours
        Balle balle = BreakOut.getBall();

        if (!BreakOut.isBossSpace()) {
            int indexLvl = BreakOut.getCurrentLvl(); // Obtient l'indice du niveau actuel
            
            Sound.playMusicLvl(indexLvl); // Joue la musique du niveau
            BreakOut.getOst().resetMusic(); // Réinitialise la musique

            Brick.brickInit(indexLvl); // Initialise les briques du niveau
            BreakOut.getFinalFlash().reset(); // Réinitialise les effets visuels
            BreakOut.getScore().resetScore(); // Réinitialise le score

            if (!BreakOut.getGameStarted() && BreakOut.getInMenu()) {
                BreakOut.setGameStarted(true); // Marque le jeu comme démarré
                BreakOut.setInMenu(false); // Sort du menu
            }
            balle.setSpeed(2 + (int) Math.floor(indexLvl / 4)); // Change la vitesse de la balle
            Plateforme plateforme = BreakOut.getPlat();
            plateforme.setWidth(Plateforme.getPWidth()); // Définit la largeur de la plateforme
            BreakOut.getActivePowerUps().clear(); // Réinitialise les power-ups actifs

            if (!BreakOut.isMultiplayer()) {
                Balle.setIsStuck(true); // La balle reste collée à la plateforme
                StartWithBalle.setIsMoving(false); // La balle n'est pas en mouvement
                balle.resetPosition(plateforme); // Replace la balle à sa position initiale
                balle.updatePosition(plateforme, false); // Synchronise la position de la balle avec la plateforme
                balle.replaceBall(); // Réinitialise la position de la balle
                plateforme.reset(); // Réinitialise la plateforme
            }

            if (WorldMenu.getInWhichWorld() == 2) {
                BreakOut.getProgress().reset(); // Réinitialise la progression
            }
        } else {
            BFPhase2.reset(); // Réinitialise la phase 2 du combat de boss
        }

        if (BreakOut.isBossFight()) {
            BFPhase1.reset(); // Réinitialise la phase 1 du combat de boss
            balle.setSpeed(2); // Définit une vitesse fixe pour la balle
        } else if (BreakOut.isMultiplayer()) {
            MultiJoueur.reset(); // Réinitialise le mode multijoueur
            balle.setSpeed(2); // Définit une vitesse fixe pour la balle
        }

        Plateforme.setSpeed(balle.getSpeed() * 2); // Ajuste la vitesse de la plateforme
        BreakOut.resetNbDeVies(); // Réinitialise le nombre de vies
        BreakOut.setLoop(0); // Réinitialise la boucle principale
    }
}
