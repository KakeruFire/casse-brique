package org.openjfx.Phase2;

import java.util.ArrayList;
import java.util.List;

import org.openjfx.Main.BreakOut;
import org.openjfx.Sprites.Boss;
import org.openjfx.Sprites.Enemy;
import org.openjfx.Sprites.Projectile;
import org.openjfx.Sprites.Sprite;

import javafx.scene.canvas.GraphicsContext;

public class BFPhase2 {
    private static Projectile origin = new Projectile(-10, -68);
    private static Boss boss = new Boss();
    private List<Enemy> enemies = new ArrayList<>();
    private List<Projectile> enemiesProjectiles = new ArrayList<>();
    private List<Projectile> bossProjectiles = new ArrayList<>();

    // ! GETTER

    public static Boss getBoss() {
        return boss;
    }

    public static Projectile getOrigin() {
        return origin;
    }

    public List<Projectile> getBossProjectiles() {
        return bossProjectiles;
    }

    public List<Projectile> getEnemiesProjectiles() {
        return enemiesProjectiles;
    }

    public List<Enemy> getEnemies() {
        return enemies;
    }

    public static void draw(GraphicsContext gc){
        origin.drawHitbox(gc);
    }

    public static void drawBoss(GraphicsContext gc){
        boss.drawHitbox(gc);
    }

    // ? Est ce qu'on va garder les minions?
    public void initializeEnemies() {
        // Ajoutez des ennemis avec différentes positions et intervalles de tir
        enemies.add(new Enemy(100, 50, 50, 50, "enemy.png", 2, 100));  // Tire toutes les 100 ticks
        enemies.add(new Enemy(200, 50, 50, 50, "enemy.png", 2, 150));  // Tire toutes les 150 ticks
    }

    public static void bossFight(GraphicsContext gc, long loop){
        if(loop % 20 == 0){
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
        boss.updateProjectiles(gc);
        boss.draw(gc);

        if(boss.is)
    }

    public void update(GraphicsContext gc, long currentTime){ // currentTime = loop
        // Mettre à jour les ennemis
        for (Enemy enemy : enemies) {
            enemy.moveDown();                 // Déplacer les ennemis
            enemy.shoot(currentTime, enemiesProjectiles); // Vérifier s'ils doivent tirer
        }

        // Mettre à jour les projectiles
        for (Projectile projectile : enemiesProjectiles) {
            projectile.move();
        }
        enemiesProjectiles.removeIf(Projectile::isOutOfScreen); // Supprimer les projectiles hors écran

        // Dessiner tous les éléments
        drawEnemies(gc);
    }

    public void drawEnemies(GraphicsContext gc) {
        // Efface l'écran
        gc.clearRect(0, 0, BreakOut.getScreenWidth(), BreakOut.getScreenHeight());

        // Dessiner les ennemis
        for (Enemy enemy : enemies) {
            gc.drawImage(enemy.getImage(), enemy.getPosX(), enemy.getPosY(), enemy.getWidth(), enemy.getHeight());
        }

        // Dessiner les projectiles
        for (Projectile projectile : enemiesProjectiles) {
            gc.fillRect(projectile.getPosX(), projectile.getPosY(), 5, 10); // Représentation simple
        }
    }


}
