package org.openjfx.Sprites;

import java.util.ArrayList;

import org.openjfx.Main.BreakOut;

public class Projectile extends Sprite {
    private static int width = 5;
    private static int height = 10;
    private static int speedX = 0;
    private static int speedY = -2;
    private static ArrayList<Projectile> allProjectile = new ArrayList<Projectile>();

    // Constructeur
    public Projectile(int posX, int posY) {
        super(posX, posY, width, height);
    }
    public static ArrayList<Projectile> getAllProjectile() {
        return allProjectile;
    }

    // Méthode pour cloner le projectile
    public Projectile cloneProjectile() {
        return new Projectile(BreakOut.getInstance().getPlat().getPosX() + BreakOut.getInstance().getPlat().getWidth() / 2 - width / 2, BreakOut.getInstance().getPlat().posY + height);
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
    /**
     * Méthode qui ajoute le sprite dans allProjectile
     */
    public void add(){
        allProjectile.add(this);
    }
    /**
     * Méthode qui supprime le sprite de allProjectile
     */
    public void kill(){
        allProjectile.remove(this);
    }

}
