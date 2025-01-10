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

public class LevelManager {
    public static void reloadLevel(Balle balle, Plateforme plateforme, boolean lose) {
        if (lose) {
            BreakOut.getInstance().perteDeVies(); // Diminue le nombre de vies
            if (BreakOut.getNbDeVies() > 0) {
                SoundManager.playFailureSound(); // Joue un son d'échec
                balle.resetPosition(plateforme); // Replace la balle à la position initiale
                balle.updatePosition(plateforme, false); // Synchronise la position de la balle avec la plateforme
                Balle.setIsStuck(true); // La balle reste collée à la plateforme
                StartWithBalle.setIsMoving(false); // La balle n'est pas en mouvement
                balle.replaceBall(); // Réinitialise la position de la balle
                plateforme.reset();
            }
        }
    }

    public static void chargerNiveau() {
        PauseManager.resumeGame(); // Reprend le jeu si une pause est en cours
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
}