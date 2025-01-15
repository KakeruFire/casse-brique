package org.openjfx.bossfight;

import java.util.ArrayList;

import org.openjfx.Sprites.Sprite;
import org.openjfx.gameHandler.BreakOut;

import javafx.scene.canvas.GraphicsContext;

/**
 * La classe Enemy représente les ennemis dans le jeu.
 * Chaque ennemi est une entité graphique qui peut se déplacer et interagir
 * avec d'autres éléments du jeu.
 * 
 * <p>
 * Les ennemis peuvent être gérés en tant que groupe à l'aide de la liste
 * statique allEnemies.
 * </p>
 * 
 * @author Catherine Lin
 * @version 1.0
 */
public class Enemy extends Sprite {
    private int speed;

    private static ArrayList<Enemy> allEnemies = new ArrayList<Enemy>();

    /**
     * Constructeur de la classe Enemy.
     * Initialise un ennemi avec des coordonnées, des dimensions, une image et une
     * vitesse donnée.
     * 
     * @param x      La position initiale en X de l'ennemi.
     * @param y      La position initiale en Y de l'ennemi.
     * @param width  La largeur de l'ennemi.
     * @param height La hauteur de l'ennemi.
     * @param image  Le chemin de l'image de l'ennemi.
     * @param speed  La vitesse de déplacement de l'ennemi.
     */
    public Enemy(int x, int y, int width, int height, String image, int speed) {
        super(x, y, width, height, image);
        this.speed = speed;
    }

    // * GETTER ET SETTER
    /**
     * Méthode qui renvoie la liste des ennemis.
     * 
     * @return la liste des ennemis.
     */
    public static ArrayList<Enemy> getAllEnemies() {
        return allEnemies;
    }

    /**
     * Méthode qui renvoie la vitesse.
     * 
     * @return l'entier qui représente la vitesse.
     */
    public int getSpeed() {
        return speed;
    }

    // * Méthode de mouvement
    /**
     * Déplace l'ennemi vers le bas en fonction de sa vitesse.
     */
    public void moveDown() {
        this.setPosY(getPosY() + speed);
    }

    /**
     * Méthode qui sert à savoir si l'ennemi est sorti de l'écran.
     */
    public boolean isOutOfScreen() {
        return this.posX < 0 || this.posX > BreakOut.getScreenWidth()
                || this.posY > BreakOut.getScreenHeight();
    }

    // * Update
    /**
     * Méthode de mise à jour des ennemis.
     * 
     * @param gc Le contexte graphique utilisé pour dessiner.
     */
    public static void updateEnemies(GraphicsContext gc) {
        // Mettre à jour les ennemis
        for (Enemy enemy : allEnemies) {
            enemy.draw(gc);
            if (!BreakOut.getIsPaused()) {
                enemy.moveDown(); // Déplacer les ennemis
                if (enemy.isOutOfScreen()) {
                    enemy.kill();
                }
            }
        }
    }
}