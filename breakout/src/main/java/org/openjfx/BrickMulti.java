package org.openjfx;

import java.nio.file.Files;
import java.nio.file.Paths;

import org.openjfx.Sprites.Brick;
import org.openjfx.Sprites.Hitbox;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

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
    private int BrickId;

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
     * Tableau contenant les chemins des images des briques classiques.
     */
    private String[] brickImage = new String[3];

    /**
     * Tableau 2D contenant les briques du joueur 1.
     */
    private static BrickMulti[][] Bricks1 = new BrickMulti[LevelsMulti.getBrickRows()][LevelsMulti.getBrickCols()];

    /**
     * Tableau 2D contenant les briques du joueur 2.
     */
    private static BrickMulti[][] Bricks2 = new BrickMulti[LevelsMulti.getBrickRows()][LevelsMulti.getBrickCols()];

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
    public BrickMulti(int posX, int posY, int resistance, String imageName) {
        super(posX, posY, resistance, imageName);
        this.resistance = resistance;
        this.width = brickWidth;
        this.height = brickHeight;
        this.hitbox = new Hitbox(posX, posY, brickWidth, brickHeight);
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
     * @return le tableau 2D {@code Bricks1}.
     */
    public static BrickMulti[][] getBricks1() {
        return Bricks1;
    }

    /**
     * Obtient le tableau de briques du joueur 2.
     * 
     * @return le tableau 2D {@code Bricks2}.
     */
    public static BrickMulti[][] getBricks2() {
        return Bricks2;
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
     * Modifie le tableau de briques du joueur 1.
     * 
     * @param Bricks1 le nouveau tableau 2D de briques pour le joueur 1.
     */
    public static void setBricks1(BrickMulti[][] Bricks1) {
        BrickMulti.Bricks1 = Bricks1;
    }

    /**
     * Modifie le tableau de briques du joueur 2.
     * 
     * @param Bricks2 le nouveau tableau 2D de briques pour le joueur 2.
     */
    public static void setBricks2(BrickMulti[][] Bricks2) {
        BrickMulti.Bricks2 = Bricks2;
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
            for (int j = 0; j < LevelsMulti.getBrickCols(); j++) {
                if (Bricks1[i][j] != null && !Bricks1[i][j].isDead()) {
                    Bricks1[i][j].draw(gc);
                    Bricks1[i][j].drawH(gc);
                }
                if (Bricks2[i][j] != null && !Bricks2[i][j].isDead()) {
                    Bricks2[i][j].draw(gc);
                    Bricks2[i][j].drawH(gc);
                }
            }
        }
    }

    /**
     * Incrémente le compteur de boucle {@code loopStart}.
     */
    private void STIncrement() {
        this.loopStart++;
    }
}
