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

    public void moveDown(){
        this.setPosY(getPosY() + speed);
    }

    public boolean isOutOfScreen(){
        return this.posX < 0 || this.posX > BreakOut.getScreenWidth() || this.posY < 0
                || this.posX > BreakOut.getScreenHeight();
    }

    public static void drawEnemies(GraphicsContext gc) {
        // Efface l'écran
        gc.clearRect(0, 0, BreakOut.getScreenWidth(), BreakOut.getScreenHeight());
        // Dessiner les ennemis
        for (Enemy enemy : BFPhase2.getEnemies()) {
            enemy.draw(gc);
        }
    }

    public static void updateEnemies(GraphicsContext gc, long currentTime, ArrayList<Enemy> e){ // currentTime = loop
        // Mettre à jour les ennemis
        for (Enemy enemy : BFPhase2.getEnemies()) {
            enemy.moveDown(); // Déplacer les ennemis
            if(enemy.isOutOfScreen()){
                enemy.kill();
            }
        }
        // Dessiner tous les éléments
        Enemy.drawEnemies(gc);
    }


}