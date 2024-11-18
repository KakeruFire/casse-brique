package org.openjfx;

import org.openjfx.Sprites.Balle;
import org.openjfx.Sprites.Brick;
import org.openjfx.Sprites.FinalFlash;
import org.openjfx.Sprites.Plateforme;
import org.openjfx.Sprites.StartWithBalle;

public class GameManager {

    public static void resetGame(Score score, Brick[][] allBrick, boolean won, FinalFlash finalFlash) {
        score.onGameOver();                    // Met à jour le score final
        Brick.brickInit(0);                     // Réinitialise les briques
        score.resetScore();                     // Remet le score à zéro
        BreakOut.getInstance().setLoop(0);      // Remet le compteur de boucle à zéro
        BreakOut.setInMenu(true);               // Retourne dans le menu
        BreakOut.setInWhichMenu(5);             // Passe au menu Game Over
        BreakOut.setIsGameOver(!won);           // Met à jour l'état de victoire/défaite
        finalFlash.reset();                     //Rénitialise le finalFlash
    }

    public static void reloadLevel(Balle balle, Plateforme plateforme, Sound effect, FinalFlash finalFlash, boolean lose) {
         //remet la balle en position initiale
         effect.playSound(3);
         balle.pause();
         balle.resetPosition(plateforme);
         balle.updatePosition(plateforme);
         Balle.setIsStuck(true);
         StartWithBalle.setIsMoving(false);
         balle.resume();
         
        if(lose){
            BreakOut.setNbDeVies(BreakOut.getNbDeVies() - 1);
            if(BreakOut.getNbDeVies() <= 0){
                resetGame(BreakOut.getScore(), Brick.getAllBrick(), !lose, finalFlash);
            }
        }else{
            BreakOut.resetNbDeVies();
            BreakOut.getScore().resetScore();

            //Rénitialisation des attributs
            BreakOut.resetNbDeVies();
            Brick.brickInit(BreakOut.getCurrentLvl());
            BreakOut.setGameStarted(true);
            BreakOut.setInMenu(false);
            BreakOut.setIsPaused(false);
            Brick.brickInit(BreakOut.getCurrentLvl());
            finalFlash.reset();
            //Relancement de la musique
            //Menu.playMusicLvl(BreakOut.getCurrentLvl()); // Joue la musique pour le niveau actuel
        }
    }

    
}
