package org.openjfx.Phase2;

import java.util.ArrayList;
import java.util.Random;

import org.openjfx.Sprites.Projectile;
import org.openjfx.Sprites.Sprite;
import org.openjfx.gameHandler.BreakOut;
import org.openjfx.gamemanager.GameManager;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Menu;
import javafx.scene.input.KeyEvent;

public class BFPhase2 {
    private static Projectile origin = new Projectile(-10, -68, 10, 10, 80, 270, "");
    private static ArrayList<Enemy> enemies = Enemy.getAllEnemies();
    private static Projectile originEnemy = new Projectile(0, 0, 10, 5, 100, 90, "projectile/orb.png");
    private static ArrayList<Projectile> enemyProjectile = new ArrayList<>();
    private static long currentTime = 0;
    private static Player player = new Player();
    private static int countEnemy = 0;
    private static boolean resetLife = false;
    private static Sprite fond = new Sprite(0, 0, BreakOut.getScreenWidth(), BreakOut.getScreenHeight(), "backgrounds/background2.png"); //Image de fond du niveau

    // ! GETTER
    public static Player getPlayer() {
        return player;
    }

    public static void setCurrentTime(long currentTime) {
        BFPhase2.currentTime = currentTime;
    }

    public static Projectile getOrigin() {
        return origin;
    }

    public static ArrayList<Enemy> getEnemies() {
        return enemies;
    }

    public static int getCountEnemy() {
        return countEnemy;
    }

    /**
     * Méthode qui rénitialise la phase2
     */
    public static void reset() {
        currentTime = 0;
        player.reset();
        enemies.clear();
        enemyProjectile.clear();
        Shooter.reset();
        countEnemy = 0;
        resetLife = false;
    }

    public static void draw(GraphicsContext gc) {
        // origin.drawHitbox(gc);
        player.draw(gc, currentTime);
    }

    /**
     * Méthode qui gère la collision entre un projecile et le joueur
     * 
     * @param project
     * @param player
     */
    public static void playerCollision(Projectile project, Player player) {
        if (project.isCollide(player)) {

            if (!player.isInvincible()) {
                player.getShooted(currentTime);
                project.kill();
                BreakOut.perteDeVies();
            }
        }
    }

    public static void initializeEnemies() {
        // Ajoutez des ennemis avec différentes positions
        for (int i = 1; i < 10; i++) {
            Random rand = new Random();
            String imageName = "";
            //Image aléatoire
            if(rand.nextInt(2) == 0){
                imageName = "eclair.png";
            }else{
                imageName = "tea.png";
            }
            enemies.add(new Enemy(100 * i, -50, 50, 50, imageName, 1));
        }
    }

    public static void enemiesShoot() {
        Random r = new Random();
        for (int j = 0; j < enemies.size(); j++) {
            originEnemy.shoot(enemies.get(j).getPosX() + enemies.get(j).getWidth() / 2, enemies.get(j).getPosY(),
                    enemyProjectile);
            originEnemy.setAngle(r.nextInt(180));
        }
    }

    public static void handleEnemiesProj(GraphicsContext gc) {
        for (int i = 0; i < enemyProjectile.size(); i++) {
            Projectile s = enemyProjectile.get(i);
            if (s != null) {
                s.draw(gc);
                if (!BreakOut.getIsPaused()) {
                    s.move();
                    playerCollision(s, player);
                    if (s.isOutOfScreen()) {
                        s.kill();
                    }
                }
            }
        }
    }

    public static void handlePlayerProjectile(GraphicsContext gc) {

        if (currentTime % 40 == 0) {
            BreakOut.getEffect().playSound(8);
            origin.shoot(player.getPosX() + player.getWidth() / 2, player.getPosY());
        }
        for (int i = 0; i < Projectile.getAllProjectile().size(); i++) {
            Projectile s = Projectile.getAllProjectile().get(i);
            if (s != null) {
                s.drawHitbox(gc);
                if (!BreakOut.getIsPaused()) {
                    s.move();
                    for (int j = 0; j < enemies.size(); j++) {
                        if (s.isCollide(enemies.get(j))) {
                            enemies.remove(enemies.get(j));
                            countEnemy++;
                        }
                    }
                    if (s.isOutOfScreen()) {
                        s.kill();
                    }
                }
            }
        }
    }

    public static void bossFight(GraphicsContext gc) {
        fond.draw(gc);
        if (countEnemy <= 100) {
            draw(gc);
            if (!BreakOut.getIsPaused()) {
                player.resetInvincibility(currentTime);
                currentTime++;
            }
            handlePlayerProjectile(gc);
            if (!BreakOut.getIsPaused()) {
                if (currentTime % 300 == 0) {
                    initializeEnemies();
                }
                if (currentTime % 100 == 0) {
                    enemiesShoot();
                }
            }
            Enemy.updateEnemies(gc);
            handleEnemiesProj(gc);
        } else {
            if (!resetLife) {
                BreakOut.resetNbDeVies();
                resetLife = true;
                fond.setImage("backgrounds/oven.jpg");
            }
            Shooter.shooter(gc);
        }
    }
    /**
     * Méthode permettant de déclencher la pause lors de la phase 2 quand on
     * appuie sur la touche echap
     * @param e de type KeyEvent la touche qui a été préssé.
     */
    public static void handlePause(KeyEvent e){
        if(e != null && e.getCode() == javafx.scene.input.KeyCode.ESCAPE){
            GameManager.pauseGame();
            BreakOut.setInWhichMenu(6);
            BreakOut.setInMenu(true);
        }
    }
}
