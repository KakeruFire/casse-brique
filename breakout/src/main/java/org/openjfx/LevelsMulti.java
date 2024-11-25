package org.openjfx;

import org.openjfx.Sprites.Brick;

/**
 * La classe LevelsMulti encapsule tout ce qui concerne les niveaux du jeu
 * multijoueur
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
 * @author Mohamed Khatiri
 * @version 2.3
 */
public class LevelsMulti extends Levels {
    private static final int brickRows = 8;// nombre de brique sur les lignes de tous les niveaux
    private static final int brickCols = 12;// nombre de brique sur les colonnes de tous les niveaux

    private static int[][][] level;// Tableaux de tous les niveaux

    /**
     * Méthode qui permet d'obtenir le champ statique level
     * 
     * @return level un triple tableau d'entier représentant tous les niveaux
     */
    public static int[][][] getLevel() {
        return level;
    }

    /**
     * Méthode qui permet d'obtenir brickCols qui est le nombre de colonnes dans un
     * niveau
     * 
     * @return la valeur de brickCols
     */
    public static int getBrickCols() {
        return brickCols;
    }

    /**
     * Méthode qui permet d'obtenir brickRows qui est le nombre de lignes dans un
     * niveau
     * 
     * @return la valeur de brickRows
     */
    public static int getBrickRows() {
        return brickRows;
    }

    /**
     * Cette méthode statique génère le Levels correspondant à l'entier i
     * et met les briques ainsi créer dans le tableau allBrick de Brick
     * 
     * @param i un entier i entre 0 et level.length - 1 qui est l'indice du niveau à
     *          générer.
     * 
     */
    public static void generate(int i) {
        if (i < 0)
            i = 0;
        if (i > level.length)
            i = level.length - 1;

        for (int j = 0; j < brickRows; j++) {

            for (int k = 0; k < brickCols; k++) {
                int x = k * (Brick.getBrickWidth() + Brick.getGap()) + 5;
                int y = (j) * (Brick.getBrickHeight() + Brick.getGap()) + Brick.getBrickHeight() + 50; // +50 pour
                                                                                                       // prendre en
                                                                                                       // compte la
                                                                                                       // scorebar

                if (level[i][j][k] == 0) {
                    BrickMulti.getAllBrick()[j][k] = null;
                } else if (level[i][j][k] == -1) {
                    BrickMulti.getAllBrick()[j][k] = new BrickMulti(x, y, -1, "Bricks/unbreakableBrick.png");
                } else {
                    // On choisi la couleur de la brique selon la ligne
                    String brickImage = "Bricks/";
                    switch (j) {
                        case 0 -> brickImage += "brown";
                        case 1 -> brickImage += "lightGreen";
                        case 2 -> brickImage += "purple";
                        case 3 -> brickImage += "orange";
                        case 4 -> brickImage += "yellow";
                        case 5 -> brickImage += "red";
                        case 6 -> brickImage += "lightBlue";
                        case 7 -> brickImage += "blue";
                    }
                    brickImage += "Brick";
                    Brick.getAllBrick()[j][k] = new Brick(x, y, level[i][j][k], brickImage);
                }
            }
        }

    }
}
