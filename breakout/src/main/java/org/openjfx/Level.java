package org.openjfx;
import java.lang.reflect.Array;
import java.util.Arrays;

import org.openjfx.Sprites.Brick;

import java.util.Random;

import javafx.scene.paint.Color;

public class Level {
    private static final int brickRows = 5;
    private static final int brickCols = 12;

    private static int[][][] level;
    //Coordonnées qui détermine ou les bricks commencent à s'afficher sur l'écran
    private static int posDepX = 0;
    private static int posDepY = 0;

    public static int getPosDepX() {
        return posDepX;
    }

    public static int getPosDepY() {
        return posDepY;
    }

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
    Entrée: un entier i qui est l'indice du Level
    Cette fonction génère le Level correspondant à l'entier
    et met les briques ainsi créer dans le tableau allBrick de Brick

     */
    
    public static void generate(int i){
        int x = Level.posDepX;
        int y = Level.posDepY;

        int counter = 0;
        int counter2 = 0;

        for (int j = 0; j < brickRows; j++) {
           
            for (int k = 0; k < brickCols; k++) {
                
                switch (level[i][j][k]){
                    case 0:
                        Brick.getAllBrick()[counter2][counter] = null;
                        break;
                    case 1:
                        //Brique classique à 1 de resistance
                        Brick.getAllBrick()[counter2][counter] = new Brick(x, y, 1, "brick1.png");
                        break;
                    case 2:
                        //Brique classique à 2 de resistance
                        Brick.getAllBrick()[counter2][counter] = new Brick(x, y, 2, "brick2.png");
                        break;
                    case 3:
                        //Brique classique à 3 de resistance
                        Brick.getAllBrick()[counter2][counter] = new Brick(x, y, 3, "brick3.png");
                        break;
                }
                x += Brick.getBrickWidth();
                counter++;
            }
            counter = 0;
            counter2++;
            x = Level.posDepX;
            y += Brick.getBrickHeight();
        }

    }
    //Methode qui génère un niveau aléatoirement selon son niveau de difficulté et le renvoie.
    public static int[][] aleaLevel(int difficulty){
        int[][] lvl = new int[brickRows][brickCols];
        Random r = new Random();
        int a = 0;
        int b = 0;
        for(int i = 0; i < brickRows; i++){
            for(int j = 0; j < brickCols; j++){
                for(int k = 0; k < difficulty; k++){
                    a = r.nextInt(3);
                    if(a == 0){
                        b++;
                    }
                }if(b >= 3) b = 3;
                lvl[i][j] = b;
                b = 0;
            }
        }return lvl;
    }
    public static void allLevelInit(){
        level = new int[10][brickRows][brickCols]; //Le chiffre dans le premier crochet est le nombre de niveaux;

        //Génération des niveaux prédéfinies
        level[0] = new int[][]{
            {0,3,0,0,0,0,2,0,0,0,0,0},
            {1,0,1,0,1,0,1,0,2,0,0,0},
            {0,1,0,0,3,0,0,0,0,0,0,1},
            {0,1,0,1,0,0,1,3,0,0,0,0},
            {0,0,1,0,1,0,0,0,2,0,0,0}
        };
        level[1] = new int[][]{
            {1,3,1,0,1,0,1,0,0,1,0,1},
            {0,2,1,0,1,0,1,0,2,1,0,1},
            {1,1,1,0,1,0,1,0,0,1,0,1},
            {0,1,1,1,0,0,1,3,0,1,0,1},
            {0,1,1,0,1,0,1,0,2,1,0,1}
        };
        
        //Génération des niveaux aléatoires
        for(int i = 2; i < level.length; i++){
            level[i] = aleaLevel(i);
        }
        //Afficher les niveaux
        /*
        for (int[][] elem : level) {
            for(int[] r : elem){
                System.out.print(Arrays.toString(r) + ", ");
            }System.out.println();
           
        }*/
    }
}
