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

public class LevelManager {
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
                plateforme.reset();
            }
        }
    }

    public static void chargerNiveau() {
        PauseManager.resumeGame(); // Reprend le jeu si une pause est en cours
        Balle balle = BreakOut.getBall();
        if(!BreakOut.isBossSpace()){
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
            balle.setSpeed(2 + (int) Math.floor(indexLvl/4)); // Change la vitesse de la balle
            System.out.println(balle.getSpeed());
            Plateforme plateforme = BreakOut.getPlat();
            plateforme.setWidth(Plateforme.getPWidth());
            BreakOut.getActivePowerUps().clear();
            if (!BreakOut.isMultiplayer()) {
                Balle.setIsStuck(true);
                StartWithBalle.setIsMoving(false);
                balle.resetPosition(plateforme);
                balle.updatePosition(plateforme, false);
                balle.replaceBall();
                plateforme.reset();
            }
            if(WorldMenu.getInWhichWorld() == 2){
                BreakOut.getProgress().reset();
            }
        }else{
            BFPhase2.reset();
        }
        if (BreakOut.isBossFight()) {
            // Initialisation de la phase1 du bossFight
            BFPhase1.reset();
            balle.setSpeed(2); // Change la vitesse de la balle
        }else if (BreakOut.isMultiplayer()) {
            MultiJoueur.reset();
            balle.setSpeed(2); // Change la vitesse de la balle
        }
        Plateforme.setSpeed(balle.getSpeed()*2);
        BreakOut.resetNbDeVies(); // Réinitialise le nombre de vies
        BreakOut.setLoop(0);
    }
}