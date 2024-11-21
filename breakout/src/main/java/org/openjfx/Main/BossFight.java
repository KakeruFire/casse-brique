package org.openjfx.Main;

import org.openjfx.Sprites.Brick;
import org.openjfx.Sprites.*;

import javafx.scene.canvas.GraphicsContext;

public class BossFight {
    
    private static int[][] bricksLeft = {{0,0,0,1,1},
                          {0,0,1,1,1},
                          {1,1,1,1,1}};
    private static int[][] bricksRight = {{}};

    private static Brick[][] bricks;

    private static  Boss boss = new Boss();

    public static Boss getBoss() {
        return boss;
    }
    public static Brick[][] getBricks() {
        return bricks;
    }
    public static void BossFight(GraphicsContext gc){
        boss.draw(gc);
    }
    public void BricksInit(){
        //TODO méthode qui remplit le tableau de briques
    }
}
