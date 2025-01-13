package org.openjfx.Multiplayer;

import org.openjfx.Levels;
import org.openjfx.Sprites.Brick;
import org.openjfx.Sprites.Hitbox;

import javafx.scene.canvas.GraphicsContext;

/**
 * La classe {@code BrickMulti} hérite de {@code Brick} et représente une brique
 * ou un ensemble
 * de briques utilisées dans un jeu de casse-briques multijoueur.
 * <p>
 * Cette classe gère deux grilles de briques, une pour chaque joueur, et fournit
 * des
 * fonctionnalités pour afficher, initialiser et gérer l'état des briques.
 * </p>
 * <h2>Types de briques gérés :</h2>
 * <ul>
 * <li><strong>Briques avec résistance positive :</strong> Ces briques peuvent
 * être détruites lorsque leur
 * résistance atteint zéro.</li>
 * <li><strong>Briques incassables :</strong> Ces briques ont une résistance
 * négative
 * pour les différencier des briques classiques.</li>
 * </ul>
 * 
 * <h2>Fonctionnalités principales :</h2>
 * <ul>
 * <li>Initialisation des grilles de briques pour chaque joueur.</li>
 * <li>Affichage des briques sur une interface graphique.</li>
 * <li>Gestion de la résistance et des états des briques.</li>
 * <li>Fonctionnalités liées à l'invincibilité temporaire des briques.</li>
 * </ul>
 * 
 * @author Mohamed Khatiri
 * @version 2.5
 */
public class BrickMulti extends Brick {

    /**
     * Identifiant unique de la brique.
     */
    private boolean brickJ1;

    /**
     * Largeur standard d'une brique.
     */
    private static final int brickWidth = 25;

    /**
     * Hauteur standard d'une brique.
     */
    private static final int brickHeight = 80;

    /**
     * Espace entre les briques dans la grille.
     */
    private static final int gap = 2;

    /**
     * Tableau 2D contenant les briques du joueur 1.
     */
    private static BrickMulti[][] Bricks = new BrickMulti[LevelsMulti.getBrickRows()][LevelsMulti.getBrickCols()
            * 2];

    /**
     * Constructeur de la classe {@code BrickMulti}.
     * <p>
     * Initialise une instance de brique avec une position, une résistance, et un
     * nom d'image.
     * </p>
     *
     * @param posX       position en X de la brique.
     * @param posY       position en Y de la brique.
     * @param resistance résistance initiale de la brique.
     * @param imageName  chemin ou nom de l'image associée à la brique.
     */
    public BrickMulti(int posX, int posY, int resistance, String imageName, boolean brickJ1) {
        super(posX, posY, resistance, imageName);
        this.resistance = resistance;
        this.width = brickWidth;
        this.height = brickHeight;
        this.hitbox = new Hitbox(posX, posY, brickWidth, brickHeight);
        this.brickJ1 = brickJ1;
        this.initHitboxes();
    }

    /**
     * Obtient l'espace entre les briques.
     * 
     * @return la valeur de l'attribut {@code gap}.
     */
    public static int getGap() {
        return gap;
    }

    /**
     * Obtient le tableau de briques du joueur 1.
     * 
     * @return le tableau 2D {@code Bricks}.
     */
    public static BrickMulti[][] getBricks() {
        return Bricks;
    }

    /**
     * Obtient la hauteur des briques.
     * 
     * @return la valeur de {@code brickHeight}.
     */
    public static int getBrickHeight() {
        return brickHeight;
    }

    /**
     * Obtient la largeur des briques.
     * 
     * @return la valeur de {@code brickWidth}.
     */
    public static int getBrickWidth() {
        return brickWidth;
    }

    /**
     * Obtient la largeur des briques.
     * 
     * @return la valeur de {@code brickWidth}.
     */
    public boolean getBrickJ1() {
        return brickJ1;
    }

    /**
     * Modifie le tableau de briques du joueur 1.
     * 
     * @param Bricks le nouveau tableau 2D de briques pour le joueur 1.
     */
    public static void setBricks(BrickMulti[][] Bricks) {
        BrickMulti.Bricks = Bricks;
    }

    /**
     * Initialise les grilles de briques pour un niveau donné.
     * 
     * @param i l'index du niveau à générer.
     */
    public static void brickInit(int i) {
        Levels.generate(i);
    }

    /**
     * Affiche toutes les briques des deux joueurs sur une interface graphique.
     * 
     * @param gc le {@code GraphicsContext} utilisé pour dessiner les briques.
     */
    public static void display(GraphicsContext gc) {
        for (int i = 0; i < LevelsMulti.getBrickRows(); i++) {
            for (int j = 0; j < LevelsMulti.getBrickCols() * 2; j++) {
                if (BrickMulti.isAlive(i, j)) {
                    Bricks[i][j].draw(gc);
                }
            }
        }
    }

<<<<<<< HEAD
    private static boolean isAlive(int i, int j) {
        return Bricks[i][j] != null && !Bricks[i][j].isDead();
    }

    /**
     * Retourne le nombre de briques restantes pour le joueur 1.
     * 
     * @return le nombre de briques encore actives pour le joueur 1.
     */
    public static int getRemainingBricksJ1() {
        int count = 0;
        for (int i = 0; i < LevelsMulti.getBrickRows(); i++) {
            for (int j = 0; j < LevelsMulti.getBrickCols(); j++) { // Cols pour joueur 1
                if (BrickMulti.isAlive(i, j) && Bricks[i][j].getBrickJ1()) {
=======
    /**
     * Retourne le nombre de briques restantes pour le joueur 1.
     * 
     * @return le nombre de briques encore actives pour le joueur 1.
     */
    public static int getRemainingBricksJ1() {
        int count = 0;
        for (int i = 0; i < LevelsMulti.getBrickRows(); i++) {
            for (int j = 0; j < LevelsMulti.getBrickCols(); j++) { // Cols pour joueur 1
                if (Bricks[i][j] != null && !Bricks[i][j].isDead() && Bricks[i][j].getBrickJ1()) {
                    count++;
                }
            }
        }
        return count;
    }

    /**
     * Retourne le nombre de briques restantes pour le joueur 2.
     * 
     * @return le nombre de briques encore actives pour le joueur 2.
     */
    public static int getRemainingBricksJ2() {
        int count = 0;
        for (int i = 0; i < LevelsMulti.getBrickRows(); i++) {
            for (int j = LevelsMulti.getBrickCols(); j < LevelsMulti.getBrickCols() * 2; j++) { // Cols pour joueur 2
                if (Bricks[i][j] != null && !Bricks[i][j].isDead() && !Bricks[i][j].getBrickJ1()) {
>>>>>>> 698e544f6931ac8d627873a686440388dbd56fc5
                    count++;
                }
            }
        }
        return count;
<<<<<<< HEAD
    }

    /**
     * Retourne le nombre de briques restantes pour le joueur 2.
     * 
     * @return le nombre de briques encore actives pour le joueur 2.
     */
    public static int getRemainingBricksJ2() {
        int count = 0;
        for (int i = 0; i < LevelsMulti.getBrickRows(); i++) {
            for (int j = LevelsMulti.getBrickCols(); j < LevelsMulti.getBrickCols() * 2; j++) { // Cols pour joueur 2
                if (BrickMulti.isAlive(i, j) && !Bricks[i][j].getBrickJ1()) {
                    count++;
                }
            }
        }
        return count;
    }

    @Override
    public void initHitboxes() {
        // réglages des dimensions
        int w = Math.max(lRWidth, this.width / 4);

        int cWidth = w / 2;
        double c = (this.posX + this.width) - cWidth;
        double d = (this.posY + this.height) - lRHeight;

        up = new Hitbox(this.posX, this.posY + this.height / 10, this.width, this.height / 2);
        down = new Hitbox(this.posX, this.posY + this.height / 2, this.width, (this.height / 2) - 5);

        left = new Hitbox(this.posX, this.posY + lRHeight, w, this.height - 2 * lRHeight);
        right = new Hitbox(this.posX + (this.width - w), this.posY + lRHeight, w, this.height - 2 * lRHeight);
=======
>>>>>>> 698e544f6931ac8d627873a686440388dbd56fc5
    }
}
