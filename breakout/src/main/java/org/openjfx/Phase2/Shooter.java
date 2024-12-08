package org.openjfx.Phase2;

import java.util.ArrayList;

import org.openjfx.Main.BreakOut;
import org.openjfx.Sprites.Projectile;
import org.openjfx.Sprites.Sprite;

import javafx.scene.canvas.GraphicsContext;

public class Shooter {
    private static Sprite player = BFPhase2.getPlayer();
    private static Boss2 boss = new Boss2(BreakOut.getScreenWidth()/2 - Boss2.getbossWidth()/2, 50);//Le boss
    private static long currentTime = 0;//Le nombre de tour de bouble interne
    private static ArrayList<Projectile> playerProjectile = new ArrayList<>();

    private static int playerShootInterval = 20; //Interval de tir du joueur

    //Les informations des projectiles
    private static final int projectileDimension = 15; //Taille des projectiles
    private static final int projectileSpeed = 40;
    private static final double[] bossCord ={boss.getPosX() + boss.getWidth()/2, boss.getPosY() + boss.getHeight()/2};//L'endroit ou commencer les tirs du boss

    //Les différents types de projectile
    private static Projectile projectPlayer = new Projectile(0, 0, projectileDimension/4, projectileDimension, projectileSpeed*3, 270, "null");

    private static Projectile cross = new Projectile(0, 0, projectileDimension, projectileDimension, projectileSpeed*4, 0, "projectile/orb.png");
    private static Projectile circle = new Projectile(0, 0, projectileDimension, projectileDimension, projectileSpeed, 0, "projectile/orb2.png");
    private static Projectile tracker = new Projectile(0, 0, projectileDimension*2, projectileDimension*2, projectileSpeed/2, 0, "projectile/orb3.png");

    public static Boss2 getBoss() {
        return boss;
    }
    public static int getPlayerShootInterval() {
        return playerShootInterval;
    }
    /**
     * Méthode qui fait tiré le joueur et gère ses tirs
     * @param gc
     */
    private static void playerShoot(GraphicsContext gc){
        
        if(currentTime % playerShootInterval == 0){
            projectPlayer.shoot(player.getPosX() + player.getWidth()/2, player.getPosY(), playerProjectile);
        }
        for (int i = 0; i < playerProjectile.size(); i++) {
            Projectile project = playerProjectile.get(i);
            project.move();
            project.drawHitbox(gc, "#19B000");

            //Collision avec le boss
            if(project.isCollide(boss)){
                System.out.println(boss.getHp());
                playerProjectile.remove(project);
                boss.setHp(boss.getHp() - 1);
            }
        }
    }
    /**
     * Méthode qui fait tirer le boss
     * @param gc
     */
    private static void bossShoot(){
        //Deuxième phase du combat de boss
        if(boss.getHp() == 2*boss.getHpMax()/3){

        }
        //Troisième phase du combat de boss
        else if(boss.getHp() == boss.getHpMax()/3){

        }
        //Première phase du combat de boss
        else{
            if(currentTime % 20 == 0){
                cross.cross(bossCord[0], bossCord[1], 45);
            }if(currentTime >= 500){
                if(currentTime % 50 == 0){
                    circle.circle(25, bossCord[0], bossCord[1], 20);
                }
            }
        }
    }
    private static void handleBossShoot(GraphicsContext gc){
        bossShoot();
        //Boucle des tirs
        for (int i = 0; i < Projectile.getAllProjectile().size(); i++) {
            Projectile project = Projectile.getAllProjectile().get(i);
            project.draw(gc);

            if(true){
                project.move();
            }
            //Collision avec le  joueur
            if(project.isCollide(player)){
                project.kill();
                //TODO diminution de la vie
            }
        }
    }
    /**
     * Méthode qui gère toute la deuxième partie du combat de boss
     * @param gc
     */
    public static void shooter(GraphicsContext gc){
        currentTime++;
        playerShoot(gc);
        handleBossShoot(gc);

        draw(gc);
        
    }
    public static void draw(GraphicsContext gc){
        boss.drawHitbox(gc);
        //boss.draw(gc);
    }
}
