package org.openjfx.Sprites;

import java.util.ArrayList;

import org.openjfx.Main.BreakOut;
import org.openjfx.Phase2.BFPhase2;
import org.openjfx.Sprites.Sprite;

import javafx.scene.canvas.GraphicsContext;

public class Enemy extends Sprite {
    private int speed;
    private boolean isStopped = false;
    private long stopTime = 0;

    private static ArrayList<Enemy> allEnemies = new ArrayList<Enemy>();
    private static ArrayList<Projectile> allEnemiesProjectiles = new ArrayList<Projectile>();

    // Constructeur
    public Enemy(int x, int y, int width, int height, String image, int speed){
        super(x, y, width, height, image);
        this.speed = speed;
    }

    // ! GETTER ET SETTER
    /**
     * Méthode qui renvoie la liste des ennemis.
     * 
     * @return la liste des ennemis
     */
    public static ArrayList<Enemy> getAllEnemies() {
        return allEnemies;
    }

    /**
     * Méthode qui renvoie la vitesse.
     * 
     * @return l'entier qui représente la vitesse
     */
    public int getSpeed() {
        return speed;
    }
    
    /**
     * Méthode qui renvoie la liste des projectiles des ennemis.
     * 
     * @return la liste des projectiles des ennemis
     */
    public static ArrayList<Projectile> getAllEnemiesProjectiles() {
        return allEnemiesProjectiles;
    }

    /**
     * Méthode qui renvoie le booléen isStopped.
     * 
     * @return le booléen qui dit si les ennemis sont stoppés
     */
    public boolean isStopped() {
        return isStopped;
    }

    /**
     * Méthode qui change la valeur de isStopped.
     * 
     * @param isStopped nouvelle valeur de isStopped
     */
    public void setStopped(boolean isStopped) {
        this.isStopped = isStopped;
    }

    /**
     * Méthode qui renvoie stopTime.
     * 
     * @return le numéro de loop dans lequel l'ennemi est arrêté
     */
    public long getStopTime() {
        return stopTime;
    }

    // * Méthodes de mouvements
    /**
     * Déplace l'ennemi vers le bas en fonction de sa vitesse.
     */
    public void moveDown(){
        this.setPosY(getPosY() + speed);
    }

    /**
     * Déplace l'ennemi vers la droite en fonction de sa vitesse.
     */
    public void moveRight(){
        this.setPosX(getPosX() + speed*50);
    }

    /**
     * Déplace l'ennemi vers la gauche en fonction de sa vitesse.
     */
    public void moveLeft(){
        this.setPosX(getPosX() - speed*50);
    }

    /**
     * Stoppe l'ennemi.
     * 
     * @param currentTime le loop dans lequel on stoppe l'ennemi
     */
    public void stop(long currentTime){
        this.isStopped = true;
        this.setPosY(getPosY());
        this.stopTime = currentTime;
    }

    /**
     * Méthode de déplacement qui après que l'ennemi est stoppé, on le déplace 
     * vers la gauche ou vers la droite en fonction de sa position dans le jeu
     * 
     * @param gc Le contexte graphique utilisé pour dessiner.
     * @param currentTime le numéro de loop
     */
    public void moveEnemiesOutOfScreen(GraphicsContext gc, long currentTime){
        if(isStopped && currentTime % (stopTime + 300) == 0){
            if (posX < BreakOut.getScreenWidth()/2 && posX > 0) {
                this.moveLeft();
            } else if (posX > BreakOut.getScreenWidth()/2 && posX < BreakOut.getScreenWidth()) {
                this.moveRight();
            }
        }
    }

    /**
     * Méthode qui supprime le sprite de allProjectile.
     */
    /*public void kill(){
        .remove(this);
    }*/

    /**
     * Méthode qui sert à savoir si l'ennemi est sorti de l'écran.
     */
    public boolean isOutOfScreen(){
        return this.posX < 0 || this.posX > BreakOut.getScreenWidth() || this.posY < 0
                || this.posY > BreakOut.getScreenHeight();
    }

    /**
     * Méthode de collision du projectile avec l'ennemi
     */
    public void collisionEnemy(){
        for (Enemy enemy : allEnemies) {
            if (this.hitbox.isCollide(enemy)){
                enemy.kill();
            }
        }
    }

    // * Update
    /**
     * Méthode de mise à jour des ennemis.
     * 
     * @param gc Le contexte graphique utilisé pour dessiner.
     * @param currentTime Le loop dans lequel on met à jour les ennemis.
     */
    public static void updateEnemies(GraphicsContext gc, long currentTime){ // currentTime = loop
        // Mettre à jour les ennemis
        for (Enemy enemy : allEnemies) {
            if(enemy.isStopped){
                if((currentTime - enemy.stopTime) % 200 == 0){
                    enemy.isStopped = false;
                    enemy.moveEnemiesOutOfScreen(gc, currentTime);
                }
            }else{
                enemy.moveDown(); // Déplacer les ennemis
            }
            if(enemy.collided){
                
            }

            enemy.draw(gc);
            if(enemy.isOutOfScreen()){
                enemy.kill();
            }
        }
    }
}