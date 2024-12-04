package org.openjfx.Main;

import org.openjfx.Sprites.Brick;
import org.openjfx.Sprites.FinalFlash;
import org.openjfx.Sprites.Projectile;
import org.openjfx.Sprites.Sprite;
import org.openjfx.Sprites.Balle;
import org.openjfx.Sprites.Boss;

import java.util.Random;

import org.openjfx.IA.IAPlateforme;

import javafx.scene.canvas.GraphicsContext;

/**
* La classe BFPhase1 encapsule tout ce qui concerne la première phase du combat de boss
* 
* <h4>Voici les principales méthodes de la classe: </h4>
* <ul>
* <li><strong>boolean bossFight(GraphicsContext gc, long loop)</strong> :  Méthode qui gère le combat de boss et ses mécaniques</li>
* <li><strong>handleCollision(Balle balle, FinalFlash finalFlash)</strong> : Méthode qui gère les collisions avec le boss</li>
* <li><strong>bricksInit()</strong> : Méthode qui initialise toutes les briques du tableau de brique bricks</li>
* </ul>
* 
* @author Elias Dai
* @version 1.6
*/
public class BFPhase1 {
    
    private static final int bricksCols = 10;
    private static final int bricksRows = 3;

    private static final int[][] bricksLeft = {{0,0,0,1,1},
                                               {0,0,1,1,1},
                                               {1,1,1,1,1}};
    private static final int[][] bricksRight = {{1,1,0,0,0},
                                          {1,1,1,0,0},
                                          {1,1,1,1,1}};

    private static Brick[][] bricks = new Brick[bricksRows][bricksCols];

    private static Boss boss = new Boss();//le boss
    private static IAPlateforme ai = new IAPlateforme(100, 33,"keyboard2.png");
    private static Sprite bomb = new Sprite(0, 0, 50, 50, "cake.png");

    private static int subPhase = 1; //numéro de la sous-phase
    private static long loopStart; //le tour du boucle ou le boss est devenu vulnérable
    private static final long duration = 100 * 15; //15 secondes, la durée de la vulnérabilité du boss
    private static long currentLoop; //Le tour de boucle interne pour savoir quand le boss ne doit plus être vulnérable
    private static boolean bombActive = false;

    public static Projectile pro = new Projectile(0, -20, 20, 20, 3, 0, "cake.png");
    public static Projectile pro2 = new Projectile(0, -20, 20, 20, 3, 0, "boss.png");

    private static Random rand = new Random();

    //!----------GETTER----------------------------------
    /**
     * Méthode qui permet d'obtenir la valeur de bricksCols qui est le nombre de colonne de briques
     * @return un entier qui est la valeur de bricksCols
     */
    public static int getBrickscols() {
        return bricksCols;
    }
    /**
     * Méthode qui permet d'obtenir la valeur de bricksRows qui est le nombre de lignes de briques
     * @return un entier qui est la valeur de bricksCols
     */ 
    public static int getBricksrows() {
        return bricksRows;
    }
    /**
     * Méthode qui permet d'obtenir le boss
     * @return le boss de type Boss
     */
    public static Boss getBoss() {
        return boss;
    }
    /**
     * Méthode qui permet d'obtenir la valeur de bricks qui est le tableau de briques
     * @return un double tableau de Brick 
     */
    public static Brick[][] getBricks() {
        return bricks;
    }
    /**
     * Méthode qui permet d'obtenir la valeur de subPhase qui indique le numéro de la sous-phase actuelle
     * @return un entier qui est la valeur de subPhase
     */
    public static int getSubPhase() {
        return subPhase;
    }
    /**
     * Méthode qui permet d'obtenir la valeur du champ loopStart qui est le tour du boucle ou le boss est devenu vulnérable
     * @return un entier qui est la valeur du champ loopStart
     */
    public static long getLoopStart() {
        return loopStart;
    }
    /**
     * Méthode qui permet d'obtenir la valeur du champ currentLoop qui est le tour de boucle interne actuel pour savoir quand le boss ne doit plus être vulnérable
     * @return un entier qui est la valeur du champ currentLoop
     */
    public static long getCurrentLoop() {
        return currentLoop;
    }
    /**
     * Méthode qui permet de modifier le champ loopStart currentLoop qui est le tour de boucle interne actuel pour savoir quand le boss ne doit plus être vulnérable
     * @param currentLoop un entier qui est le nouveau currentLoop
     */
    public static void setCurrentLoop(long currentLoop) {
        BFPhase1.currentLoop = currentLoop;
    }
    /**
     * Méthode qui permet de modifier le champ loopStart qui est le tour du boucle ou le boss est devenu vulnérable
     * @param loopStart un entier qui est le nouveau loopStart
     */
    public static void setLoopStart(long loopStart) {
        BFPhase1.loopStart = loopStart;
    }
    /**
     * Méthode qui permet de modifier le champ subPhase qui indique le numéro de la sous-phase actuelle
     * @param subPhase un entier qui est le nouveau subPhase
     */
    public static void setSubPhase(int subPhase) {
        BFPhase1.subPhase = subPhase;
    }
    /**
     * Méthode qui permet d'obtenir le champ duration qui est la durée d'invincibilité du boss
     * @return un entier qui est la valeur du champ duration
     */
    public static long getDuration() {
        return duration;
    }
    /**
     * Méthode qui permet d'obtenir la valeur du champ ai qui est la plateforme piloté par intelligence artificielle
     * @return ai de type IAPlateforme
     */
    public static IAPlateforme getAi() {
        return ai;
    }
    /**
     * Méthode qui permet d'obtenir la valeur du champ bomb qui est la bombe qui tombe
     * @return bomb de type Sprite
     */
    public static Sprite getBomb() {
        return bomb;
    }
    /**
     * Méthode qui permet d'obtenir la valeur du champ bombActive qui informe si la bombe est apparu ou non
     * @return la valeur du champ bombActive de type boolean
     */
    public static boolean isBombActive() {
        return bombActive;
    }
    /**
     * Méthode qui permet de modifier le champ bombActive qui informe si la bombe est apparu ou non
     * @param bombActive un booleen qui est le nouveau bombActive
     */
    public static void setBombActive(boolean bombActive) {
        BFPhase1.bombActive = bombActive;
    }
    //!---------------Méthode de fonctionnement-------------------------------
    /**
     * Méthode qui gère le combat de boss et ses mécaniques
     * @param gc de type GraphicsContext qui permet de savoir sur quel GraphicsContext affiché les éléments
     * @param loop un entier qui est le nombre de tour de boucle actuel de la partie
     * @return true si le boss a été  battue
     */
    public static boolean bossFight(GraphicsContext gc, long loop, Balle balle, boolean isPaused){
        if(true){
            //Affichage
            //drawing(gc);
            //Test

            if(loop % 50 == 0){
                pro.circle(30, BreakOut.getScreenWidth()/2, BreakOut.getScreenHeight()/2);
                pro2.circle(15, BreakOut.getScreenWidth()/2, BreakOut.getScreenHeight()/2, 20);
            }
            for (int i = 0; i < Projectile.getAllProjectile().size(); i++) {
                Projectile pr = Projectile.getAllProjectile().get(i);
                if(pr != null){
                    if(i == 0){
                        System.out.println(pr.getPosX());
                    }
                    pr.draw(gc);
                    pr.move();
                    
                    if(pr.isOutOfScreen()){
                        pr.kill();
                    }
                }
            }

            if(!isPaused){
                if(!BreakOut.getInstance().getFinalFlash().isStart()){
                    //bomb(loop);
                }
                ai.moveAI(balle);
                balle.changeTrajectory(ai);
                if(boss.getHp() == 0){
                    return true;
                }
                if(subPhase != 4){
                    if(boss.isInvincible() && subPhase != 4){
                        changeSubPhase(loop);
                    }else{
                        subPhaseStop();
                    }
                }
            }
        }return false;
        
    }
    /**
     * Méthode qui gère les collisions avec le boss
     * @param balle de type Balle qui est la balle du jeu
     * @param finalFlash de type FinalFlash qui est le final flash
     */
    public static void handleCollision(Balle balle, FinalFlash finalFlash){
        boolean ff = false;
        if(BreakOut.isBossFight()){
            //Si la bombe touche la plateforme
            if(BFPhase1.getBomb().isCollide(BreakOut.getInstance().getPlat()) && !finalFlash.isStart()){
                BreakOut.getInstance().perteDeVies();
                BFPhase1.setBombActive(false);
                BFPhase1.getBomb().setPosY(-50);
            }
            //Collision avec le final flash
            if(finalFlash.isCollide(boss.getBottom())){ //Collision qu'avec le bas du boss sinon le final flash peut le one shot
                ff = true;
            }
            //Collision avec la balle
            if(balle.changeTrajectory(boss) || ff){
                //Diminution de la vie du boss
                if(!boss.isInvincible()){
                    boss.decrementHp();
                }
            }
        }
    }
    /**
     * Méthode qui 
     * @param loop un entier qui est le tour de boucle actuel de la partie
     */
    public static void changeSubPhase(long loop){
        for(Brick brick : bricks[(bricksRows - 1) - (subPhase - 1)]){
            if(brick != null && !brick.isDead()){
                return;
            }
        }subPhase++;
        boss.setInvincible(false);
        loopStart = loop;
        currentLoop = loop;
    }
    /**
     * Méthode qui permet après le délai de vulnérabilité du boss passé
     * de le rendre invincible de rendre les briques de l'étage inférieur cassable
     */
    public static void subPhaseStop(){
        currentLoop++;
        if(currentLoop == (duration + loopStart)){
            if(subPhase != 4){
                boss.setInvincible(true);
                stageUp();
            }
        }
    }
    /**
     * Méthode qui permet de rendre vincible les briques de l'étage inférieur
     */   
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
    /**
     * Méthode qui rénitialise le combat ou l'initialise
     */
    public static void reset(){
        boss.reset();
        bricksInit();
        subPhase = 1;
    }
    /**
     * Méthode qui permet de faire fonctionner la bombe
     * @param loop un entier qui est le tour de boucle actuel
     */
    private static void bomb(long loop){
        //On fait 'réapparaitre la bombe'
        if(loop % 500 == 0){
            bomb.setPosY(0 - bomb.getHeight());
            bomb.setPosX(rand.nextInt(BreakOut.getScreenWidth() - bomb.getWidth()));
            bombActive = true;
        }if(bombActive){
            //On la fait tomber
            bomb.setPosY(bomb.getPosY() + 3);
            if(bomb.getPosY() == BreakOut.getScreenHeight()){
                bombActive = false;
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
        int defaultX = boss.getWidth() + (Brick.getBrickWidth() * bricksCols/2) + Brick.getGap();
        x = defaultX;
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
            }x = defaultX;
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
        //boss.drawH(gc);
        boss.drawHealthBar(gc);
        //boss.draw(gc);
        ai.draw(gc);
        //ai.drawH(gc);
        if(bombActive){
            bomb.draw(gc);
        }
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
                    //bricks[i][j].drawH(gc);
                }
            }
        }
    }
}
