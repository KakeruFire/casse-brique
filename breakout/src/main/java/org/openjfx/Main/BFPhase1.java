package org.openjfx.Main;

import org.openjfx.Sprites.*;

import javafx.scene.canvas.GraphicsContext;

public class BFPhase1 {
    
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
    private static int subPhase = 1;
    private static long loopStart;
    private static long duration = 100 * 5; //15 secondes
    private static long currentLoop;

    private static boolean win = false; //Si on a battu le boss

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
    public static int getSubPhase() {
        return subPhase;
    }
    public static boolean isWin() {
        return win;
    }
    public static void setWin(boolean win) {
        BFPhase1.win = win;
    }
    public static void setSubPhase(int subPhase) {
        if(subPhase <= 0){
            subPhase = 1;
        }else if(subPhase > 3){
            subPhase = 3;
        }
        BFPhase1.subPhase = subPhase;
    }
    //!---------------Méthode de fonctionnement-------------------------------
    /**
     * Méthode qui gère le combat de boss et ses mécaniques
     * @param gc de type GraphicsContext qui permet de savoir sur quel GraphicsContext affiché les éléments
     */
    public static void bossFight(GraphicsContext gc, long loop){
        //Affichage
        drawing(gc);
        if(boss.getHp() == 0){
            win = true;
        }
        if(subPhase != 4){
            if(boss.isInvincible() && subPhase != 4){
                changeSubPhase(loop);
            }else{
                subPhaseStop();
            }
        }
        
    }
    /**
     * Méthode qui gère les collisions avec le boss
     * @param balle de type Balle qui est la balle du jeu
     * @param finalFlash de type FinalFlash qui est le final flash
     */
    public static void handleCollision(Balle balle, FinalFlash finalFlash){
        boolean ff = false;
        if(BreakOut.isBossFight()){
            if(finalFlash.isCollide(boss.getBottom())){ //Collision qu'avec le bas du boss sinon le final flash peut le one shot
                ff = true;
            }
            
            if(balle.changeTrajectory(boss) || ff){
                if(!boss.isInvincible()){
                    boss.decrementHp();
                }
            }
        }
    }
    public static void changeSubPhase(long loop){
        //On vérifie si les briques dans la lignes donnée se sont toutes faites détruites
        boolean isNull = true;
        for(Brick brick : bricks[(bricksRows - 1) - (subPhase - 1)]){
            if(brick != null && !brick.isDead()){
                isNull = false;
                return;
            }
        }subPhase++;
        boss.setInvincible(false);
        loopStart = loop;
        currentLoop = loop;
    }

    public static void subPhaseStop(){
        currentLoop++;
        if(currentLoop == (duration + loopStart)){
            if(subPhase != 4){
                boss.setInvincible(true);
                stageUp();
            }
        }
    }
    
    public static void stageUp(){
        int j = (bricksRows - 1) - (subPhase- 1);
        for(int i = 0; i < bricks[j].length; i++){
            if(bricks[j][i] != null && !bricks[j][i].isDead()){
                bricks[j][i].setResistance(1);
                bricks[j][i].setImage("Bricks/purpleBrick1.png");
                bricks[j][i].setInvincible(false);
            }
        }
    }
    //!----------------------Méthode d'initialisation des briques--------------------
    /**
     * Méthode qui initialise toutes les briques du tableau de brique bricks
     */
    public static void bricksInit(){
        int x = 0;
        int defaultY = boss.getHeight() - (Brick.getBrickHeight() + Brick.getGap());
        int y = defaultY;
        int[][] t = bricksLeft;
        //Pour le côté gauche:
        for(int i = 0; i < bricksRows; i++){
            for(int j = 0; j < bricksCols/2; j++){
                if(t[i][j] != 0){
                    if(i != bricksRows - 1){
                        bricks[i][j] = new Brick(x + Brick.getGap(), y, -1, "Bricks/unbreakableBrick.png");
                    }else{
                        bricks[i][j] = new Brick(x + Brick.getGap(), y, 1, "Bricks/purpleBrick");
                    }
                }x += Brick.getBrickWidth() + Brick.getGap();
            }x = 0;
            y += Brick.getBrickHeight() + Brick.getGap();
        }
        //Pour le côté droit
        t = bricksRight;
        y = defaultY;
        x = boss.getWidth() + (Brick.getBrickWidth() * bricksCols/2) + Brick.getGap();
        int j = bricksCols/2;

        for(int i = 0; i < bricksRows; i++){
            for(; j < bricksCols; j++){
                if(t[i][j - bricksCols/2] != 0){
                    if(i != bricksRows - 1){
                        bricks[i][j] = new Brick(x + Brick.getGap(), y, -1, "Bricks/unbreakableBrick.png");
                    }else{
                        bricks[i][j] = new Brick(x + Brick.getGap(), y, 1, "Bricks/redBrick");
                    }
                }x += Brick.getBrickWidth() + Brick.getGap();
            }x =  boss.getWidth() + (Brick.getBrickWidth() * bricksCols/2) + Brick.getGap();
            y += Brick.getBrickHeight() + Brick.getGap();
            j = bricksCols/2;
        }

    }
    //!-----------------------Méthodes d'affichages-------------------------------------------
    /**
     * Méthode qui affiche les éléments du combat de boss
     * @param gc de type GraphicsContext qui permet de savoir sur quel GraphicsContext affiché les éléments
     */
    private static void drawing(GraphicsContext gc){
        brickDraw(gc);
        boss.drawH(gc);
        boss.drawHealthBar(gc);
        //boss.draw(gc);
    }
    /**
     * Méthode qui affiche toutes les briques du tableau de brique bricks
     * @param gc de type GraphicsContext qui permet de savoir sur quel GraphicsContext affiché les briques
     */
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
