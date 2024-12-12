package org.openjfx.Phase2;

import java.util.ArrayList;
import java.util.Random;

import org.openjfx.Main.BreakOut;
import org.openjfx.Main.GameManager;
import org.openjfx.Sprites.Boss;
import org.openjfx.Sprites.Hitbox;
import org.openjfx.Sprites.Projectile;
import org.openjfx.Sprites.Sprite;

import javafx.scene.canvas.GraphicsContext;

public class BFPhase2 {
    private static Projectile origin = new Projectile(-10, -68, 10, 10, 80, 270, "");
    private static ArrayList<Enemy> enemies = Enemy.getAllEnemies();
    private static Projectile originEnemy = new Projectile(0, 0, 10, 5, 100, 90, "");
    private static ArrayList<Projectile> enemyProjectile = new ArrayList<>();
    private static long currentTime = 0;
    private static final int playerDim = 50; //Dimension du joueur
    private static Sprite player = new Sprite(0, 0, playerDim, playerDim, "cake.png", new Hitbox(playerDim/2, playerDim/2, playerDim/4, playerDim/4));
    private static int countEnemy = 0;

    // ! GETTER
    public static Sprite getPlayer() {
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
    public static void reset(){
        currentTime = 0;
        enemies.clear();
        enemyProjectile.clear();
        Shooter.reset();
    }

    public static void draw(GraphicsContext gc){
        //origin.drawHitbox(gc);
        player.draw(gc);
        player.drawHitbox(gc);
    }

    public static void initializeEnemies() {
        // Ajoutez des ennemis avec différentes positions
        for (int i = 1; i < 10; i++) {
            enemies.add(new Enemy(100 * i, -50, 50, 50, "enemy.png", 1));
        }
    }

    public static void enemiesShoot(){
        Random r = new Random();
        for (int j = 0; j < enemies.size(); j++) {
            originEnemy.shoot(enemies.get(j).getPosX() + enemies.get(j).getWidth()/2, enemies.get(j).getPosY(), enemyProjectile);
            originEnemy.setAngle(r.nextInt(180));
        }
    }

    public static void handleEnemiesProj(GraphicsContext gc){
        for(int i = 0; i < enemyProjectile.size(); i++){
            Projectile s = enemyProjectile.get(i);
            if(s != null){
                s.drawHitbox(gc);
                if(!BreakOut.getIsPaused()){
                    s.move();
                    if(s.isCollide(player)){
                        s.kill(enemyProjectile);
                        BreakOut.getInstance().perteDeVies();
                    }
                    if(s.isOutOfScreen()){
                        s.kill();
                    }
                }
            }
        }
    }

    public static void bossFight(GraphicsContext gc){
        if (countEnemy != 100){
            draw(gc);
            if(!BreakOut.getIsPaused()){
                currentTime++;
                if(currentTime % 40 == 0){
                    origin.shoot(player.getPosX() + player.getWidth()/2, player.getPosY());
                }
            }
            for(int i = 0; i < Projectile.getAllProjectile().size(); i++){
                Projectile s = Projectile.getAllProjectile().get(i);
                if(s != null){
                    s.drawHitbox(gc);
                    if(!BreakOut.getIsPaused()){
                        s.move();
                        for (int j = 0; j < enemies.size(); j++) {
                            if(s.isCollide(enemies.get(j))){
                                enemies.remove(enemies.get(j));
                                countEnemy++;
                            }
                        }
                        if(s.isOutOfScreen()){
                            s.kill();
                        }
                    }
                }
            }
            if(!BreakOut.getIsPaused()){
                if(currentTime % 300 == 0){
                    initializeEnemies();
                }
                if(currentTime % 100 == 0){
                    enemiesShoot();
                }
            }Enemy.updateEnemies(gc);
            handleEnemiesProj(gc);
        } else {
            Shooter.shooter(gc);
        }
    }
}
