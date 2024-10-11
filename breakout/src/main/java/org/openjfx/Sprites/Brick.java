package org.openjfx.Sprites;
import java.awt.Image;

import javafx.scene.paint.Color;

import org.openjfx.Sprites.Sprite;

import org.openjfx.Level;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.StackPane;

public class Brick extends Sprite{
    
    //Constante
    private static final double brickWidth = 80; //80
    private static final double brickHeight = 20; //20
    private static final int gap = 5; //Espace qu'il y a entre les briques
    private static final String[] brickImage = {"brick1.png", "brick2.png", "brick3.png"};

    private static Brick[][] allBrick = new Brick[Level.getBrickRows()][Level.getBrickCols()]; //Tableau contenant les briques
    //Attribut d'instance
    private int resistance;

    public Brick(int posX, int posY, int resistance, String imageName){
        super(posX, posY, brickWidth, brickHeight, imageName);
        this.resistance = resistance;
    }
    public static int getGap(){
        return gap;
    }

    public static Brick[][] getAllBrick() {
        return allBrick;
    }
    
    public static double getBrickHeight() {
        return brickHeight;
    }
    public static double getBrickWidth() {
        return brickWidth;
    }

    public int getResistance() {
        return resistance;
    }

    public static void setAllBrick(Brick[][] allBrick) {
        Brick.allBrick = allBrick;
    }

    //Fonction qui rempli le tableau de briques
    public static void brickInit(int i){
        Level.generate(0);
    }
    //Fonction qui affiche les briques
    public static void display(GraphicsContext gc){

        for (int i = 0; i < Level.getBrickRows(); i++) {
                for (int j = 0; j < Level.getBrickCols(); j++) {
                    
                    if (allBrick[i][j] != null && !allBrick[i][j].isDead()) {
                        
                        //Positionnement des briques
                        double brickX = (j * (brickWidth + gap)) + 5;
                        double brickY = (i * (brickHeight+ gap)) + brickHeight;
                        
                        gc.drawImage(allBrick[i][j].image, brickX, brickY, brickWidth, brickHeight); //Affichage de l'image de la brique
                    }
                }
            }
    }

    public boolean isDead(){
        return this.resistance == 0;
    }

    public void dicrease(){
        this.resistance--;
        if(this.resistance < 0) resistance = 0;
    }
    
    public void morph(){
        this.setImage(brickImage[this.resistance - 1]);
    }
}
