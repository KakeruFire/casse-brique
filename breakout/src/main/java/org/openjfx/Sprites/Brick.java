package org.openjfx.Sprites;
import java.awt.Image;

import javafx.scene.paint.Color;

import org.openjfx.Sprites.Sprite;

import org.openjfx.Level;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.StackPane;

 /**
     * La classe Brick est hérité de sprite et représente les briques ou une brique.
     * 
     * Les différents types de briques:
     * <ul>
     * <li><strong>Brique de n niveau de résistance</strong></li>
     * <li><strong>Brique incassable</strong> ayant une résistance négative pour les dinstinguer des autres</li>
     * </ul>
     * <h4>Voici les principales méthodes de la classe: </h4>
     * <ul>
     * <li><strong>brickInit(byte i)</strong> : rempli le tableau de brique allBrick selon l'index du niveau souhaité i</li>
     * <li><strong>display(GraphicsContext gc)</strong> : affiche toutes les briques du tableau de brique allBrick</li>
     * <li><strong>boolean isDead()</strong> : informe si  la brique est 'morte' (détruite -> résistance à 0)</li>
     * <li><strong>dicrease()</strong> : diminue la résistance de la brique</li>
     * <li><strong>morph()</strong> : change l'apparence de la brique selon son niveau de résistance</li>
     * </ul>
     * 
     * @author Elias Dai
     * @version 2.2
*/

public class Brick extends Sprite{
   
    //Constante
    private static final byte brickWidth = 80; //Longueur d'une brique
    private static final byte brickHeight = 20; //Hauteur d'une brique
    private static final byte gap = 5; //Espace qu'il y a entre les briques
    private static final String[] brickImage = {"brick1.png", "brick2.png", "brick3.png"}; //tableau des noms des images des briques qui sont dans le fichier Images

    private static Brick[][] allBrick = new Brick[Level.getBrickRows()][Level.getBrickCols()]; //Tableau contenant les briques
    
    //Attribut d'instance
    private byte resistance;
    private boolean invincible; //Si la brique est invincible ou non

    /**
     * Constructeur de la classe Brick.
     * Initialise tous les attributs d'instance de Brick et de Sprite.
     */
    public Brick(short posX, short posY, byte resistance, String imageName){
        super(posX, posY, brickWidth, brickHeight, imageName);
        this.resistance = resistance;
        if(resistance == -1) this.invincible = true;
    }
    public static byte getGap(){
        return gap;
    }
    public boolean isInvincible(){
        return this.invincible;
    }

    public static Brick[][] getAllBrick() {
        return allBrick;
    }
    
    public static byte getBrickHeight() {
        return brickHeight;
    }
    public static byte getBrickWidth() {
        return brickWidth;
    }

    public byte getResistance() {
        return resistance;
    }

    public static void setAllBrick(Brick[][] allBrick) {
        Brick.allBrick = allBrick;
    }

    /**
     * Fonction qui rempli le tableau de briques allBrick selon l'index du niveau souhaité
     * @param i l'index du niveau compris entre 0 et le nombre total de niveau existant - 1
     */
    public static void brickInit(byte i){
        Level.generate((byte) 0);
    }
    /**
     * affiche toutes les briques du tableau de brique allBrick
     * @param gc de type GraphicsContext qui permet de savoir sur quel GraphicsContext affiché les briques
     */
    public static void display(GraphicsContext gc){

        for (byte i = 0; i < Level.getBrickRows(); i++) {
                for (byte j = 0; j < Level.getBrickCols(); j++) {
                    
                    if (allBrick[i][j] != null && !allBrick[i][j].isDead()) {
                        allBrick[i][j].draw(gc);//Affichage de l'image de la brique
                    }
                }
            }
    }
    /**
     * informe si  la brique est 'morte' (détruite -> résistance à 0)
     * @return true si la brique est détruite et false sinon
     */
    public boolean isDead(){
        return this.resistance == 0;
    }
    /**
     * diminue la résistance de la brique
     */
    public void dicrease(){
        this.resistance--;
        if(this.resistance < 0) resistance = 0;
    }
    /**
     * change l'apparence de la brique selon son niveau de résistance
     */
    public void morph(){
        this.setImage(brickImage[this.resistance - 1]);
    }
}
