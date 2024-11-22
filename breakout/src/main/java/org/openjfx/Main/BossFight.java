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
    private static int[][] bricksRight = {{1,1,0,0,0},
                                          {1,1,1,0,0},
                                          {1,1,1,1,1}};

    private static Brick[][] bricks = new Brick[bricksRows][bricksCols];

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
    public static void bossFight(GraphicsContext gc){
        //Affichage
        drawing(gc);
        
    }
    private static void drawing(GraphicsContext gc){
        brickDraw(gc);
        boss.drawH(gc);
        boss.drawHealthBar(gc);
        //boss.draw(gc);
    }
    public static void handleCollision(Balle balle, FinalFlash finalFlash){
        boolean ff = false;
        if(BreakOut.isBossFight()){
            if(finalFlash.isCollide(boss.getBottom())){ //Collision qu'avec le bas du boss sinon le final flash peut le one shot
                ff = true;
            }//!ff tjr a true 
            
            if(balle.changeTrajectory(boss) || ff){
                if(!boss.isInvincible()){
                    boss.decrementHp();
                }
            }
        }
    }

    public static void bricksInit(){
        int x = 0;
        int defaultY = boss.getHeight() - (Brick.getBrickHeight() + Brick.getGap());
        int y = defaultY;
        int[][] t = bricksLeft;
        //Pour le côté gauche:
        for(int i = 0; i < bricksRows; i++){
            for(int j = 0; j < bricksCols/2; j++){
                if(t[i][j] != 0){
                    bricks[i][j] = new Brick(x + Brick.getGap(), y, 1, "Bricks/lightBlueBrick");
                }x += Brick.getBrickWidth() + Brick.getGap();
            }x = 0;
            y += Brick.getBrickHeight() + Brick.getGap();
        }
        //Pour le côté droit
        t = bricksRight;
        y = defaultY;
        x = boss.getWidth() + ((Brick.getBrickWidth() + Brick.getGap())* bricksCols/2);
        int j = bricksCols/2;

        for(int i = 0; i < bricksRows; i++){
            for(; j < bricksCols; j++){
                if(t[i][j - bricksCols/2] != 0){
                    bricks[i][j] = new Brick(x + Brick.getGap(), y, 1, "Bricks/RedBrick");
                }x += Brick.getBrickWidth() + Brick.getGap();
            }x =  boss.getWidth() + (Brick.getBrickWidth() * bricksCols/2) + Brick.getGap();
            y += Brick.getBrickHeight() + Brick.getGap();
            j = bricksCols/2;
        }

    }
    public static void brickDraw(GraphicsContext gc){
        for (int i = 0; i < bricksRows; i++) {
            for (int j = 0; j < bricksCols; j++) {
                
                if (bricks[i][j] != null && !bricks[i][j].isDead()) {
                    // Affichage de l'image de la brique
                    gc.drawImage(bricks[i][j].getImage(), bricks[i][j].getPosX(), bricks[i][j].getPosY(), Brick.getBrickWidth(), Brick.getBrickHeight());
                }
            }
        }
    }
}
