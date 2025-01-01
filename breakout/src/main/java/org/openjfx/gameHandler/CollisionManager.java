package org.openjfx.gameHandler;

import org.openjfx.Sprites.Brick;
import org.openjfx.Levels;
import org.openjfx.Multiplayer.BrickMulti;
import org.openjfx.Score;
import org.openjfx.Sound;
import org.openjfx.Multiplayer.LevelsMulti;
import org.openjfx.Sprites.Balle;
import org.openjfx.Sprites.PowerUp;
import org.openjfx.Sprites.ProgressBar;
import org.openjfx.menu.MenuMonde;
import org.openjfx.Sprites.FinalFlash;

/**
 * La classe CollisionManager gère les différentes collisions dans le jeu,
 * qu'elles soient entre la balle et les briques,
 * la plateforme, les murs ou le sol. Elle détermine également les actions à
 * effectuer en fonction de ces collisions.
 *
 * <h4>Voici les principales méthodes de la classe :</h4>
 * <ul>
 * <li><strong>handleBrickCollisions(Balle balle, Brick[][] allBrick, FinalFlash
 * finalFlash, long loop, Score sc, Sound effect)</strong> : Gère les collisions
 * entre la balle et les briques.</li>
 * <li><strong>handlePlatformCollision(Balle balle, Plateforme
 * plateforme)</strong> : Gère la collision entre la balle et la plateforme
 * contrôlée par le joueur.</li>
 * <li><strong>handlePlatformCollisionWithIA(Balle balle, IAPlateforme
 * ia)</strong> : Gère la collision entre la balle et une plateforme contrôlée
 * par une IA.</li>
 * <li><strong>handleWallCollisions(Balle balle, int width)</strong> : Gère les
 * collisions de la balle avec les murs.</li>
 * <li><strong>handleGroundCollision(Balle balle, Plateforme
 * plateforme)</strong> : Gère la collision de la balle avec le sol.</li>
 * </ul>
 *
 * @author Ouahid Houat
 * @version 1.0
 */
public class CollisionManager {

    /**
     * Gère les collisions entre la balle et les briques présentes dans le niveau.
     * Met à jour l'état des briques, joue les effets sonores appropriés et augmente
     * le score en fonction des événements.
     * Si toutes les briques sont détruites, le niveau est terminé.
     *
     */
    public static void handleBrickCollisions() {
        Balle balle = BreakOut.getBall();
        FinalFlash finalFlash = BreakOut.getFinalFlash();
        Brick[][] allBrick = Brick.getAllBrick();
        long loop = BreakOut.getLoop();
        Sound effect = BreakOut.getEffect();
        Score sc = BreakOut.getScore();
        ProgressBar progress = BreakOut.getProgress();

        int brickCols;
        int brickRows;
        if (!BreakOut.isBossFight()) {
            if (BreakOut.isMultiplayer()) {
                brickRows = LevelsMulti.getBrickRows();
                brickCols = LevelsMulti.getBrickCols() * 2;
            } else {
                brickRows = Levels.getBrickRows();
                brickCols = Levels.getBrickCols();
            }
        } else {
            brickRows = BFPhase1.getBricksrows();
            brickCols = BFPhase1.getBrickscols();
        }
        boolean ff = false; // Indique si une brique a été touchée par le Final Flash
        int checkNull = 0; // Compte le nombre de briques nulles ou détruites
        // Collsion avec le boss:
        if (BreakOut.isBossFight()) {
            BFPhase1.handleCollision(balle, finalFlash);
        }
        // Collision avec les briques
        for (int i = 0; i < brickRows; i++) {
            for (int j = 0; j < brickCols; j++) {
                Brick brick;
                if (BreakOut.isBossFight()) {
                    brick = BFPhase1.getBricks()[i][j];
                } else if (BreakOut.isMultiplayer()) {
                    brick = BrickMulti.getBricks()[i][j];
                } else {
                    brick = allBrick[i][j];
                }
                if (brick != null && !brick.isDead()) {
                    if (!brick.isInvincible() && finalFlash.isCollide(brick)) {
                        ff = true;
                    }
                    if (balle.isCollide(brick) || ff) {
                        balle.changeTrajectory(brick);
                        if (!brick.isInvincible()) {
                            brick.dicrease();
                            if (brick.getResistance() == 0) { // La brique est cassée

                                //Augmentation de la progressBar
                                if(MenuMonde.getInWichWorld() == 2 || BreakOut.isBossFight() && !finalFlash.isStart()){
                                    progress.incrementBricksBroken();
                                }
                                if (BreakOut.isMultiplayer()) {
                                    if (j < LevelsMulti.getBrickCols()) { // Brique du joueur 1
                                        BreakOut.getScoreMulti().incrementerScoreJoueur2(10);
                                    } else { // Brique du joueur 2
                                        BreakOut.getScoreMulti().incrementerScoreJoueur1(10);
                                    }
                                } else { // Mode solo
                                    sc.setScore(sc.getScore() + 10);
                                }
                                effect.playSound(2); // Son pour une brique cassée
                                if (brick.hasPowerUp()) {
                                    PowerUp powerup = brick.getPowerUp();
                                    BreakOut.spawnPowerUp(powerup);
                                }
                            } else { // Brique endommagée mais pas cassée
                                effect.playSound(1);
                                brick.morph();
                            }
                            brick.setLoopStart(loop);
                            brick.setLoopStop(loop);
                        } else {
                            effect.playSound(5); // Son pour une collision avec une brique invincible
                        }
                    } else {
                        brick.isMoment(); // Mise à jour des animations
                    }
                } else {
                    checkNull++;
                }
                if (brick != null && brick.getResistance() == -1) {
                    checkNull++;
                }
                ff = false; // Réinitialise le flag du Final Flash
            }
        }
        if (!BreakOut.isBossFight()) {
            // Si toutes les briques sont détruites, termine le niveau
            if (checkNull == Levels.getBrickRows() * Levels.getBrickCols()) { // Si toutes
                // les
                // briques
                // ont été
                // supprimées
                BreakOut.resetGame(true);
            }
        }
    }

    /**
     * Gère la collision entre la balle et la plateforme contrôlée par le joueur.
     * La balle rebondit verticalement en cas de collision.
     */
    public static void handlePlatformCollision() {
        BreakOut.getPlat().collision(BreakOut.getBall());
    }

    public static void handleWallCollisions() {
        Balle balle = BreakOut.getBall();
        if (balle.checkCollisionWithWallHori()) {
            balle.reboundHorizontal();
        }
        if (balle.checkCollisionWithWallVerti()) {
            balle.reboundVertical(); // Rebond vertical (haut de l'écran)
        }
    }

    /**
     * Gère la collision entre la balle et le sol.
     * Si la balle atteint le sol, le niveau est rechargé après une perte de vie.
     */
    public static void handleGroundCollision() {
        if (BreakOut.getBall().checkCollisionWithGround()) {
            BreakOut.reloadLevel(BreakOut.getBall(), BreakOut.getPlat(), true);
        }
    }

}
