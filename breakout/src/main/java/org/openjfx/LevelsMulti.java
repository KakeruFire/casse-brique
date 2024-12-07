package org.openjfx;

import java.util.Random;

import javax.xml.validation.Validator;

import org.openjfx.Sprites.Brick;

/**
 * La classe LevelsMulti encapsule tout ce qui concerne les niveaux du jeu
 * multijoueur.
 * 
 * <h4>Voici les principales méthodes de la classe :</h4>
 * <ul>
 * <li><strong>generate(int i)</strong> : Génère un niveau et place les briques
 * dans le tableau allBrick de BrickMulti.</li>
 * <li><strong>aleaLevel(int difficulty)</strong> : Génère un niveau aléatoire
 * selon une difficulté donnée.</li>
 * <li><strong>allLevelInit()</strong> : Génère tous les niveaux, y compris les
 * niveaux aléatoires.</li>
 * </ul>
 * 
 * @author Mohamed Khatiri
 * @version 2.3
 */
public class LevelsMulti extends Levels {
    private static final int brickRows = 12; // Nombre de lignes de briques dans tous les niveaux
    private static final int brickCols = 3; // Nombre de colonnes de briques dans tous les niveaux

    private static int[][][] level; // Tableau contenant tous les niveaux

    /**
     * Initialise le tableau de niveaux.
     * 
     * @param totalLevels Le nombre total de niveaux à créer.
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
     * @return Tableau de niveaux.
     */
    public static int[][][] getLevel() {
        if (level == null) {
            throw new IllegalStateException("Les niveaux n'ont pas été initialisés.");
        }
        return level;
    }

    public static int getBrickCols() {
        return brickCols;
    }

    public static int getBrickRows() {
        return brickRows;
    }

    /**
     * Génère un niveau aléatoire selon la difficulté donnée.
     * 
     * @param difficulty Difficulté du niveau.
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
     * Génère tous les niveaux, y compris les niveaux aléatoires.
     */
    public static void levelInit(int[][] levelJ1, int[][] levelJ2) {
        if (level == null) {
            throw new IllegalStateException("Les niveaux n'ont pas été initialisés.");
        }
        for (int i = 0; i < levelJ1.length; i++) {
            for (int j = 0; j < levelJ1[i].length; j++) {
                int x = j * (BrickMulti.getBrickWidth() + BrickMulti.getGap() + 25) + 25;
                int y = i * (BrickMulti.getBrickHeight() + BrickMulti.getGap()) + BrickMulti.getBrickHeight();
                String brickImage1 = "Bricks/redBrick";
                if (levelJ1[i][j] == 0) {
                    BrickMulti.getBricks1()[i][j] = null;
                }
                BrickMulti.getBricks1()[i][j] = new BrickMulti(x, y, levelJ1[i][j], brickImage1);
            }
        }
        for (int k = 0; k < levelJ2.length; k++) {
            for (int l = 0; l < levelJ2[k].length; l++) {
                int z = BreakOut.getScreenWidth() - (l * (BrickMulti.getBrickWidth() + BrickMulti.getGap() + 25) + 50);
                int t = BreakOut.getScreenHeight() - (k * (BrickMulti.getBrickHeight() + BrickMulti.getGap())
                        + BrickMulti.getBrickHeight() + 25);
                String brickImage2 = "Bricks/blueBrick";
                if (levelJ2[k][l] == 0) {
                    BrickMulti.getBricks2()[k][l] = null;
                }
                BrickMulti.getBricks2()[k][l] = new BrickMulti(z, t, levelJ2[k][l], brickImage2);
            }
        }

    }

    /*
     * Initialise un tableau modélisant les briques du Joueur 1
     */
    public static int[][] tableauInitMulti1() {
        int[][] ret = { { 1, 2, 3 },
                { 1, 2, 3 },
                { 1, 2, 3 },
                { 1, 2, 3 },
                { 1, 2, 3 },
                { 1, 2, 3 },
                { 1, 2, 3 },
                { 1, 2, 3 },
        };
        return ret;
    }

    /*
     * Initialise un tableau modélisant les briques du Joueur 2
     */
    public static int[][] tableauInitMulti2() {
        int[][] ret = { { 1, 2, 3 },
                { 1, 2, 3 },
                { 1, 2, 3 },
                { 1, 2, 3 },
                { 1, 2, 3 },
                { 1, 2, 3 },
                { 1, 2, 3 },
                { 1, 2, 3 },
        };
        return ret;
    }
}
