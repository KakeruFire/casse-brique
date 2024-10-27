package org.openjfx;

import org.openjfx.Sprites.Brick;

import java.util.Random;

/**
 * La classe Levels encapsule tout ce qui concerne les niveaux du jeu
 * 
 * <h4>Voici les principales méthodes de la classe:</h4>
 * <ul>
 * <li><strong>generate(int i)</strong> : Méthode qui génère le niveau d'index i
 * et met les briques ainsi créer dans le tableau allBrick de Brick</li>
 * <li><strong>int[][] aleaLevel(int difficulty)</strong> : Methode qui génère
 * un niveau aléatoirement selon son niveau de difficulté et le renvoie.</li>
 * <li><strong> void allLevelInit()</strong> : Méthode qui génère tous les
 * niveaux dont ceux aléatoires</li>
 * </ul>
 * 
 * @author Elias Dai
 * @version 2.2
 */
public class Levels {
    private static final int brickRows = 5;// nombre de brique sur les lignes de tous les niveaux
    private static final int brickCols = 12;// nombre de brique sur les colonnes de tous les niveaux

    private static int[][][] level;// Tableaux de tous les niveaux

    public static int[][][] getLevel() {
        return level;
    }

    public static int getBrickCols() {
        return brickCols;
    }

    public static int getBrickRows() {
        return brickRows;
    }

    /*
     * Entrée: un entier i qui est l'indice du Levels
     * Cette fonction génère le Levels correspondant à l'entier
     * et met les briques ainsi créer dans le tableau allBrick de Brick
     * 
     */
    public static void generate(int i) {
        if (i < 0)
            i = 0;
        if (i > level.length)
            i = level.length - 1;

        int counter = 0;
        int counter2 = 0;

        for (int j = 0; j < brickRows; j++) {

            for (int k = 0; k < brickCols; k++) {
                int x = k * (Brick.getBrickWidth() + Brick.getGap()) + 5;
                int y = (j) * (Brick.getBrickHeight() + Brick.getGap()) + Brick.getBrickHeight() + 50; // +50 pour
                                                                                                       // prendre en
                                                                                                       // compte la
                                                                                                       // scorebar

                switch (level[i][j][k]) {
                    case -1:
                        // Brique incassable
                        Brick.getAllBrick()[counter2][counter] = new Brick(x, y, -1, "unbreakableBrick.png");
                        break;
                    case 0:
                        Brick.getAllBrick()[counter2][counter] = null;
                        break;
                    case 1:
                        // Brique classique à 1 de resistance
                        Brick.getAllBrick()[counter2][counter] = new Brick(x, y, 1, Brick.getBrickImage()[0]);
                        break;
                    case 2:
                        // Brique classique à 2 de resistance
                        Brick.getAllBrick()[counter2][counter] = new Brick(x, y, 2, Brick.getBrickImage()[1]);
                        break;
                    case 3:
                        // Brique classique à 3 de resistance
                        Brick.getAllBrick()[counter2][counter] = new Brick(x, y, 3, Brick.getBrickImage()[2]);
                        break;
                }
                counter++;
            }
            counter = 0;
            counter2++;
        }

    }

    /**
     * Methode qui génère un niveau aléatoirement selon son niveau de difficulté et
     * le renvoie.
     * 
     * @param difficulty
     * @return un double tableau d'entiers représentant le niveau ainsi généré
     */
    public static int[][] aleaLevel(int difficulty) {
        if (difficulty <= 0)
            difficulty = 1;

        int[][] lvl = new int[brickRows][brickCols];
        Random r = new Random();
        int a = 0;
        int b = 0;
        for (int i = 0; i < brickRows; i++) {
            for (int j = 0; j < brickCols; j++) {
                for (int k = 0; k < difficulty; k++) {
                    a = r.nextInt(3);
                    if (a == 0) {
                        b++;
                    }
                }
                if (b >= 3)
                    b = 3;
                lvl[i][j] = b;
                b = 0;
            }
        }
        return lvl;
    }

    /**
     * Méthode qui génère tous les niveaux dont ceux aléatoires
     */
    public static void allLevelInit() {
        level = new int[10][brickRows][brickCols]; // Le chiffre dans le premier crochet est le nombre de niveaux;

        // Génération des niveaux prédéfinies
        level[0] = new int[][] {
                { 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1 },
                { 1, 1, 0, 1, 1, 1, 0, 1, 1, 0, 1, 0 },
                { 1, 0, 0, 1, 1, 1, 1, 0, 1, 0, 1, 1 },
                { 0, 1, 0, 1, 0, 0, 1, 1, 0, 1, 0, 0 },
                { 0, 1, 1, 0, 1, 0, 0, 1, 1, 0, 1, 0 }
        };

        level[1] = new int[][] {
                { 1, 2, 1, 2, 2, 1, 1, 2, 1, 1, 2, 1 },
                { 1, 1, 2, 1, 0, 1, 2, 1, 2, 1, 0, 2 },
                { 0, 2, 1, 2, 2, 0, 1, 0, 1, 1, 1, 1 },
                { 1, 0, 1, 0, 1, 1, 2, 2, 0, 2, 1, 0 },
                { 1, 2, 0, 1, 1, 0, 1, 2, 2, 1, 0, 1 }
        };

        level[2] = new int[][] {
                { 1, 2, 3, 2, 2, 3, 0, 0, 2, 3, 3, 2 },
                { 1, 0, 1, 2, 0, 2, 3, 2, 1, 3, 3, 0 },
                { 2, 3, 0, 1, 1, 2, 1, 1, 3, 2, 0, 2 },
                { 0, 2, 1, 3, 1, 1, 2, 2, 1, 0, 2, 3 },
                { 2, 0, 1, 1, 0, 0, 2, 2, 3, 0, 1, 0 }
        };

        level[3] = new int[][] {
                { 2, 3, 3, 3, 0, 2, 0, 3, 2, 0, 3, 2 },
                { 0, 3, 0, 3, 2, 0, 2, 0, 2, 3, 0, 3 },
                { 3, 2, 2, 2, 3, 0, 0, 2, 0, 3, 2, 3 },
                { 2, 0, 0, 3, 0, 2, 3, 2, 2, 3, 0, 2 },
                { 0, 3, 2, 0, 2, 3, 0, 3, 0, 2, 3, 0 }
        };

        level[4] = new int[][] {
                { 2, 3, 3, 0, 1, 2, 0, 3, 0, 2, 0, 0 },
                { 0, -1, 0, 0, -1, 0, 2, 0, 3, 3, 1, 2 },
                { 3, 0, 3, 1, 2, 1, 1, -1, 0, 0, 1, 3 },
                { 2, 2, 0, -1, 0, 2, 3, 0, 1, 2, -1, 2 },
                { 0, 2, 2, 0, 2, 0, -1, 0, 3, 0, 2, 0 }
        };

        // Génération des niveaux aléatoires
        for (int i = 5; i < level.length; i++) {
            level[i] = aleaLevel(i);
        }
    }
}
