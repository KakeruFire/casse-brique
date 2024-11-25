package org.openjfx.Sprites;

import org.openjfx.BreakOut;

public class Projectile extends Sprite {
    private int speedX;
    private int speedY;

    // Constructeur
    public Projectile(int x, int y, int width, int height, int speedX, int speedY) {
        super(x, y, width, height);
        this.speedX = speedX;
        this.speedY = speedY;
    }

    // Méthode pour cloner le projectile
    public Projectile cloneProjectile() {
        return new Projectile(Plateforme.getPWidth() / 2 - width / 2, Plateforme.getPHeight() / 2 + height,
                this.getWidth(), this.getHeight(), this.speedX, this.speedY);
    }

    // Méthode de déplacement
    public void move() {
        this.setPosX(this.posX + speedX);
        this.setPosY(this.posY + speedY);
    }

    // Détection si hors de l'écran
    public boolean isOutOfScreen() {
        return this.posX < 0 || this.posX > BreakOut.getScreenWidth() || this.posY < 0
                || this.posX > BreakOut.getScreenHeight();
    }

    public void shoot() {
        Projectile projectile = cloneProjectile();
        projectile.add();
    }

}
