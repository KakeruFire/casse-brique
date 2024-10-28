package org.openjfx.Sprites;

import org.openjfx.BreakOut;
import javafx.scene.canvas.GraphicsContext;

public class Balle extends Sprite {
    private static final int largeur = BreakOut.getScreenWidth();
    private static final int hauteur = BreakOut.getScreenHeight();
    private final int radius;
    private int vy;
    private int vx;
    private int speed;
    private int vmin;
    private int vmax;
    private static boolean isStuck = true;

    /**
     * Constructeur de la classe Balle
     * 
     * @param speed la vitesse initiale de la balle
     */
    public Balle(int speed) {
        super((largeur / 2), (hauteur / 2), 16, 16, "");
        this.vx = speed;
        this.vy = speed;
        this.speed = speed;
        this.radius = this.width / 2;
    }

    // Méthodes d'accès pour récupérer les vitesses verticale et horizontale
    public int getVy() {
        return this.vy;
    }

    public int getVx() {
        return this.vx;
    }

    // Méthodes pour définir les vitesses verticale et horizontale
    public void setVy(int vy) {
        this.vy = vy;
    }

    public void setVx(int vx) {
        this.vx = vx;
    }

    // Méthode pour récupérer le rayon de la balle
    public int getRad() {
        return this.radius;
    }

    /**
     * Vérifie la collision avec la plateforme
     * 
     * @param plateforme la plateforme avec laquelle vérifier la collision
     * @return true si collision détectée, sinon false
     */
    public boolean checkCollisionWithRaquette(Plateforme plateforme) {
        return this.posX + radius >= plateforme.getPosX()
                && this.posX - radius <= plateforme.getPosX() + plateforme.getWidth()
                && this.posY + radius >= plateforme.getPosY()
                && this.posY - radius <= plateforme.getPosY() + plateforme.getHeight();
    }

    /**
     * Vérifie la collision avec un sprite (comme une brique)
     * 
     * @param sprite le sprite à vérifier
     * @return true si collision détectée, sinon false
     */
    public boolean isCollideWithSprite(Sprite sprite) {
        return this.posX + radius > sprite.getPosX()
                && this.posX - radius < sprite.getPosX() + sprite.getWidth()
                && this.posY + radius > sprite.getPosY()
                && this.posY - radius < sprite.getPosY() + sprite.getHeight();
    }

    /**
     * Modifie la trajectoire de la balle en fonction de l'impact avec une brique
     * 
     * @param brique la brique touchée
     */
    public void changeTrajectory(Brick brique) {
        boolean collisionTopOrBottom = this.isCollideWithSprite(brique.getUp())
                || this.isCollideWithSprite(brique.getDown());
        boolean collisionSide = this.isCollideWithSprite(brique.getLeft())
                || this.isCollideWithSprite(brique.getRight());

        if (collisionTopOrBottom)
            this.vy = -this.vy;
        if (collisionSide)
            this.vx = -this.vx;
    }

    /**
     * Vérifie la collision avec les murs horizontaux (gauche et droite)
     * 
     * @param largeur largeur de l'écran de jeu
     * @return true si collision avec les murs latéraux détectée, sinon false
     */
    public boolean checkCollisionWithWallHori(int largeur) {
        return this.posX - this.radius <= 0 || this.posX >= largeur - this.radius * 2;
    }

    /**
     * Vérifie la collision avec le plafond
     * 
     * @return true si collision avec le plafond détectée, sinon false
     */
    public boolean checkCollisionWithWallVerti() {
        return this.posY - this.radius * 2 <= 55;
    }

    /**
     * Vérifie si la balle est tombée au sol (sous la plateforme)
     * 
     * @param plateforme la plateforme du jeu
     * @return true si la balle est sous la plateforme, sinon false
     */
    public boolean checkCollisionWithGround(Plateforme plateforme) {
        return this.posY > plateforme.getPosY();
    }

    // Méthode pour inverser la direction horizontale de la balle
    public void reboundHorizontal() {
        this.vx = -vx;
    }

    public void reboundMilieu() {
        this.vx = 0;
    }

    public void reboundHorizontalGauche() {
        this.vx = -Math.abs(vx);
    }

    public void reboundHorizontalDroite() {
        this.vx = Math.abs(vx);
    }

    public void reboundVertical() {
        this.vy = -vy;
    }

    /**
     * Met à jour la position de la balle en fonction de sa vitesse
     * 
     * @param plateforme la plateforme à laquelle la balle est liée (si elle est
     *                   bloquée)
     */
    public void updatePosition(Plateforme plateforme) {
        if (!isStuck) {
            this.posX += vx;
            this.posY += vy;
        } else {
            this.posX = plateforme.getPosX() + (plateforme.getWidth() / 2);
            this.posY = plateforme.getPosY() - this.radius - 2;
        }
    }

    public static void release() {
        isStuck = false;
    }

    public static void setIsStuck(boolean estBloque) {
        isStuck = estBloque;
    }

    public static void startingBall(boolean start) {
        if (start)
            release();
    }

    /**
     * Lance ou bloque la balle selon le paramètre isMoving.
     * 
     * @param isMoving - true pour lancer la balle, false pour la maintenir bloquée.
     */
    public static void launch(boolean isMoving) {
        if (isMoving) {
            release(); // Libère la balle pour qu'elle commence à se déplacer
        } else {
            setIsStuck(true); // Bloque la balle sur la plateforme
        }
    }

    /**
     * Réinitialise la position de la balle au-dessus de la plateforme
     * 
     * @param plateforme la plateforme pour positionner la balle
     */
    public void resetPosition(Plateforme plateforme) {
        this.posX = plateforme.getPosX() + (plateforme.getWidth() / 2);
        this.posY = plateforme.getPosY() - this.radius - 2;
        this.vx = Math.abs(vx);
        this.vy = Math.abs(vy);
    }

    /**
     * Dessine la balle sur le contexte graphique
     * 
     * @param gc le contexte graphique pour dessiner la balle
     */
    public void draw(GraphicsContext gc) {
        gc.fillOval(posX, posY, radius, radius);
    }

    // Méthodes pour arrêter et reprendre la balle
    public void pause() {
        this.vy = 0;
        this.vx = 0;
    }

    public void resume() {
        this.vy = this.speed;
        this.vx = this.speed;
    }

}
