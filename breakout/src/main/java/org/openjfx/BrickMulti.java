package org.openjfx;

import java.nio.file.Files;
import java.nio.file.Paths;

import org.openjfx.Sprites.Brick;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

/**
 * La classe BrickMulti est hérité de Brick et représente les briques ou une
 * brique.
 * 
 * Les différents types de briques:
 * <ul>
 * <li><strong>Brique de n niveau de résistance</strong></li>
 * <li><strong>Brique incassable</strong> ayant une résistance négative pour les
 * dinstinguer des autres</li>
 * </ul>
 * <h4>Voici les principales méthodes de la classe:</h4>
 * <ul>
 * <li><strong>brickInit(int i)</strong> : rempli le tableau de brique b
 * selon l'index du niveau souhaité i</li>
 * <li><strong>display(GraphicsContext gc)</strong> : affiche toutes les briques
 * du tableau de brique b</li>
 * <li><strong>boolean isDead()</strong> : informe si la brique est 'morte'
 * (détruite -> résistance à 0)</li>
 * <li><strong>dicrease()</strong> : diminue la résistance de la brique</li>
 * <li><strong>morph()</strong> : change l'apparence de la brique selon son
 * niveau de résistance</li>
 * </ul>
 * <h5>Méthode qui empêche une brique de se faire anhiler en un coup si c'est le
 * cas</h5>
 * <ul>
 * <li><strong>setLoopStart(long loop)</strong> : Methode qui fait que loopStart
 * a la valeur du tour de boucle actuel et fait en sorte aussi que la brique
 * devient invincible</li>
 * <li><strong>setLoopStop(long loop)</strong> : Methode qui fait que loopStop
 * devient le tour de boucle ou la brique doit redevenir vincible</li>
 * <li><strong>resetInvincible()</strong> : Methode qui rend la brique vincible
 * en renitialisant invincible, loopStart et loopStop par leur valeur par
 * défaut</li>
 * <li><strong>isMoment()</strong> : Methode qui calcul le moment ou la brique
 * doit redevenir vincible. Et si ce moment est venu alors la brique redevenient
 * vincible</li>
 * </ul>
 * 
 * @author Mohamed Khatiri
 * @version 2.5
 */
public class BrickMulti extends Brick {

    private int BrickId;
    private static final int brickWidth = 25;// Longueur d'une brique. 20 de base
    private static final int brickHeight = 80;// Hauteur d'une brique. 80 de base
    private static final int gap = 2;// Espace qu'il y a entre les briques
    private String[] brickImage = new String[3];// Images des briques classiques

    private static BrickMulti[][] Bricks1 = new BrickMulti[LevelsMulti.getBrickRows()][LevelsMulti.getBrickCols()]; // Tableau
                                                                                                                    // contenant
                                                                                                                    // les
                                                                                                                    // briques
                                                                                                                    // du
                                                                                                                    // joueur
                                                                                                                    // 1

    private static BrickMulti[][] Bricks2 = new BrickMulti[LevelsMulti.getBrickRows()][LevelsMulti.getBrickCols()]; // Tableau
                                                                                                                    // contenant
                                                                                                                    // les
                                                                                                                    // briques
                                                                                                                    // du
                                                                                                                    // joueur
                                                                                                                    // 2

    // // Hitboxs de la Brique
    // // réglages des dimensions
    // private int lRWidth = this.width / 8;
    // private int lRHeight = this.height / 6;

    // private Hitbox up = new Hitbox(this.posX, this.posY, this.width, this.height
    // / 2);
    // private Hitbox down = new Hitbox(this.posX, this.posY + this.height / 2,
    // this.width, this.height / 2);

    // private Hitbox left = new Hitbox(this.posX, this.posY + this.lRHeight,
    // this.lRWidth,
    // this.height - 2 * this.lRHeight);
    // private Hitbox right = new Hitbox(this.posX + 7 * this.lRWidth, this.posY +
    // this.lRHeight, this.lRWidth,
    // this.height - 2 * this.lRHeight);

    /**
     * Constructeur de la classe Brick.
     * Initialise tous les attributs d'instance de Brick et de Sprite.
     * 
     * @param posX       un entier qui est la position en x de la brique
     * @param posY       un entier qui est la position en x de la brique
     * @param resistance un entier qui est la resistance de la brique
     * @param imageName  un String qui est le nom de l'image de la brique
     */
    public BrickMulti(int posX, int posY, int resistance, String imageName) {
        super(posX, posY, resistance, imageName);
        this.resistance = resistance;
        this.width = brickWidth;
        this.height = brickHeight;
        System.out.println(imageName);
    }

    /**
     * Méthode qui permet d'obtenir gap qui est l'espace entre les briques
     * 
     * @return gap un entier
     */
    public static int getGap() {
        return gap;
    }

    /**
     * Méthode qui permet d'obtenir le champ Bricks1
     * 
     * @return Bricks1 qui est un double tableau de Brick qui sont les briques du
     *         niveau
     */
    public static BrickMulti[][] getBricks1() {
        return Bricks1;
    }

    /**
     * Méthode qui permet d'obtenir le champ Bricks2
     * 
     * @return Bricks2 qui est un double tableau de Brick qui sont les briques du
     *         niveau
     */
    public static BrickMulti[][] getBricks2() {
        return Bricks2;
    }

    /**
     * Méthode qui permet d'obtenir le champ brickHeight
     * 
     * @return brickHeight un entier qui est la hauteur des briques
     */
    public static int getBrickHeight() {
        return brickHeight;
    }

    /**
     * Méthode qui permet d'obtenir le champ brickWidth
     * 
     * @return brickWidth un entier qui est la largeur des briques
     */
    public static int getBrickWidth() {
        return brickWidth;
    }

    /**
     * Méthode qui permet de modifier le champ Bricks1
     * 
     * @param Bricks1 un double tableau de Brick
     */
    public static void setBricks1(BrickMulti[][] Bricks1) {
        BrickMulti.Bricks1 = Bricks1;
    }

    /**
     * Méthode qui permet de modifier le champ Bricks2
     * 
     * @param Bricks2 un double tableau de Brick
     */
    public static void setBricks2(BrickMulti[][] Bricks2) {
        BrickMulti.Bricks2 = Bricks2;
    }

    /**
     * Fonction qui rempli le tableau de briques b selon l'index du niveau
     * souhaité
     * 
     * @param i un entier étant l'index du niveau compris entre 0 et le nombre total
     *          de niveau existant - 1
     */
    public static void brickInit(int i) {
        Levels.generate(i);
    }

    /*
     * affiche toutes les briques du tableau de brique b
     * 
     * @param gc de type GraphicsContext qui permet de savoir sur quel
     * GraphicsContext affiché les briques
     */
    public static void display(GraphicsContext gc) {
        for (int i = 0; i < LevelsMulti.getBrickRows(); i++) {
            for (int j = 0; j < LevelsMulti.getBrickCols(); j++) {
                if (Bricks1[i][j] != null && !Bricks1[i][j].isDead()) {
                    Bricks1[i][j].draw(gc);
                    Bricks1[i][j].drawHitbox(gc);
                }
                if (Bricks2[i][j] != null && !Bricks2[i][j].isDead()) {
                    Bricks2[i][j].draw(gc);
                    Bricks2[i][j].drawHitbox(gc);
                }
            }
        }

    }

    /**
     * Méthode qui incrémente le champ loopStart
     */
    private void STIncrement() {
        this.loopStart++;
    }

}
