package org.openjfx.Phase2;

import java.util.ArrayList;
import java.util.List;

import org.openjfx.Main.BreakOut;
import org.openjfx.Sprites.Boss;
import org.openjfx.Sprites.Hitbox;
import org.openjfx.Sprites.Projectile;
import org.openjfx.Sprites.Sprite;

import javafx.scene.canvas.GraphicsContext;

public class BFPhase2 {
    private static Projectile origin = new Projectile(-10, -68, 10, 10, 80, 270, "");
    private static Boss boss = new Boss();
    private static ArrayList<Enemy> enemies = Enemy.getAllEnemies();
    private static Projectile originEnemy = new Projectile(0, 0, 10, 5, 100, 90, "");
    private static long currentTime = 0;
    private static final int playerDim = 50; //Dimension du joueur
    private static Sprite player = new Sprite(0, 0, playerDim, playerDim, "cake.png", new Hitbox(playerDim/2, playerDim/2, playerDim/4, playerDim/4));

    // ! GETTER

    public static Boss getBoss() {
        return boss;
    }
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
    /**
     * Méthode qui rénitialise la phase2
     */
    public static void reset(){
        currentTime = 0;
        enemies.clear();
        //TODO le faire pour le reste
        Shooter.reset();
    }

    public static void draw(GraphicsContext gc){
        //origin.drawHitbox(gc);
        player.draw(gc);
        player.drawHitbox(gc);
    }

    public static void drawBoss(GraphicsContext gc){
        boss.drawHitbox(gc);
    }

    public static void initializeEnemies() {
        // Ajoutez des ennemis avec différentes positions
        for (int i = 1; i < 10; i++) {
            enemies.add(new Enemy(100 * i, -50, 50, 50, "enemy.png", 1));
        }
    }

    public static void enemiesShoot(){
        for (int j = 0; j < enemies.size(); j++) {
            originEnemy.shoot(enemies.get(j).getPosX() + enemies.get(j).getWidth()/2, enemies.get(j).getPosY()*2);
        }
    }

    public static void bossFight(GraphicsContext gc){
        currentTime++;
        draw(gc);
        if(currentTime % 40 == 0){
            origin.shoot(player.getPosX() + player.getWidth()/2, player.getPosY());
        }
        for(int i = 0; i < Projectile.getAllProjectile().size(); i++){
            Projectile s = Projectile.getAllProjectile().get(i);
            if(s != null){
                s.move();
                s.drawHitbox(gc);
                for (int j = 0; j < enemies.size(); j++) {
                    if(s.isCollide(enemies.get(j))){
                        enemies.remove(enemies.get(j));
                    }
                }
                if(s.isOutOfScreen()){
                    s.kill();
                }
            }
        }
        if(currentTime % 100 == 0){
            initializeEnemies();
            enemiesShoot();
        }
        for(int i = 0; i < Projectile.getAllProjectile().size(); i++){
            Projectile s = Projectile.getAllProjectile().get(i);
            if(s != null){
                s.move();
                s.drawHitbox(gc);
                if(s.isOutOfScreen()){
                    s.kill();
                }
            }
        }
        Enemy.updateEnemies(gc);
    }
}
