package org.openjfx.Main;

import org.openjfx.Levels;
import org.openjfx.Sprites.*;

import javafx.scene.canvas.GraphicsContext;

public class BossFight {
    
    private static final int bricksCols = 10;
    private static final int bricksRows = 3;

    private static int[][] bricksLeft = {{0,0,0,1,1},
                                        {0,0,1,1,1},
                                        {1,1,1,1,1}};
    private static int[][] bricksRight = {{}};

    private static Brick[][] bricks = new Brick[bricksCols][bricksRows];

    private static  Boss boss = new Boss();

    //!----------GETTER----------------------------------
    public static int getBrickscols() {
        return bricksCols;
    }
    public static int getBricksrows() {
        return bricksRows;
    }

    public static Boss getBoss() {
        return boss;
    }
    public static Brick[][] getBricks() {
        return bricks;
    }
    //!---------------Méthode de fonctionnement-------------------------------
    public static void BossFight(GraphicsContext gc){
        boss.draw(gc);
    }

    public static void BricksInit(){
        int posX = 0;
        int[][] t;
        for(int i = 0; i < bricksRows; i++){
            for(int j = 0; j < bricksCols; j++){
                if(j < bricksLeft[0].length){
                    t = bricksLeft;
                }else{
                    t = bricksRight;
                    posX += Brick.getBrickWidth()*2;
                }bricks[i][j] = new Brick(posX, j, i, null);
                posX++;
            }posX = 0;
        }
    }
    public static void BrickDraw(GraphicsContext gc){
        for (int i = 0; i < bricksRows; i++) {
            for (int j = 0; j < bricksCols; j++) {
                
                if (bricks[i][j] != null && !bricks[i][j].isDead()) {
                    // Affichage de l'image de la brique
                    gc.drawImage(bricks[i][j].image, bricks[i][j].getPosX(), bricks[i][j].posY, Brick.getBrickWidth(), Brick.getBrickHeight());
    
                    // Vérifier si la brique a un PowerUp
                    if (bricks[i][j].hasPowerUp()) {
                        PowerUp powerUp = bricks[i][j].getPowerUp();
                        if (powerUp != null) {
                            gc.drawImage(powerUp.getImage(), bricks[i][j].getPosX(), bricks[i][j].posY, Brick.getBrickWidth(), Brick.getBrickHeight());
                        }
                    }
                }
            }
        }
    }
}
