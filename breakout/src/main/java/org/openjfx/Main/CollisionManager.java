package org.openjfx.Main;

import org.openjfx.Sprites.Brick;
import org.openjfx.Levels;
import org.openjfx.Score;
import org.openjfx.Sound;
import org.openjfx.Sprites.Balle;
import org.openjfx.Sprites.Plateforme;
import org.openjfx.Sprites.PowerUp;
import org.openjfx.Sprites.ProgressBar;

import org.openjfx.Sprites.FinalFlash;

public class CollisionManager {

    public static void handleBrickCollisions(Balle balle, Brick[][] allBrick, FinalFlash finalFlash, long loop, Score sc, Sound effect, ProgressBar progress, boolean bossFight) {
        int brickCols = 0;
        int brickRows = 0;
        if(!bossFight){
            brickRows = Levels.getBrickRows();
            brickCols = Levels.getBrickCols();
        }else{
            brickRows = Levels.getBrickRows();
            brickCols = Levels.getBrickCols();
        }
        boolean ff = false;
        int checkNull = 0;
        // Accéder à l'instance de BreakOut
        BreakOut gameInstance = BreakOut.getInstance(); // Récupère l'instance du jeu

        for (int i = 0; i < brickRows; i++) {
            for (int j = 0; j < brickCols; j++) {
                Brick brick = allBrick[i][j];

                if (brick != null && !brick.isDead()) {

                    if (!brick.isInvincible() && finalFlash.isCollide(brick)) {
                        ff = true;
                    }
                    if (balle.isCollideWithSprite(brick) || ff) {

                        balle.changeTrajectory(brick);
                        if (!brick.isInvincible()) {

                            brick.dicrease();
                            // Vérifiez si la brique est détruite
                            if (brick.getResistance() == 0) {
                                sc.setScore(sc.getScore() + 10);  // Augmenter le score
                                if(!ff){
                                    progress.incrementBricksBroken(); // Incrémente la jauge
                                }
                                if (brick.hasPowerUp()) {
                                    PowerUp powerup = brick.getPowerUp();
                                    // Ajoute ce power-up à la liste active
                                    gameInstance.spawnPowerUp(powerup); // Ajoute le power-up à la liste active
                                }
                            } else {
                                brick.morph();  // Change l'apparence si la brique n'est pas encore détruite
                            }

                        effect.playSound(1);
                        brick.setLoopStart(loop);
                        brick.setLoopStop(loop);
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

        if (checkNull == Levels.getBrickRows() * Levels.getBrickCols()) { // Si toutes
            // les
            // briques
            // ont été
            // supprimées
            BreakOut.getInstance().resetGame(true);
        }
    }

    public static void handlePlatformCollision(Balle balle, Plateforme plateforme) {
        if (plateforme.checkCollision(balle)) { // gère le rebond de la balle au moment du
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

    public static boolean checkCollision(Plateforme plateforme, PowerUp powerup) {
    // Limites de la plateforme
    double plateformeLeft = plateforme.getPosX();
    double plateformeRight = plateformeLeft + plateforme.getWidth();
    double plateformeTop = plateforme.getPosY();
    double plateformeBottom = plateformeTop + plateforme.getHeight();

    // Limites du power-up
    double powerUpLeft = powerup.getPosX();
    double powerUpRight = powerUpLeft + powerup.getWidth();
    double powerUpTop = powerup.getPosY();
    double powerUpBottom = powerUpTop + powerup.getHeight();

    // Vérification de la collision (intersection des rectangles)
    boolean collisionX = plateformeRight >= powerUpLeft && plateformeLeft <= powerUpRight;
    boolean collisionY = plateformeBottom >= powerUpTop && plateformeTop <= powerUpBottom;

    return collisionX && collisionY;
}

}
