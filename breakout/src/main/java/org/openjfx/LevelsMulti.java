package org.openjfx;

import java.util.Random;
import javax.xml.validation.Validator;

import org.openjfx.Main.BreakOut;
import org.openjfx.Sprites.Brick;

/**
 * La classe {@code LevelsMulti} gère la création et l'initialisation des
 * niveaux
 * pour un mode de jeu multijoueur dans un jeu de casse-briques.
 * 
 * <h3>Principales fonctionnalités :</h3>
 * <ul>
 * <li>Création et gestion des niveaux sous forme de tableaux.</li>
 * <li>Initialisation de briques pour chaque joueur avec des niveaux prédéfinis
 * ou aléatoires.</li>
 * <li>Support pour ajuster la difficulté des niveaux aléatoires.</li>
 * </ul>
 * 
 * <h3>Structures principales :</h3>
 * <ul>
 * <li>Chaque niveau est représenté par un tableau 2D où chaque case indique
 * l'état ou
 * la résistance d'une brique.</li>
 * <li>La classe utilise des constantes pour définir les dimensions des grilles
 * de briques.</li>
 * </ul>
 * 
 * @author Mohamed Khatiri
 * @version 2.3
 */
public class LevelsMulti extends Levels {

    /**
     * Nombre de lignes de briques dans chaque niveau.
     */
    private static final int brickRows = 12;

    /**
     * Nombre de colonnes de briques dans chaque niveau.
     */
    private static final int brickCols = 3;

    /**
     * Tableau contenant tous les niveaux sous forme de matrices.
     * Chaque niveau est une matrice 2D.
     */
    private static int[][][] level;

    /**
     * Initialise le tableau de niveaux avec un nombre donné de niveaux.
     * 
     * @param totalLevels Le nombre total de niveaux à initialiser.
     * @throws IllegalArgumentException si {@code totalLevels} est inférieur ou égal
     *                                  à 0.
     */
    public static void initLevels(int totalLevels) {
        if (totalLevels <= 0) {
            throw new IllegalArgumentException("Le nombre total de niveaux doit être supérieur à 0.");
        }
        level = new int[totalLevels][brickRows][brickCols];
    }

    /**
     * Retourne le tableau de niveaux.
     * 
     * @return Tableau 3D contenant les données de tous les niveaux.
     * @throws IllegalStateException si les niveaux n'ont pas été initialisés.
     */
    public static int[][][] getLevel() {
        if (level == null) {
            throw new IllegalStateException("Les niveaux n'ont pas été initialisés.");
        }
        return level;
    }

    /**
     * Retourne le nombre de colonnes de briques par niveau.
     * 
     * @return Le nombre de colonnes de briques.
     */
    public static int getBrickCols() {
        return brickCols;
    }

    /**
     * Retourne le nombre de lignes de briques par niveau.
     * 
     * @return Le nombre de lignes de briques.
     */
    public static int getBrickRows() {
        return brickRows;
    }

    /**
     * Génère un niveau aléatoire en fonction de la difficulté donnée.
     * 
     * @param difficulty Niveau de difficulté (doit être supérieur à 0).
     * @return Un tableau 2D représentant le niveau généré.
     */
    public static int[][] aleaLevel(int difficulty) {
        if (difficulty <= 0) {
            difficulty = 1;
        }

        int[][] lvl = new int[brickRows][brickCols];
        Random random = new Random();

        for (int i = 0; i < brickRows; i++) {
            for (int j = 0; j < brickCols; j++) {
                int b = 0;
                for (int k = 0; k < (int) (difficulty * 1.5); k++) {
                    int a = random.nextInt(Math.max(1, difficulty / 2));
                    if (a == 0) {
                        b++;
                    }
                }
                lvl[i][j] = b >= 6 ? -1 : (b >= 3 ? 3 : 0);
            }
        }
        return lvl;
    }

    /**
     * Initialise les briques pour deux joueurs à partir de tableaux de niveaux.
     * 
     * @param levelJ1 Niveau pour le joueur 1 (tableau 2D).
     * @param levelJ2 Niveau pour le joueur 2 (tableau 2D).
     * @throws IllegalStateException si le tableau de niveaux n'a pas été
     *                               initialisé.
     */
    public static void levelInit(int[][] levelJ1, int[][] levelJ2) {
        if (level == null) {
            throw new IllegalStateException("Les niveaux n'ont pas été initialisés.");
        }

        // Initialisation des briques pour le joueur 1
        for (int i = 0; i < levelJ1.length; i++) {
            for (int j = 0; j < levelJ1[i].length; j++) {
                int x = j * (BrickMulti.getBrickWidth() + BrickMulti.getGap() + 25) + 25;
                int y = i * (BrickMulti.getBrickHeight() + BrickMulti.getGap()) + BrickMulti.getBrickHeight();
                String brickImage1 = "Bricks/redBrick";

                if (levelJ1[i][j] == 0) {
                    BrickMulti.getBricks1()[i][j] = null;
                } else {
                    BrickMulti.getBricks1()[i][j] = new BrickMulti(x, y, levelJ1[i][j], brickImage1);
                }
            }
        }

        // Initialisation des briques pour le joueur 2
        for (int k = 0; k < levelJ2.length; k++) {
            for (int l = 0; l < levelJ2[k].length; l++) {
                int z = BreakOut.getScreenWidth() - (l * (BrickMulti.getBrickWidth() + BrickMulti.getGap() + 25) + 50);
                int t = BreakOut.getScreenHeight() - (k * (BrickMulti.getBrickHeight() + BrickMulti.getGap())
                        + BrickMulti.getBrickHeight() + 25);
                String brickImage2 = "Bricks/blueBrick";

                if (levelJ2[k][l] == 0) {
                    BrickMulti.getBricks2()[k][l] = null;
                } else {
                    BrickMulti.getBricks2()[k][l] = new BrickMulti(z, t, levelJ2[k][l], brickImage2);
                }
            }
        }
    }

    /**
     * Crée un tableau représentant les briques prédéfinies du joueur 1.
     * 
     * @return Tableau 2D représentant les briques du joueur 1.
     */
    public static int[][] tableauInitMulti1() {
        return new int[][] { { 1, 2, 3 }, { 1, 2, 3 }, { 1, 2, 3 }, { 1, 2, 3 }, { 1, 2, 3 }, { 1, 2, 3 }, { 1, 2, 3 },
                { 1, 2, 3 } };
    }

    /**
     * Crée un tableau représentant les briques prédéfinies du joueur 2.
     * 
     * @return Tableau 2D représentant les briques du joueur 2.
     */
    public static int[][] tableauInitMulti2() {
        return new int[][] { { 1, 2, 3 }, { 1, 2, 3 }, { 1, 2, 3 }, { 1, 2, 3 }, { 1, 2, 3 }, { 1, 2, 3 }, { 1, 2, 3 },
                { 1, 2, 3 } };
    }
}
