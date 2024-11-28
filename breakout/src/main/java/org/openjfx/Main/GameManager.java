package org.openjfx.Main;

import org.openjfx.Score;
import org.openjfx.Sound;
import org.openjfx.Sprites.Balle;
import org.openjfx.Sprites.Brick;
import org.openjfx.Sprites.Plateforme;
import org.openjfx.Sprites.PowerUp;
import org.openjfx.Sprites.StartWithBalle;

public class GameManager {

    public static void resetGame(Score score, boolean won) {
        score.onGameOver(); // Met à jour le score final
        BreakOut.getInstance().setLoop(0); // Remet le compteur de boucle à zéro
        BreakOut.setInMenu(true); // Retourne dans le menu
        BreakOut.setInWhichMenu(5); // Passe au menu Game Over
        BreakOut.setIsGameOver(!won); // Met à jour l'état de victoire/défaite
    }

    public static void reloadLevel(Balle balle, Plateforme plateforme, boolean lose) {
        if (lose) {
            BreakOut.getInstance().perteDeVies();
            // remet la balle en position initiale
            if (BreakOut.getNbDeVies() > 0) {
                BreakOut.getEffect().playSound(3);
                balle.resetPosition(plateforme);
                balle.updatePosition(plateforme);
                Balle.setIsStuck(true);
                StartWithBalle.setIsMoving(false);
                balle.replaceBall();
            }
        }
    }

    public static void chargerNiveau() {
        // Charger le niveau actuel
        resumeGame();
        if(BreakOut.isBossFight()){
            //Initialisation de la phase1 du bossFight
            BFPhase1.reset();
        }else{
            //TODO
        }
        int indexLvl = BreakOut.getCurrentLvl();
        BreakOut.resetNbDeVies();
        Sound.playMusicLvl(indexLvl);
        BreakOut.getOst().resetMusic();
        Brick.brickInit(indexLvl);
        BreakOut.getInstance().getFinalFlash().reset();
        BreakOut.getScore().resetScore();
        if (!BreakOut.getGameStarted() && BreakOut.getInMenu()) {
            BreakOut.setGameStarted(true);
            BreakOut.setInMenu(false);
        }
        Balle balle = BreakOut.getInstance().getBalle();
        Plateforme plateforme = BreakOut.getInstance().getPlat();
        balle.resetPosition(plateforme);
        balle.updatePosition(plateforme);
        Balle.setIsStuck(true);
        StartWithBalle.setIsMoving(false);
        balle.replaceBall();
        BreakOut.getActivePowerUps().clear();

        plateforme.setWidth(Plateforme.getPWidth());
        BreakOut.getActivePowerUps().clear();
        PowerUp.reset();

    }

    public static void pauseGame() {
        BreakOut.setIsPaused(true);
    }
    public static void resumeGame(){
        BreakOut.setIsPaused(false);
    }

}
