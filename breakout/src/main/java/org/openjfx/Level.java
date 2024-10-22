package org.openjfx;

import org.openjfx.Sprites.Brick;

import java.util.Random;

/**
     * La classe Level encapsule tout ce qui concerne les niveaux du jeu
     * 
     * <h4>Voici les principales méthodes de la classe: </h4>
     * <ul>
     * <li><strong>generate(byte i)</strong> :  Méthode qui génère le niveau d'index i et met les briques ainsi créer dans le tableau allBrick de Brick</li>
     * <li><strong>byte[][] aleaLevel(byte difficulty)</strong> : Methode qui génère un niveau aléatoirement selon son niveau de difficulté et le renvoie.</li>
     * <li><strong> void allLevelInit()</strong> : Méthode qui génère tous les niveaux dont ceux aléatoires</li>
     * </ul>
     * 
     * @author Elias Dai
     * @version 2.2
*/
public class Level {
    private static final byte brickRows = 5; //nombre de brique sur les lignes de tous les niveaux
    private static final byte brickCols = 12; //nombre de brique sur les colonnes de tous les niveaux

    private static byte[][][] level;

    public static byte[][][] getLevel() {
        return level;
    }
    public static byte getBrickCols() {
        return brickCols;
    }
    public static byte getBrickRows() {
        return brickRows;
    }

    /**
     *Méthode qui génère le niveau d'index i
    *et met les briques ainsi créer dans le tableau allBrick de Brick
    *@param i un entier qui est l'indice du Level
    *
    *
     */
     public static void generate(byte i){

        byte counter = 0;
        byte counter2 = 0;

        for (byte j = 0; j < brickRows; j++) {
           
            for (byte k = 0; k < brickCols; k++) {
                short x = (short) (k * (short) ((byte) Brick.getBrickWidth() + (byte) Brick.getGap()) + (byte) 5);
                short y = (short) (j * (short) (((byte) Brick.getBrickHeight()+ (byte) Brick.getGap())) + Brick.getBrickHeight());

                switch (level[i][j][k]){
                    case -1:
                        //Brique incassable
                        Brick.getAllBrick()[counter2][counter] = new Brick(x, y, (byte) -1, "unbreakablebrick1.png");
                        break;
                    case 0:
                        Brick.getAllBrick()[counter2][counter] = null;
                        break;
                    case 1:
                        //Brique classique à 1 de resistance
                        Brick.getAllBrick()[counter2][counter] = new Brick(x, y, (byte) 1, "brick1.png");
                        break;
                    case 2:
                        //Brique classique à 2 de resistance
                        Brick.getAllBrick()[counter2][counter] = new Brick(x, y, (byte) 2, "brick2.png");
                        break;
                    case 3:
                        //Brique classique à 3 de resistance
                        Brick.getAllBrick()[counter2][counter] = new Brick(x, y, (byte) 3, "brick3.png");
                        break;
                }
                counter++;
            }
            counter = 0;
            counter2++;
        }

    }
    /**
     * Methode qui génère un niveau aléatoirement selon son niveau de difficulté et le renvoie.
     * @param difficulty
     * @return un double tableau d'entiers représentant le niveau ainsi généré
     */
    public static byte[][] aleaLevel(byte difficulty){
        byte[][] lvl = new byte[brickRows][brickCols];
        Random r = new Random();
        byte a = 0;
        byte b = 0;
        for(int i = 0; i < brickRows; i++){
            for(int j = 0; j < brickCols; j++){
                for(int k = 0; k < difficulty; k++){
                    a = (byte) r.nextInt( 3);
                    if(a == 0){
                        b++;
                    }
                }if(b >= 3) b = 3;
                lvl[i][j] = b;
                b = 0;
            }
        }return lvl;
    }
    /**
     * Méthode qui génère tous les niveaux dont ceux aléatoires
     */
    public static void allLevelInit(){
        level = new byte[10][brickRows][brickCols]; //Le chiffre dans le premier crochet est le nombre de niveaux;

        //Génération des niveaux prédéfinies
        level[0] = new byte[][]{
            {0,3,0,0,0,0,2,0,0,0,0,0},
            {1,0,1,0,1,0,1,0,2,0,0,0},
            {0,1,0,0,3,0,0,0,0,0,0,1},
            {0,1,0,1,0,0,1,3,0,0,0,0},
            {0,0,1,0,1,0,0,0,2,0,0,0}
        };
        level[1] = new byte[][]{
            {1,3,1,0,1,0,1,0,0,1,0,1},
            {0,2,1,0,1,0,1,0,2,1,0,1},
            {1,1,1,0,1,0,1,0,0,1,0,1},
            {0,1,1,1,0,0,1,3,0,1,0,1},
            {0,1,1,0,1,0,1,0,2,1,0,1}
        };
        
        //Génération des niveaux aléatoires
        for(byte i = 2; i < level.length; i++){
            level[i] = aleaLevel(i);
        }
    }
}
