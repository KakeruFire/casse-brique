package org.openjfx.Sprites;

import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class Projectile extends Rectangle {
    private double speedX;
    private double speedY;

    // Constructeur
    public Projectile(double x, double y, double width, double height, double speedX, double speedY) {
        super(width, height, Color.RED); // Rectangle rouge représentant le projectile
        this.setX(x);
        this.setY(y);
        this.speedX = speedX;
        this.speedY = speedY;
    }

    // Méthode pour cloner le projectile
    public Projectile cloneProjectile() {
        return new Projectile(this.getX(), this.getY(), this.getWidth(), this.getHeight(), this.speedX, this.speedY);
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
    public boolean isOutOfScreen(double screenWidth, double screenHeight) {
        return this.getX() < 0 || this.getX() > screenWidth || this.getY() < 0 || this.getY() > screenHeight;
    }
}
