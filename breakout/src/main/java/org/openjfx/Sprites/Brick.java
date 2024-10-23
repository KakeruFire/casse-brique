package org.openjfx.Sprites;

import org.openjfx.Level;

import javafx.scene.canvas.GraphicsContext;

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
     * <li><strong>brickInit(int i)</strong> : rempli le tableau de brique allBrick selon l'index du niveau souhaité i</li>
     * <li><strong>display(GraphicsContext gc)</strong> : affiche toutes les briques du tableau de brique allBrick</li>
     * <li><strong>boolean isDead()</strong> : informe si  la brique est 'morte' (détruite -> résistance à 0)</li>
     * <li><strong>dicrease()</strong> : diminue la résistance de la brique</li>
     * <li><strong>morph()</strong> : change l'apparence de la brique selon son niveau de résistance</li>
     * </ul>
     * 
     * @author Elias Dai
     * @version 2.2
*/

public class Brick extends Sprite {

    // Constante
    private static final int brickWidth = 80;//Longueur d'une brique
    private static final int brickHeight = 20;//Hauteur d'une brique
    private static final int gap = 5;//Espace qu'il y a entre les briques
    private static final String[] brickImage = { "brick1.png", "brick2.png", "brick3.png" };//Images des briques classiques

    private static Brick[][] allBrick = new Brick[Level.getBrickRows()][Level.getBrickCols()]; // Tableau contenant les
                                                                                               // briques

    // Attribut d'instance
    private int resistance;
    //Rendre la brique invicible pendant une fraction de seconde pour éviter un soucis de collision:
    private boolean invincible;//Si la brique est invincible ou non
    private long loopStart = -1; //tour de boucle quand la balle est devenu invincible
    private long loopStop = -2; //tour de boucle quand la balle doit redevenir vincible


    /**
     * Constructeur de la classe Brick.
     * Initialise tous les attributs d'instance de Brick et de Sprite.
     */
    public Brick(int posX, int posY, int resistance, String imageName) {
        super(posX, posY, brickWidth, brickHeight, imageName);
        this.resistance = resistance;
        if (resistance == -1)
            this.invincible = true;
    }

    public static int getGap() {
        return gap;
    }

    //Invincibilité
    public long getLoopStart(){
        return this.loopStart;
    }
    public void setLoopStart(long loop){
        this.loopStart = loop;
        this.setInvincible(true);
    }
    public long getLoopStop(){
        return this.loopStop;
    }
    public void setLoopStop(long loop){
        this.loopStop = loop + 25;
    }
    public boolean isInvincible(){
        return this.invincible;
    }
    public void setInvincible(boolean b){
        this.invincible = b;
    }


    public static Brick[][] getAllBrick() {
        return allBrick;
    }

    public static int getBrickHeight() {
        return brickHeight;
    }

    public static int getBrickWidth() {
        return brickWidth;
    }

    public int getResistance() {
        return resistance;
    }

    public static void setAllBrick(Brick[][] allBrick) {
        Brick.allBrick = allBrick;
    }

    /**
     * Fonction qui rempli le tableau de briques allBrick selon l'index du niveau souhaité
     * @param i l'index du niveau compris entre 0 et le nombre total de niveau existant - 1
     */
    public static void brickInit(int i) {
        Level.generate( 0);
    }

    /**
     * affiche toutes les briques du tableau de brique allBrick
     * @param gc de type GraphicsContext qui permet de savoir sur quel GraphicsContext affiché les briques
     */
    public static void display(GraphicsContext gc) {

        for (int i = 0; i < Level.getBrickRows(); i++) {
            for (int j = 0; j < Level.getBrickCols(); j++) {

                if (allBrick[i][j] != null && !allBrick[i][j].isDead()) {
                    allBrick[i][j].draw(gc);// Affichage de l'image de la brique
                }
            }
        }
    }
    /**
     * informe si  la brique est 'morte' (détruite -> résistance à 0)
     * @return true si la brique est détruite et false sinon
     */
    public boolean isDead() {
        return this.resistance == 0;
    }
    /**
     * diminue la résistance de la brique
     */
    public void dicrease() {
        this.resistance--;
        if (this.resistance < 0)
            resistance = 0;
    }
    /**
     * change l'apparence de la brique selon son niveau de résistance
     */
    public void morph() {
        this.setImage(brickImage[this.resistance - 1]);
    }
    //Methode qui rend la balle vincible et renitialise loopStart et loopStop
    public void resetInvincible(){
        loopStart = -1;
        loopStop = -2;
        invincible = false;
    }
    public void STIncrement(){
        this.loopStart++;
    }
    public void isMoment(){
        if(this.loopStart == this.loopStop){
            this.resetInvincible();
        }
    }

}
