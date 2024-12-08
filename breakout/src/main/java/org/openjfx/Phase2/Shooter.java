package org.openjfx.Phase2;

import org.openjfx.Main.BreakOut;
import org.openjfx.Sprites.Projectile;

import javafx.scene.canvas.GraphicsContext;

public class Shooter {
    private static Boss2 boss = new Boss2(BreakOut.getScreenWidth()/2 - Boss2.getbossWidth()/2, 50);//Le boss
    private static long currentTime = 0;//Le nombre de tour de bouble interne

    //Les informations des projectiles
    private static final int projectileDimension = 10; //Taille des projectiles
    private static final int projectileSpeed = 2;

    //Les différents types de projectile
    private static Projectile cross = new Projectile(0, 0, projectileDimension, projectileDimension, projectileSpeed, 0, "projectile/orb.png");
    private static Projectile circle = new Projectile(0, 0, projectileDimension, projectileDimension, projectileSpeed, 0, "projectile/orb2.png");
    private static Projectile tracker = new Projectile(0, 0, projectileDimension*2, projectileDimension*2, projectileSpeed/2, 0, "projectile/orb3.png");


    public static Boss2 getBoss() {
        return boss;
    }
    public static void draw(GraphicsContext gc){
        boss.draw(gc);
    }
    public static void shooter(GraphicsContext gc){
        currentTime++;
        draw(gc);

        for (int i = 0; i < Projectile.getAllProjectile().size(); i++) {
            Projectile project = Projectile.getAllProjectile().get(i);
            project.move();
        }
    }
}
