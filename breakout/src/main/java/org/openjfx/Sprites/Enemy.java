package org.openjfx.Sprites;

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
}