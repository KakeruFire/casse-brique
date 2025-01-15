package org.openjfx.bossfight;

import java.util.ArrayList;

import org.openjfx.Sprites.Projectile;
import org.openjfx.gameHandler.BreakOut;
import org.openjfx.gameHandler.GameManager;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;

/**
 * Cette classe contient toutes les méthodes et champs pour la partie 2 de la
 * phase 2 du combat de boss
 * <h4>Voici les principales méthodes de la classe :</h4>
 * <ul>
 * <li><strong>reset()</strong> Méthode qui rénitialise le combat de boss</li>
 * <li><strong>shooter(GraphicsContext gc)</strong> Méthode qui gère toute la
 * deuxième partie du combat de boss</li>
 * </ul>
 */
public class Shooter {

    private static Player player = BFPhase2.getPlayer();
    private static Boss2 boss = new Boss2(BreakOut.getScreenWidth() / 2 - Boss2.getbossWidth() / 2, 50);// Le boss

    private static long currentTime = 0;// Le nombre de tour de bouble interne
    private static long phase3Time = 0;

    private static ArrayList<Projectile> playerProjectile = new ArrayList<>(); // Liste des projectiles du joueur
    private static ArrayList<Projectile> trapProjectiles = new ArrayList<>(); // Liste des projectiles pièges
    private static ArrayList<Projectile> trackProjectiles = new ArrayList<>(); // Liste des tracker spéciaux

    private static final int playerShootInterval = 30; // Interval de tir du joueur

    // Les informations des projectiles:
    private static final int projectileDimension = 15; // Taille des projectiles
    private static final int projectileSpeed = 40; // Vitesse des projectiles
    private static final double[] bossCord = { boss.getPosX() + boss.getWidth() / 2,
            boss.getPosY() + boss.getHeight() / 2 };// L'endroit ou commencer les tirs du boss

    // Les différents types de projectile:
    private static Projectile projectPlayer = new Projectile(0, 0, projectileDimension / 2, projectileDimension,
            projectileSpeed * 4, 270, "null");

    // les projectiles du boss:
    private static Projectile cross = new Projectile(0, 0, projectileDimension, projectileDimension,
            projectileSpeed * 4, 0, "projectile/orb.png");
    private static Projectile circle = new Projectile(0, 0, projectileDimension, projectileDimension, projectileSpeed,
            0, "projectile/orb2.png");

    // Les trackers:
    private static Projectile tracker = new Projectile(0, 0, (int) (projectileDimension * 1.5),
            (int) (projectileDimension * 1.5), projectileSpeed, 0, "projectile/orb3.png");
    private static Projectile tracker2 = new Projectile(0, 0, (int) (projectileDimension * 1.5),
            (int) (projectileDimension * 1.5), projectileSpeed * 2, 0, "projectile/orb4.png");
    private static Projectile supraTracker = new Projectile(0, 0, projectileDimension, projectileDimension,
            projectileSpeed, 0, "projectile/orb5.png");

    // Les pièges:
    private static Projectile trap = new Projectile(0, 0, projectileDimension, projectileDimension, projectileSpeed, 0,
            "projectile/orb6.png");

    // Les angles:
    private static int crossAngle = 0; // Angle des projectiles en croix de la première phase
    private static int circleAngle = 360; // Angle des projectiles circulaires de la deuxième phase

    private static int posY = 100; // Position en y des doubles spirales de la phase 3
    private static int increment = 1; // Incrémentation de posY

    /**
     * Méthode qui permet d'obtenir la valeur du champ boss qui est le boss de la
     * phase 2
     * 
     * @return le boss de type Boss2
     */
    public static Boss2 getBoss() {
        return boss;
    }

    /**
     * Méthode qui permet d'obtenir la valeur du champ playerShootInterval qui est
     * l'interval de tir du joueur
     * 
     * @return un entier étant l'interval de tir du joueur
     */
    public static int getPlayerShootInterval() {
        return playerShootInterval;
    }

    /**
     * Méthode permettant de modifier l'argument currentTime qui est le compteur de
     * boucle de Shooter
     * 
     * @param currentTime le nouveau currentTime
     */
    public static void setCurrentTime(long currentTime) {
        Shooter.currentTime = currentTime;
    }

    /**
     * Méthode qui permet d'obtenir la valeur du champ currentTime qui est le
     * compteur de boucle de Shooter
     * 
     * @return un entier étant la valeur du champ currentTime
     */
    public static long getCurrentTime() {
        return currentTime;
    }

    /**
     * Méthode qui permet d'obtenir la valeur du champ circleAngle qui est l'angle
     * de départ des projectiles circulaires
     * 
     * @return un entier étant la valeur du champ circleAngle
     */
    public static int getCircleAngle() {
        return circleAngle;
    }

    /**
     * Méthode qui permet d'obtenir la valeur du champ crossAngle qui est l'angle de
     * départ des projectiles en croix
     * 
     * @return un entier étant la valeur du champ crossAngle
     */
    public static int getCrossAngle() {
        return crossAngle;
    }

    /**
     * Méthode permettant de modifier l'argument circleAngle qui est l'angle de
     * départ des projectiles circulaires
     * 
     * @param circleAngle le nouveau circleAngle
     */
    public static void setCircleAngle(int circleAngle) {
        Shooter.circleAngle = circleAngle;
    }

    /**
     * Méthode permettant de modifier l'argument crossAngle qui est l'angle de
     * départ des projectiles en croix
     * 
     * @param crossAngle le nouveau crossAngle
     */
    public static void setCrossAngle(int crossAngle) {
        Shooter.crossAngle = crossAngle;
    }

    /**
     * Méthode qui permet d'obtenir la valeur du champ cross qui est le projectile
     * originel des projectiles en croix de la phase 1 de la partie 2 de la phase 2
     * du combat de boss
     * 
     * @return la valeur du champ cross qui est de type Projectile
     */
    public static Projectile getCross() {
        return cross;
    }

    /**
     * Méthode qui permet d'obtenir la valeur du champ projectileSpeed qui est la
     * vitesse des projectiles
     * 
     * @return un entier étant la valeur du champ projectileSpeed
     */
    public static int getProjectilespeed() {
        return projectileSpeed;
    }
     /**
     * Méthode qui permet d'obtenir la valeur du champ phase3Time qui est le compteur de 
     * tour de boucle de la phase 3
     * 
     * @return un entier étant la valeur du champ phase3Time
     */
    public static long getPhase3Time() {
        return phase3Time;
    }
    /**
     * Méthode permettant de modifier la valeur du champ phase3Time qui est le compteur de 
     * tour de boucle de la phase 3
     * 
     * @param phase3Time le nouveau phase3Time
     */
    public static void setPhase3Time(long phase3Time) {
        Shooter.phase3Time = phase3Time;
    }

    /**
     * Méthode permettant de modifier l'argument posY qui est la position en y des
     * doubles spirales de la phase 3
     * 
     * @param posY le nouveau posY
     */
    public static void setPosY(int posY) {
        Shooter.posY = posY;
    }

    /**
     * Méthode qui permet d'obtenir la valeur du champ posY qui est la position en y
     * des doubles spirales de la phase 3
     * 
     * @return un entier étant la valeur du champ posY
     */
    public static int getPosY() {
        return posY;
    }

    /**
     * Méthode qui permet d'obtenir la valeur du champ playerProjectile qui est
     * l'ArrayList de Projectile du joueur
     * 
     * @return un ArrayList de Projectile qui est l'ArrayList de Projectile du
     *         joueur
     */
    public static ArrayList<Projectile> getPlayerProjectile() {
        return playerProjectile;
    }

    /**
     * Méthode qui permet d'obtenir la valeur du champ trackProjctile qui est
     * l'ArrayList de Projectile des projectiles à tête chercheuses de la phase 3
     * 
     * @return un ArrayList de Projectile qui est l'ArrayList de Projectile des
     *         projectiles à tête chercheuses de la phase 3
     */
    public static ArrayList<Projectile> getTrackProjectiles() {
        return trackProjectiles;
    }

    /**
     * Méthode qui permet d'obtenir la valeur du champ trapProjectile qui est
     * l'ArrayList de Projectile des projectiles pièges
     * 
     * @return un ArrayList de Projectile qui est l'ArrayList de Projectile des
     *         projectiles pièges
     */
    public static ArrayList<Projectile> getTrapProjectiles() {
        return trapProjectiles;
    }

    /**
     * Méthode qui rénitialise le combat de boss
     */
    public static void reset() {

        // Rénitialisation des variables
        currentTime = 0;
        crossAngle = 0;
        circleAngle = 360;
        phase3Time = 0;
        posY = 100;
        cross.setSpeed(projectileSpeed * 4);

        // Rénitialisation des array
        Projectile.getAllProjectile().clear();
        playerProjectile.clear();
        trapProjectiles.clear();
        trackProjectiles.clear();
        boss.reset();
        BreakOut.resetNbDeVies();
    }

    /**
     * Méthode qui fait tiré le joueur et gère ses tirs
     * 
     * @param gc le GraphicsContext ou les projectiles seront affichés
     */
    private static void playerShoot(GraphicsContext gc) {
        if (!BreakOut.getIsPaused() && !player.isInvincible()) {

            //On tire un projectile a un certain interval
            if (currentTime % playerShootInterval == 0) {
                BreakOut.getEffect().playSound(8);
                projectPlayer.shoot(player.getPosX() + player.getWidth() / 2, player.getPosY(), playerProjectile);
            }
        }
        //On gère les projectiles:
        for (int i = 0; i < playerProjectile.size(); i++) {
            Projectile project = playerProjectile.get(i);
            project.drawHitbox(gc, "#19B000");

            if (!BreakOut.getIsPaused()) {
                project.move();

                // Collision avec le boss
                if (project.isCollide(boss)) {
                    playerProjectile.remove(project);
                    boss.setHp(boss.getHp() - 1);
                }
            }
            if (project.isOutOfScreen()) {
                project.kill();
            }
        }
    }

    /**
     * Méthode qui fait tiré les projectiles de la phase 1
     */
    private static void phase1() {
        if (currentTime == 1000) {
            cross.setSpeed(projectileSpeed + 20);
        }
        // Tirs en spirale
        if (currentTime % 20 == 0) {

            cross.cross(bossCord[0], bossCord[1], crossAngle);
        }
        crossAngle++;
        if (crossAngle == 360) {
            crossAngle = 0;
        }
        // Après 15 secondes ajouts de tracker pour pimenter la difficulté
        if (currentTime >= 1500) {
            if (currentTime % 120 == 0) {
                tracker.track(0.1, 2 * BreakOut.getScreenHeight() / 3, player.getHitbox());
                tracker.shoot(0.1, 2 * BreakOut.getScreenHeight() / 3);
                tracker.track(BreakOut.getScreenWidth() - 0.1, 2 * BreakOut.getScreenHeight() / 3, player.getHitbox());
                tracker.shoot(BreakOut.getScreenWidth() - 0.1, 2 * BreakOut.getScreenHeight() / 3);
            }

        }
    }

    /**
     * Méthode qui fait tiré les projectiles de la phase 2
     */
    private static void phase2() {

        // Tir circulaire en spirale
        if (currentTime % 85 == 0) {

            circle.circle(45, bossCord[0], bossCord[1], circleAngle);
        }
        circleAngle--;
        if (circleAngle == 0) {
            circleAngle = 360;
        }
        // Tir verticaux ciblé
        if (currentTime % 180 == 0) {
            // tracker du milieu
            tracker2.track(bossCord[0], 0.1, player.getHitbox());
            tracker2.shoot(bossCord[0], 0.1);
            // tracker du côté droit
            tracker2.track(3 * BreakOut.getScreenWidth() / 4, 0.1, player.getHitbox());
            tracker2.shoot(3 * BreakOut.getScreenWidth() / 4, 0.1);
            // tracker du côté gauche
            tracker2.track(BreakOut.getScreenWidth() / 4, 0.1, player.getHitbox());
            tracker2.shoot(BreakOut.getScreenWidth() / 4, 0.1);
        }
    }

    /**
     * Méthode qui fait tiré les projectiles de la phase 3
     * 
     * @param gc le GraphicsContext ou les projectiles seront affichés
     */
    private static void phase3(GraphicsContext gc) {

        if (!BreakOut.getIsPaused()) {
            phase3Time++;

            // Pour les traps projectile:
            if (phase3Time == 100 || phase3Time == 250 || phase3Time == 500 || phase3Time == 750) {
                trap.circle(30, bossCord[0], bossCord[1], 0, trapProjectiles);
            }
        }
        handleTrapProjectile(gc);

        if (phase3Time >= 1000 && phase3Time < 6000) { // 6000
            // shotgun tracker:
            if (phase3Time % 250 == 0 && !BreakOut.getIsPaused()) {
                int angle = 60;
                for (int i = 0; i < 5; i++) {
                    supraTracker.shoot(bossCord[0], bossCord[1], trackProjectiles);
                    trackProjectiles.get(trackProjectiles.size() - 1).setAngle(angle + i * 15);
                }
            }
            handleTrackProjectile(gc);
        }
        //L'armageddon:
        if (phase3Time > 6000) {

            // Affichage d'un texte humoristique pour dire au joueur qu'il est fini
            gc.setFill(Color.web("#FB621C"));
            gc.setFont(new Font("comic sans", 25));
            gc.fillText("You're cook 💀🙏", BreakOut.getScreenWidth() / 3 + 100, BreakOut.getScreenHeight() / 2);
            gc.setFill(Color.web("#59CB1C"));
            gc.fillText("Blud really thought that he's gonna make it 🤣🗿 \n thoses who know 💀",
                    BreakOut.getScreenWidth() / 3 + 200,
                    BreakOut.getScreenHeight() / 2 + 200);

            if (!BreakOut.getIsPaused()) {
                //Lancement des deux premières phases
                phase2();
                phase1();
                // double tir en spirale mouvant
                if (phase3Time % 65 == 0) {
                    circle.circle(20, BreakOut.getScreenWidth() / 4, posY, circleAngle);
                    circle.circle(20, 3 * BreakOut.getScreenWidth() / 4, posY, crossAngle);
                }
                circleAngle++;
                crossAngle--;

                // Rénitialisation des angles
                if (circleAngle == 360) {
                    circleAngle = 0;
                }
                if (crossAngle == 0) {
                    crossAngle = 360;
                }

                if (phase3Time % 3 == 0) {
                    posY += increment;
                }
                if (posY == 350) {
                    increment = -1;
                } else if (posY == 100) {
                    increment = 1;
                }
            }
        }
    }

    /**
     * Méthode qui fait tirer le boss et gère ses phases
     */
    private static void bossShoot(GraphicsContext gc) {
        // Deuxième phase du combat de boss
        if (boss.getHp() <= 2 * boss.getHpMax() / 3 && boss.getHp() >= boss.getHpMax() / 3) {
            if (!BreakOut.getIsPaused()) {
                phase2();
            }
        }
        // Troisième phase du combat de boss
        else if (boss.getHp() <= boss.getHpMax() / 3) {
            phase3(gc);
        }
        // Première phase du combat de boss
        else {
            if (!BreakOut.getIsPaused()) {
                phase1();
            }
        }
    }

    /**
     * Méthode qui gère les tirs du boss
     * 
     * @param gc le GraphicsContext ou les projectiles seront affichés
     */
    private static void handleBossShoot(GraphicsContext gc) {
        bossShoot(gc);
        // Boucle des tirs
        for (int i = 0; i < Projectile.getAllProjectile().size(); i++) {
            Projectile project = Projectile.getAllProjectile().get(i);
            project.draw(gc);

            if (!BreakOut.getIsPaused()) {
                project.move();
                // Collision avec le joueur
                BFPhase2.playerCollision(project, player);
            }
            if (project.isOutOfScreen()) {
                project.kill();
            }
        }
    }

    /**
     * Méthode qui gère les projectiles pièges de la phase 3
     * 
     * @param gc le GraphicsContext ou les projectiles seront affichés
     */
    private static void handleTrapProjectile(GraphicsContext gc) {
        for (int i = 0; i < trapProjectiles.size(); i++) {
            Projectile pro = trapProjectiles.get(i);
            pro.draw(gc);

            if (!BreakOut.getIsPaused()) {
                if (phase3Time < 1000) {
                    pro.move();
                }
                // Collision avec le joueur
                BFPhase2.playerCollision(pro, player);
            }
            if (pro.isOutOfScreen()) {
                pro.kill();
            }
        }
    }

    /**
     * Méthode qui gère les projectiles à tête chercheuse de la phase 3
     * 
     * @param gc le GraphicsContext ou les projectiles seront affichés
     */
    private static void handleTrackProjectile(GraphicsContext gc) {
        for (int i = 0; i < trackProjectiles.size(); i++) {
            Projectile pro = trackProjectiles.get(i);
            pro.draw(gc);

            if (!BreakOut.getIsPaused()) {

                // Calcul de distance pour déterminer quand suivre le joueur
                double dst = Math.sqrt(
                        Math.pow(pro.getPosX() - player.getPosX(), 2) + Math.pow(pro.getPosY() - player.getPosY(), 2));
                if (dst <= 200 && dst > 100) {
                    pro.track(player.getHitbox());
                }
                pro.move();
                // Collision avec le joueur
                BFPhase2.playerCollision(pro, player);
            }
            if (pro.isOutOfScreen()) {
                pro.kill();
            }
        }
    }

    /**
     * Méthode qui gère toute la deuxième partie du combat de boss
     * 
     * @param gc le GraphicsContext ou les projectiles seront affichés
     */
    public static void shooter(GraphicsContext gc) {
        if (!BreakOut.getIsPaused()) {
            currentTime++;
            player.resetInvincibility();
        }
        playerShoot(gc);
        handleBossShoot(gc);

        draw(gc);
        // Si le boss meurs on gagne
        if (boss.getHp() == 0) {
            GameManager.resetGame(true);
            return;
        }

    }

    /**
     * Méthode qui fait affiché les éléments du combat ormis les projectile
     * 
     * @param gc le GraphicsContext ou les sprites seront affichés
     */
    private static void draw(GraphicsContext gc) {
        boss.draw(gc);
        player.draw(gc, currentTime);
    }
}
