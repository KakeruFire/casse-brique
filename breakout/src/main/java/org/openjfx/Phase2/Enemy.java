package org.openjfx.Phase2;

import java.util.ArrayList;

import org.openjfx.Main.BreakOut;
import org.openjfx.Sprites.Sprite;

import javafx.scene.canvas.GraphicsContext;

public class Enemy extends Sprite {
    private int speed;
    private boolean isStopped = false;
    private long stopTime = 0;

    private static ArrayList<Enemy> allEnemies = new ArrayList<Enemy>();

    // Constructeur
    public Enemy(int x, int y, int width, int height, String image, int speed){
        super(x, y, width, height, image);
        this.speed = speed;
    }

    // ! GETTER ET SETTER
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

    /**
     * Méthode qui renvoie le booléen isStopped.
     * 
     * @return le booléen qui dit si les ennemis sont stoppés.
     */
    public boolean isStopped() {
        return isStopped;
    }

    /**
     * Méthode qui change la valeur de isStopped.
     * 
     * @param isStopped nouvelle valeur de isStopped.
     */
    public void setStopped(boolean isStopped) {
        this.isStopped = isStopped;
    }

    /**
     * Méthode qui renvoie stopTime.
     * 
     * @return le numéro de loop dans lequel l'ennemi est arrêté.
     */
    public long getStopTime() {
        return stopTime;
    }

    // * Méthode de mouvement
    /**
     * Déplace l'ennemi vers le bas en fonction de sa vitesse.
     */
    public void moveDown(){
        this.setPosY(getPosY() + speed);
    }

    /**
     * Méthode qui sert à savoir si l'ennemi est sorti de l'écran.
     */
    public boolean isOutOfScreen(){
        return this.posX < 0 || this.posX > BreakOut.getScreenWidth()
                || this.posY > BreakOut.getScreenHeight();
    }

    // * Update
    /**
     * Méthode de mise à jour des ennemis.
     * 
     * @param gc Le contexte graphique utilisé pour dessiner.
     */
    public static void updateEnemies(GraphicsContext gc){
        // Mettre à jour les ennemis
        for (Enemy enemy : allEnemies) {
            enemy.moveDown(); // Déplacer les ennemis
            enemy.draw(gc);
            if(enemy.isOutOfScreen()){
                enemy.kill();
            }
        }
    }
}