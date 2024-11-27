package org.openjfx;

import java.util.Random;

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
     * Génère le niveau d'indice i et place les briques correspondantes dans
     * allBrick de BrickMulti.
     * 
     * @param i Indice du niveau à générer.
     */
    public static void generate(int i) {
        if (level == null) {
            System.exit(1);
            throw new IllegalStateException("Les niveaux n'ont pas été initialisés. Appelez initLevels() avant.");

        }
        if (i < 0 || i >= level.length) {
            System.exit(1);
            throw new IllegalArgumentException("Indice de niveau invalide : " + i);
        }

        for (int j = 0; j < brickRows; j++) {
            for (int k = 0; k < brickCols; k++) {
                int x = k * (Brick.getBrickWidth() + Brick.getGap()) + 5;
                int y = j * (Brick.getBrickHeight() + Brick.getGap()) + Brick.getBrickHeight() + 50;

                switch (level[i][j][k]) {
                    case 0:
                        BrickMulti.getAllBrick()[j][k] = null;
                        break;
                    case -1:
                        BrickMulti.getAllBrick()[j][k] = new BrickMulti(x, y, -1, "Bricks/unbreakableBrick.png");
                        break;
                    default:
                        String[] colors = { "brown", "lightGreen", "purple", "orange", "yellow", "red", "lightBlue",
                                "blue" };
                        String brickImage = "Bricks/" + colors[j % colors.length] + "Brick";
                        BrickMulti.getAllBrick()[j][k] = new BrickMulti(x, y, level[i][j][k], brickImage);
                        break;
                }
            }
        }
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
    public static void levelInit(int[][] level) {
        if (level == null) {
            throw new IllegalStateException("Les niveaux n'ont pas été initialisés.");
        }

        for (int i = 0; i < level.length; i++) {
            for (int j = 0; j < level[i].length; j++) {
                int x = j * (Brick.getBrickWidth() + Brick.getGap()) + 5;
                int y = i * (Brick.getBrickHeight() + Brick.getGap()) + Brick.getBrickHeight() + 50;
                switch (level[i][j]) {
                    case 0:
                        BrickMulti.getAllBrick()[i][j] = null;
                        break;
                    case -1:
                        BrickMulti.getAllBrick()[i][j] = new BrickMulti(x, y, -1, "Bricks/unbreakableBrick.png");
                        break;
                    default:
                        String[] colors = { "brown", "lightGreen", "purple", "orange", "yellow", "red", "lightBlue",
                                "blue" };
                        String brickImage = "Bricks/" + colors[j % colors.length] + "Brick";
                        BrickMulti.getAllBrick()[i][j] = new BrickMulti(x, y, level[i][j], brickImage);
                        break;
                }
            }
        }
    }

    public static void tableauInitMulti(int[][] level) {
        level = aleaLevel(1);
    }
}
