package org.openjfx.Phase2;

import org.openjfx.Sprites.Projectile;
import org.openjfx.Sprites.Sprite;

import javafx.scene.canvas.GraphicsContext;

public class BFPhase2 {
    private static Projectile origin = new Projectile(-10, -68);

    public static void draw(GraphicsContext gc){
        origin.drawHitbox(gc);
    }
    public static void bossFight(GraphicsContext gc, long loop){
        if(loop %20 == 0){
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
    }
}
