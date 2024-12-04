package org.openjfx.Main;

import org.openjfx.Sprites.Brick;
import org.openjfx.Levels;
import org.openjfx.Score;
import org.openjfx.Sound;
import org.openjfx.IA.IAPlateforme;
import org.openjfx.Sprites.Balle;
import org.openjfx.Sprites.Plateforme;
import org.openjfx.Sprites.PowerUp;
import org.openjfx.Sprites.FinalFlash;

public class CollisionManager {

    public static void handleBrickCollisions(Balle balle, Brick[][] allBrick, FinalFlash finalFlash, long loop, Score sc, Sound effect) {
        int brickCols;
        int brickRows;
        if(!BreakOut.isBossFight()){
            brickRows = Levels.getBrickRows();
            brickCols = Levels.getBrickCols();
        }else{
            brickRows = BFPhase1.getBricksrows();
            brickCols = BFPhase1.getBrickscols();
        }
        boolean ff = false;
        int checkNull = 0;
        //Collsion avec le boss:
        if(BreakOut.isBossFight()){
            BFPhase1.handleCollision(balle, finalFlash);
            balle.checkCollisionWithRaquette(BFPhase1.getAi());
        }
        //Collision avec les briques
        for (int i = 0; i < brickRows; i++) {
            for (int j = 0; j < brickCols; j++) {
                Brick brick;
                if(BreakOut.isBossFight()){
                    brick = BFPhase1.getBricks()[i][j];
                }else{
                    brick = allBrick[i][j];
                }
                if (brick != null && !brick.isDead()) {

                    if (!brick.isInvincible() && finalFlash.isCollide(brick)) {
                        ff = true;
                    }
                    if (balle.isCollideWithSprite(brick) || ff) {

                        balle.changeTrajectory(brick);
                        if (!brick.isInvincible()) {

                            brick.dicrease();
                            if (brick.getResistance() != 0) {
                                effect.playSound(1);
                                brick.morph();

                            } else {
                                effect.playSound(2);
                                if (brick.hasPowerUp()) {
                                    PowerUp powerup = brick.getPowerUp();
                                    // Ajoute ce power-up à la liste active
                                    BreakOut.getInstance().spawnPowerUp(powerup); // Ajoute le power-up à la liste active
                                }

                            }
                            brick.setLoopStart(loop);
                            brick.setLoopStop(loop);

                            sc.setScore(sc.getScore() + 10);
                            // Augmenter le score
                        } else {
                            effect.playSound(5); // ! Discuter de la position de ce son
                        }
                    } else {
                        brick.isMoment();
                    }
                } else {
                    checkNull++;

                }
                if (brick != null && brick.getResistance() == -1) {
                    checkNull++;
                }
                ff = false;
            }
        }
        if(!BreakOut.isBossFight()){
            if (checkNull == Levels.getBrickRows() * Levels.getBrickCols()) { // Si toutes
                // les
                // briques
                // ont été
                // supprimées
                BreakOut.getInstance().resetGame(true);
            }
        }
    }

    public static void handlePlatformCollision(Balle balle, Plateforme plateforme) {
        if (plateforme.checkCollision(balle, false)) { // gère le rebond de la balle au moment du
            // contact avec la plateforme
            balle.reboundVertical();
        }
    }

    public static void handlePlatformCollisionWithIA(Balle balle, IAPlateforme ia) {
        if (ia.checkCollision(balle, true)) { // gère le rebond de la balle au moment du
            // contact avec la plateforme
            balle.reboundVertical();
        }
    }

    public static void handleWallCollisions(Balle balle, int width) {
        if (balle.checkCollisionWithWallHori(width)) {
            balle.reboundHorizontal();
        }

        if (balle.checkCollisionWithWallVerti()) {
            balle.reboundVertical(); // Rebond vertical en haut de l'écran
        }
    }

    public static void handleGroundCollision(Balle balle, Plateforme plateforme) {
        if (balle.checkCollisionWithGround(plateforme)) {
            BreakOut.getInstance().reloadLevel(balle, plateforme, true);
        }
    }
}
