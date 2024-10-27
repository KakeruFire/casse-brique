package org.openjfx.Sprites;

import org.openjfx.BreakOut;
import javafx.scene.canvas.GraphicsContext;

/**
 * Classe Balle représentant une balle dans le jeu de casse-brique.
 * La classe gère les propriétés et comportements de la balle, notamment les collisions avec
 * la raquette, les briques et les murs, ainsi que les rebonds.
 * La balle est dessinée sur un canvas en utilisant un contexte graphique (GraphicsContext).
 */
public class Balle extends Sprite {
    private static final int largeur = BreakOut.getScreenWidth(); // Largeur de l'écran du jeu
    private static final int hauteur = BreakOut.getScreenHeight(); // Hauteur de l'écran du jeu
    private final int radius; // Rayon de la balle
    private int vy; // Vitesse verticale de la balle
    private int vx; // Vitesse horizontale de la balle
    private int speed; // Vitesse initiale de la balle
    private int vmin; // Vitesse minimale de la balle
    private int vmax; // Vitesse maximale de la balle

    /**
     * Constructeur de la classe Balle.
     * Initialise la position de la balle au centre de l'écran, ainsi que sa vitesse
     * horizontale et verticale.
     * @param speed La vitesse initiale de la balle.
     */
    public Balle(int speed) {
        super((largeur / 2), (hauteur / 2), 16, 16, "");
        this.vx = speed;
        this.vy = speed;
        this.speed = speed;
        this.radius = this.width / 2;
    }

    /**
     * Vérifie la collision avec la raquette.
     * @param plateform La plateforme (raquette) avec laquelle vérifier la collision.
     * @return true si la balle entre en collision avec la raquette, false sinon.
     */
    public boolean checkCollisionWithRaquette(Plateforme plateform) {
        int raquettePosX = plateform.getPosX();
        int raquettePosY = plateform.getPosY();
        int raquetteWidth = plateform.getWidth();
        int raquetteHeight = plateform.getHeight();

        boolean toucheDroite = this.posX + radius >= raquettePosX;
        boolean toucheGauche = this.posX - radius <= raquettePosX + raquetteWidth;
        boolean toucheDessus = this.posY + radius >= raquettePosY;
        boolean toucheDessous = this.posY - radius <= raquettePosY + raquetteHeight;

        return toucheDroite && toucheGauche && toucheDessus && toucheDessous;
    }

    /**
     * Vérifie la collision avec une brique.
     * @param brique La brique avec laquelle vérifier la collision.
     * @return true si la balle entre en collision avec la brique, false sinon.
     */
    public boolean isCollideWithBrick(Brick brique) {
        return this.posX + radius > brique.getPosX() && this.posX - radius < brique.getPosX() + brique.getWidth() &&
                this.posY + radius/2 > brique.getPosY() && this.posY - radius/2 < brique.getPosY() + brique.getHeight();
    }

    /**
     * Change la trajectoire de la balle en fonction de la collision avec une brique.
     * @param brique La brique impliquée dans la collision.
     */
    public void changeTrajectory(Brick brique) {
        if (this.vy > 0) {
            this.vy = -Math.abs(this.vy);
        } else if (this.vy < 0) {
            this.vy = Math.abs(this.vy);
        }
    }

    /**
     * Vérifie la collision avec les murs horizontaux.
     * @param largeur La largeur de l'écran.
     * @return true si la balle entre en collision avec un mur horizontal, false sinon.
     */
    public boolean checkCollisionWithWallHori(int largeur) {
        return posX <= 0 || posX >= largeur - radius * 2;
    }

    /**
     * Vérifie la collision avec le plafond.
     * @return true si la balle entre en collision avec le plafond, false sinon.
     */
    public boolean checkCollisionWithWallVerti() {
        return this.posY - this.radius * 2 <= 55;
    }

    /**
     * Vérifie la collision avec le sol.
     * @param plateforme La plateforme avec laquelle vérifier la collision avec le sol.
     * @return true si la balle entre en collision avec le sol, false sinon.
     */
    public boolean checkCollisionWiththeground(Plateforme plateforme) {
        return this.posY > plateforme.getPosY();
    }

    /**
     * Fait rebondir la balle horizontalement (inverse la vitesse horizontale).
     */
    public void reboundHorizontal() {
        if (this.vx == 0) {
            this.vx = speed;
        }
        this.vx = -vx;
    }

    /**
     * Annule le mouvement horizontal de la balle.
     */
    public void reboundMilieu() {
        this.vx = 0;
    }

    /**
     * Fait rebondir la balle vers la gauche (inverse la vitesse vers la gauche).
     */
    public void reboundHorizontalGauche() {
        if (this.vx == 0) {
            this.vx = -speed;
        } else {
            this.vx = -Math.abs(vx);
        }
    }

    /**
     * Fait rebondir la balle vers la droite (inverse la vitesse vers la droite).
     */
    public void reboundHorizontalDroite() {
        if (this.vx == 0) {
            this.vx = speed;
        } else {
            this.vx = Math.abs(vx);
        }
    }

    /**
     * Fait rebondir la balle verticalement (inverse la vitesse verticale).
     */
    public void reboundVertical() {
        this.vy = -vy;
    }

    /**
     * Met à jour la position de la balle en fonction de sa vitesse actuelle.
     */
    public void updatePosition() {
        this.posX += vx;
        this.posY += vy;
    }

    /**
     * Accesseur pour la vitesse verticale de la balle.
     * @return La vitesse verticale de la balle.
     */
    public int getVy() {
        return this.vy;
    }

    /**
     * Accesseur pour la vitesse horizontale de la balle.
     * @return La vitesse horizontale de la balle.
     */
    public int getVx() {
        return this.vx;
    }

    /**
     * Mutateur pour définir la vitesse verticale de la balle.
     * @param vy La nouvelle vitesse verticale de la balle.
     */
    public void setVy(int vy) {
        this.vy = vy;
    }

    /**
     * Mutateur pour définir la vitesse horizontale de la balle.
     * @param vx La nouvelle vitesse horizontale de la balle.
     */
    public void setVx(int vx) {
        this.vx = vx;
    }

    /**
     * Récupère le rayon de la balle.
     * @return Le rayon de la balle.
     */
    public int getRad() {
        return this.radius;
    }

    /**
     * Réinitialise la position de la balle au centre de l'écran.
     */
    public void resetPosition() {
        this.posX = (largeur / 2);
        this.posY = (hauteur / 2);
        this.vx = Math.abs(vx);
        this.vy = Math.abs(vy);
    }

    /**
     * Dessine la balle à l'écran.
     * @param gc Le contexte graphique pour dessiner la balle.
     */
    public void drawball(GraphicsContext gc) {
        gc.fillOval(posX, posY, radius, radius);
    }
}
