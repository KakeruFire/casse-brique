package org.openjfx.Sprites;

import java.util.ArrayList;

import org.openjfx.Main.BreakOut;
import org.openjfx.Phase2.BFPhase2;
import org.openjfx.Sprites.Sprite;

import javafx.scene.canvas.GraphicsContext;

public class Enemy extends Sprite {
    private int speed;
    private static ArrayList<Enemy> allEnemies = new ArrayList<Enemy>();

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

    // * Méthodes de mouvements
    public void moveDown(){
        this.setPosY(getPosY() + speed);
    }

    public void moveRight(){
        this.setPosX(getPosX() + speed);
    }

    public void moveLeft(){
        this.setPosX(getPosX() - speed);
    }

    // * 
    public boolean isOutOfScreen(){
        return this.posX < 0 || this.posX > BreakOut.getScreenWidth() || this.posY < 0
                || this.posY > BreakOut.getScreenHeight();
    }


    public static void updateEnemies(GraphicsContext gc, long currentTime){ // currentTime = loop
        // Mettre à jour les ennemis
        for (Enemy enemy : BFPhase2.getEnemies()) {
            enemy.draw(gc);
            enemy.moveDown(); // Déplacer les ennemis
            if(enemy.isOutOfScreen()){
                enemy.kill();
            }
        }
    }

    public void moveEnemiesOutOfScreen(GraphicsContext gc, long currentTime){
        if (posX < BreakOut.getScreenWidth()/2 && posX > 0) {
            this.moveLeft();
        } else if (posX > BreakOut.getScreenWidth()/2 && posX < BreakOut.getScreenWidth()) {
            this.moveRight();
        }
    }
}