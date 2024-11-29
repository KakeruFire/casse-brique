package org.openjfx.Sprites;

import java.util.List;

import org.openjfx.Sprites.Sprite;

public class Enemy extends Sprite {
    private int speed;
    private long lastShootLoop; // La dernier fois (temps) qu'un ennemi a tiré
    private long shootInterval; // Intervalle entre les tirs

    // Constructeur
    public Enemy(int x, int y, int width, int height, String image, int speed, long shootInterval){
        super(x, y, width, height, image);
        this.speed = speed;
        this.shootInterval = shootInterval;
        this.lastShootLoop = 0;
    }

    // ! GETTER ET SETTER
    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public void moveDown(){
        this.setPosY(getPosY() + speed);
    }

    public void shoot(long loop, List<Projectile> projectiles){
        if (loop - lastShootLoop >= shootInterval){
            Projectile proj = new Projectile(
                this.getPosX() + this.getWidth() / 2 - 5, // Centrer le projectile
                this.getPosY() + this.getHeight()
            );
            projectiles.add(proj);
            lastShootLoop = loop; // Met à jour la dernière loop du tir
        }
    }
}