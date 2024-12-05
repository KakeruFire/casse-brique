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
     * @param balle      La balle du jeu.
     * @param allBrick   Un tableau 2D contenant toutes les briques du niveau.
     * @param finalFlash Un effet spécial (Final Flash) pouvant détruire les
     *                   briques.
     * @param loop       Le compteur de boucles du jeu (pour synchroniser les
     *                   animations).
     * @param sc         Le score du joueur.
     * @param effect     Les effets sonores à jouer en cas de collision.
     */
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
        boolean ff = false; // Indique si une brique a été touchée par le Final Flash
        int checkNull = 0; // Compte le nombre de briques nulles ou détruites
        //Collsion avec le boss:
        if(BreakOut.isBossFight()){
            BFPhase1.handleCollision(balle, finalFlash);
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
                                effect.playSound(1); // Son pour une brique endommagée
                                brick.morph(); // Transforme la brique si nécessaire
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
                            sc.setScore(sc.getScore() + 10); // Augmente le score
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
        if(!BreakOut.isBossFight()){
            // Si toutes les briques sont détruites, termine le niveau
            if (checkNull == Levels.getBrickRows() * Levels.getBrickCols()) { // Si toutes
                // les
                // briques
                // ont été
                // supprimées
                BreakOut.getInstance().resetGame(true);
            }
        }
    }

    /**
     * Gère la collision entre la balle et la plateforme contrôlée par le joueur.
     * La balle rebondit verticalement en cas de collision.
     *
     * @param balle      La balle du jeu.
     * @param plateforme La plateforme contrôlée par le joueur.
     */
    public static void handlePlatformCollision(Balle balle, Plateforme plateforme) {
        if (plateforme.checkCollision(balle, false)) {
            balle.reboundVertical(); // Rebond vertical
        }
    }

    /**
     * Gère la collision entre la balle et une plateforme contrôlée par une IA.
     * La balle rebondit verticalement en cas de collision.
     *
     * @param balle La balle du jeu.
     * @param ia    La plateforme contrôlée par l'IA.
     */
    public static void handlePlatformCollisionWithIA(Balle balle, IAPlateforme ia) {
        if (ia.checkCollision(balle, true)) {
            balle.reboundVertical(); // Rebond vertical
        }
    }

    /**
     * Gère les collisions entre la balle et les murs du niveau.
     * Les rebonds sont calculés en fonction de la position de collision (mur
     * horizontal ou vertical).
     *
     * @param balle La balle du jeu.
     * @param width La largeur de la fenêtre du jeu.
     */
    public static void handleWallCollisions(Balle balle, int width) {
        if (balle.checkCollisionWithWallHori(width)) {
            balle.reboundHorizontal(); // Rebond horizontal
        }
        if (balle.checkCollisionWithWallVerti()) {
            balle.reboundVertical(); // Rebond vertical (haut de l'écran)
        }
    }

    /**
     * Gère la collision entre la balle et le sol.
     * Si la balle atteint le sol, le niveau est rechargé après une perte de vie.
     *
     * @param balle      La balle du jeu.
     * @param plateforme La plateforme contrôlée par le joueur.
     */
    public static void handleGroundCollision(Balle balle, Plateforme plateforme) {
        if (balle.checkCollisionWithGround(plateforme)) {
            BreakOut.getInstance().reloadLevel(balle, plateforme, true); // Recharge le niveau après une perte de vie
        }
    }
}
