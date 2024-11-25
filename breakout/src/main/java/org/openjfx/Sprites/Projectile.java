package org.openjfx.Sprites;

import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class Projectile extends Sprite {
    private int speedX;
    private int speedY;

    // Constructeur
    public Projectile(int x, int y, int width, int height, int speedX, int speedY) {
        super(x,y,width, height); 
        this.speedX = speedX;
        this.speedY = speedY;
    }

    // Méthode pour cloner le projectile
    public Projectile cloneProjectile() {
        return new Projectile(Plateforme.getPWidth()/2, Plateforme, this.getWidth(), this.getHeight(), this.speedX, this.speedY);
    }

    // Méthode de déplacement
    public void move() {
        this.setX(this.getX() + speedX);
        this.setY(this.getY() + speedY);
    }

    // Détection des collisions avec une brique
    public boolean collidesWith(Rectangle other) {
        return this.getBoundsInParent().intersects(other.getBoundsInParent());
    }

    // Détection si hors de l'écran
    public boolean isOutOfScreen(int screenWidth, int screenHeight) {
        return this.getX() < 0 || this.getX() > screenWidth || this.getY() < 0 || this.getY() > screenHeight;
    }
}
