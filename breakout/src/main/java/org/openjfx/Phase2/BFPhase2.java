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
    private static Projectile origin = new Projectile(-10, -68, 10, 10, 1, 90, "");
    private static Boss boss = new Boss();
    private static ArrayList<Enemy> enemies = Enemy.getAllEnemies();
    private static long currentTime = 0;
    private static Player player = new Player();

    // ! GETTER

    public static Boss getBoss() {
        return boss;
    }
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
    /**
     * Méthode qui rénitialise la phase2
     */
    public static void reset(){
        currentTime = 0;
        player.reset();
        enemies.clear();
        //TODO le faire pour le reste
        Shooter.reset();
    }

    public static void draw(GraphicsContext gc){
        //origin.drawHitbox(gc);
        player.draw(gc, currentTime);
    }

    public static void drawBoss(GraphicsContext gc){
        boss.drawHitbox(gc);
    }
    /**
     * Méthode qui gère la collision entre un projecile et le joueur
     * @param project
     * @param player
     */
    public static void playerCollision(Projectile project, Player player){
        if(project.isCollide(player)){
                    
            if(!player.isInvincible()){
                player.getShooted(currentTime);
                project.kill();
                BreakOut.getInstance().perteDeVies();
            }
        }
    }

    // ? Est ce qu'on va garder les minions?
    public static void initializeEnemies() {
        // Ajoutez des ennemis avec différentes positions
        enemies.add(new Enemy(100, 50, 50, 50, "enemy.png", 2));
        enemies.add(new Enemy(200, 50, 50, 50, "enemy.png", 2)); 
    }

    public static void bossFight(GraphicsContext gc){
        currentTime++;
        draw(gc);
        Shooter.shooter(gc);
        /*
        if(currentTime % 20 == 0){
            origin.shoot();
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
        if(currentTime % 150 == 0){
            initializeEnemies();
        }
        Enemy.updateEnemies(gc, currentTime);*/
    }
}
