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
    public static ArrayList<Enemy> getAllEnemies() {
        return allEnemies;
    }

    public int getSpeed() {
        return speed;
    }
    
    public static ArrayList<Projectile> getAllEnemiesProjectiles() {
        return allEnemiesProjectiles;
    }

    public boolean isStopped() {
        return isStopped;
    }

    public void setStopped(boolean isStopped) {
        this.isStopped = isStopped;
    }

    public long getStopTime() {
        return stopTime;
    }

    // * Méthodes de mouvements
    public void moveDown(){
        this.setPosY(getPosY() + speed);
    }

    public void moveRight(){
        this.setPosX(getPosX() + speed*50);
    }

    public void moveLeft(){
        this.setPosX(getPosX() - speed*50);
    }

    public void stop(long currentTime){
        this.isStopped = true;
        this.setPosY(getPosY());
        this.stopTime = currentTime;
    }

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
     * Méthode qui supprime le sprite de allProjectile
     */
    /*public void kill(){
        .remove(this);
    }*/

    public boolean isOutOfScreen(){
        return this.posX < 0 || this.posX > BreakOut.getScreenWidth() || this.posY < 0
                || this.posY > BreakOut.getScreenHeight();
    }

    public void collisionEnemy(){
        for (Enemy enemy : allEnemies) {
            if (this.hitbox.isCollide(enemy)){
                enemy.kill();
            }
        }
    }

    // * Update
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
}*/