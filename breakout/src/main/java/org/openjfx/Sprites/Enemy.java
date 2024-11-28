package org.openjfx.Sprites;

import org.openjfx.Sprites.Sprite;

public class Enemy extends Sprite {
    private int speed;

    public Enemy(int x, int y, int width, int height, String image, int speed){
        super(x, y, width, height, image);
        this.speed = speed;
    }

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
