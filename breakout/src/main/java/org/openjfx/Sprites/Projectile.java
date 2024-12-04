package org.openjfx.Sprites;

import java.util.ArrayList;

import org.openjfx.Main.BreakOut;

public class Projectile extends Sprite {
    private int vx = 0;
    private int vy = 0;
    private int speed;
    private static ArrayList<Projectile> allProjectile = new ArrayList<Projectile>();

    // Constructeur
    public Projectile(int posX, int posY, int width, int height, int speed, String imageName) {
        super(posX, posY, width, height, imageName);
        this.speed = speed;
        this.vx = speed;
        this.vy = speed;
    }
    public static ArrayList<Projectile> getAllProjectile() {
        return allProjectile;
    }

    // Méthode pour cloner le projectile
    public Projectile cloneProjectile() {
        Projectile ret = new Projectile(this.posX, this.posY, this.width, this.height, this.speed, "");
        ret.setImage(this.image);
        return ret;
    }

    // Méthode de déplacement
    public void move() {
        this.setPosX(this.posX + vx);
        this.setPosY(this.posY + vy);
    }
    /**
     * Méthode qui fait bouger le projectile en fonction de l'angle donné.
     * @param angle l'angle en degrés, où 0 correspond à un mouvement horizontal vers la droite.
     */
    public void move(int angle) {
        // Conversion de l'angle en radians pour les calculs trigonométriques
        double angleRad = Math.toRadians(angle);

        // Calcul des nouvelles composantes de vitesse
        int vitesse = (int) Math.sqrt(vx * vx + vy * vy); // Magnitude actuelle de la vitesse
        this.vx = (int) (vitesse * Math.cos(angleRad));
        this.vy = (int) (vitesse * Math.sin(angleRad));

        // Mise à jour de la position
        move();
    }

    // Détection si hors de l'écran
    public boolean isOutOfScreen() {
        return this.posX < 0 || this.posX > BreakOut.getScreenWidth() || this.posY < 0
                || this.posY > BreakOut.getScreenHeight();
    }
    /**
     * Méthode qui permet de clôné le projectile actuel dans allProjectile
     */
    public void shoot() {
        Projectile projectile = cloneProjectile();
        projectile.add();
    }
    /**
     * Méthode qui permet de clôné le projectile actuel dans allProjectile
     * @param x un entier qui est la position en x ou sera le nouveau projectile
     * @param y un entier qui est la position en y ou sera le nouveau projectile
     */
    public void shoot(int x, int y){
        Projectile projectile = cloneProjectile();
        projectile.setPosX(x);
        projectile.setPosY(y);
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
