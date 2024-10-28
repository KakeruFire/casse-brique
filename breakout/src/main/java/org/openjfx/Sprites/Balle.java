package org.openjfx.Sprites; // Déclaration du package contenant la classe

import org.openjfx.BreakOut; // Importation de la classe BreakOut
import javafx.scene.canvas.GraphicsContext; // Importation de GraphicsContext pour le dessin

public class Balle extends Sprite { // Déclaration de la classe Balle, qui hérite de Sprite
    private static final int largeur = BreakOut.getScreenWidth(); // Largeur de l'écran du jeu
    private static final int hauteur = BreakOut.getScreenHeight(); // Hauteur de l'écran du jeu
    private final int radius; // Rayon de la balle
    private int vy; // Vitesse verticale de la balle
    private int vx; // Vitesse horizontale de la balle
    private int speed;
    private int vmin; // Vitesse minimale de la balle
    private int vmax; // Vitesse maximale de la balle
    private static boolean isStuck = true;

    // Constructeur de la classe Balle
    public Balle(int speed) {
        super((largeur / 2), (hauteur / 2), 16, 16, ""); // Appel du constructeur de la classe parente (Sprite) pour
                                                         // initialiser la position et la taille de la balle
        this.vx = speed; // Initialisation de la vitesse horizontale
        this.vy = speed; // Initialisation de la vitesse verticale
        this.speed = speed;
        this.radius = this.width / 2; // Initialisation du rayon de la balle
    }

    // Méthodes d'accès pour récupérer la vitesse verticale
    public int getVy() {
        return this.vy; // Retourne la vitesse verticale
    }

    // Méthodes d'accès pour récupérer la vitesse horizontale
    public int getVx() {
        return this.vx; // Retourne la vitesse horizontale
    }

    // Méthode pour définir la vitesse verticale
    public void setVy(int vy) {
        this.vy = vy; // Définit la vitesse verticale
    }

    // Méthode pour définir la vitesse horizontale
    public void setVx(int vx) {
        this.vx = vx; // Définit la vitesse horizontale
    }

    // Méthode pour récupérer le rayon de la balle
    public int getRad() {
        return this.radius; // Retourne le rayon de la balle
    }

    // Méthode pour vérifier la collision avec la raquette
    public boolean checkCollisionWithRaquette(Plateforme plateform) {
        // Vérifie si la balle touche la raquette
        int raquettePosX = plateform.getPosX(); // Position horizontale de la raquette
        int raquettePosY = plateform.getPosY(); // Position verticale de la raquette
        int raquetteWidth = plateform.getWidth(); // Largeur de la raquette
        int raquetteHeight = plateform.getHeight(); // Hauteur de la raquette

        boolean toucheDroite = this.posX + radius >= raquettePosX; // Vérifie si la balle est à droite de la raquette
        boolean toucheGauche = this.posX - radius <= raquettePosX + raquetteWidth; // Vérifie si la balle est à gauche
                                                                                   // de la raquette
        boolean toucheDessus = this.posY + radius >= raquettePosY; // Vérifie si la balle est au-dessus de la raquette
        boolean toucheDessous = this.posY - radius <= raquettePosY + raquetteHeight; // Vérifie si la balle est
                                                                                     // en-dessous de la raquette

        return toucheDroite && toucheGauche && toucheDessus && toucheDessous; // Retourne vrai si toutes les conditions
                                                                              // de collision sont remplies
    }

    // Méthode pour vérifier la collision avec un sprite
    public boolean isCollideWithSprite(Sprite sprite) {
        return this.posX + radius / 2 > sprite.getPosX()
                && this.posX - radius / 2 < sprite.getPosX() + sprite.getWidth() &&
                this.posY + radius > sprite.getPosY() && this.posY - radius / 2 < sprite.getPosY() + sprite.getHeight();
    }

    /**
     * Méthode qui modifie la trajectoire de la balle selon l'endroit d'impact et la
     * trajectoire initiale;
     */
    public void changeTrajectory(Brick brique) {
        if (this.isCollideWithSprite(brique)) {
            // Collision avec le haut et le bas
            boolean b = false;
            if (this.isCollideWithSprite(brique.getUp()) || this.isCollideWithSprite(brique.getDown())) {
                this.vy = -this.vy;
                b = true;
            }
            // Collision avec les côté
            if (this.isCollideWithSprite(brique.getLeft()) || this.isCollideWithSprite(brique.getRight())) {
                this.vx = -this.vx;
                if (b)
                    this.vy = -this.vy;
            }
        }
    }

    /*
     * Méthode pour vérifier la collision avec les murs
     */
    public boolean checkCollisionWithWallHori(int largeur) {
        // Vérifie si la balle touche les bords gauche ou droit de l'écran
        if (this.posX - this.radius <= 0 || this.posX >= largeur - this.radius * 2) { // Si la balle est à gauche ou à
                                                                                      // droite de l'écran
            return true; // Retourne vrai si collision
        }
        return false; // Retourne faux si aucune collision n'est détectée
    }

    /* Méthode pour vérifier la collision avec le plafond */
    public boolean checkCollisionWithWallVerti() {
        // Vérifie si la balle touche le plafond
        if (this.posY - this.radius * 2 <= 55) // Si la balle est au-dessus du plafond (55 pour qu'elle ne rentre pas
                                               // dans la scorebar)
            return true; // Retourne vrai si collision
        return false; // Retourne faux si aucune collision n'est détectée
    }

    /* Méthode pour vérifier la collision avec le sol */
    public boolean checkCollisionWiththeground(Plateforme plateforme) {
        // Vérifie si la balle touche le sol
        if (this.posY > plateforme.getPosY()) // Si la balle est en dessous de la plateforme
            return true; // Retourne vrai si collision
        return false; // Retourne faux si aucune collision n'est détectée
    }

    /* Méthode pour vérifier la collision avec les murs */
    public void reboundHorizontal() {
        if (this.vx == 0) {
            this.vx = speed;
        }
        this.vx = -vx; // Inverse la vitesse horizontale de la balle
    }

    public void reboundMilieu() {
        this.vx = 0;
    }

    // Méthode pour inverser la direction horizontale de la balle (gauche)
    public void reboundHorizontalGauche() {
        if (this.vx == 0) {
            this.vx = -speed;
        } else {
            this.vx = -Math.abs(vx);
        } // Assure que la vitesse horizontale est positive (vers la gauche)
    }

    // Méthode pour inverser la direction horizontale de la balle (droite)
    public void reboundHorizontalDroite() {
        if (this.vx == 0) {
            this.vx = speed;
        } else {
            this.vx = Math.abs(vx);// Assure que la vitesse horizontale est négative (vers la droite)
        }
    }

    // Méthode pour inverser la direction verticale de la balle
    public void reboundVertical() {
        this.vy = -vy; // Inverse la vitesse verticale de la balle
    }

    // Méthode pour mettre à jour la position de la balle
    public void updatePosition(Plateforme plateforme) {
        if (!isStuck) {
            // Met à jour la position de la balle en fonction de sa vitesse et du temps
            // écoulé
            this.posX += vx; // Mise à jour de la position horizontale
            this.posY += vy; // Mise à jour de la position verticale
        } else {
            // Positionnez la balle au centre de la plateforme
            this.posX = plateforme.getPosX() + (plateforme.getWidth() / 2);
            this.posY = plateforme.getPosY() - this.radius - 2; // Juste au-dessus de la plateforme
        }
    }

    public static void release() {
        isStuck = false; // Méthode pour libérer la balle
    }

    public static void setIsstuck(boolean a) {
        isStuck = a;
    }

    // Méthode pour réinitialiser la position de la balle
    public void resetPosition(Plateforme plateforme) {
        // Positionnez la balle au centre de la plateforme
        this.posX = plateforme.getPosX() + (plateforme.getWidth() / 2);
        this.posY = plateforme.getPosY() - this.radius - 2; // Juste au-dessus de la plateforme
        this.vx = Math.abs(vx);
        this.vy = Math.abs(vy);
    }

    public static void startingball(boolean a) {
        if (a == true) {
            release();
        }
    }

    // Méthode pour dessiner la balle
    public void drawball(GraphicsContext gc) {
        gc.fillOval(posX, posY, radius, radius); // Dessine un ovale représentant la balle
    }

    public void pause() {
        this.vy = 0;
        this.vx = 0;
    }

    public void resume() {
        this.vy = this.speed;
        this.vx = this.speed;
    }

}
