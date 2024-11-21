package org.openjfx;


import org.junit.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.Assert.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.openjfx.Main.BreakOut;
import org.openjfx.Sprites.Brick;
import org.openjfx.Sprites.FinalFlash;
import org.openjfx.Sprites.Plateforme;
import org.openjfx.Sprites.ProgressBar;

import javafx.scene.input.KeyEvent;

public class TestFinalFlash {
    private Plateforme plateform = new Plateforme(10, 700, "");
    private FinalFlash finalFlash = new FinalFlash(plateform);
    private Brick brick = new Brick(10, 80, 1, "");
    private ProgressBar progress = new ProgressBar() ;


    @BeforeEach
    public void reset(){
        plateform = new Plateforme(10, 700, "");
        finalFlash = new FinalFlash(plateform);
        brick = new Brick(0, 80, 1, "");
        progress = new ProgressBar(); // Initialisation de la jauge
        progress.fill(); // On remplit la jauge pour simuler qu'elle est pleine
    }
    @Test
    public void testCPressed(){
        //Test pour voir si la méthode CPressed fonctionne:
        finalFlash.getHitbox().setPosY(200);
        finalFlash.getHitbox().setPosX(1000);
        progress.fill();

        assertFalse(finalFlash.isStart());
        assertTrue(finalFlash.isFinish());
        assertFalse(finalFlash.iskCPressed());

        //On test le cas ou aucune touche n'a été préssé:
        finalFlash.cPressed(null, plateform, progress);
        assertFalse(finalFlash.isStart());
        assertTrue(finalFlash.isFinish());
        assertFalse(finalFlash.iskCPressed());
        assertTrue(finalFlash.getStartPos() == 0);

        //On teste le cas si une autre touche que c a été préssé:
        finalFlash.cPressed(new KeyEvent(null, null, null, javafx.scene.input.KeyCode.D, false, false, false, false), plateform, progress);
        assertFalse(finalFlash.isStart());
        assertTrue(finalFlash.isFinish());
        assertFalse(finalFlash.iskCPressed());
        assertTrue(finalFlash.getStartPos() == 0);

        //On test le cas ou la bonne touche a été présssé:
        finalFlash.cPressed(new KeyEvent(null, null, null, javafx.scene.input.KeyCode.C, false, false, false, false), plateform,progress);
        assertTrue(finalFlash.isStart());
        assertTrue(!finalFlash.isFinish());
        assertTrue(finalFlash.getStartPos() == plateform.getPosX());

        //On vérifie si la positon de la hitbox du Final Flash s'est bien repositionné correctement:
        assertTrue(finalFlash.getHitbox().getPosX() == plateform.getPosX());
        assertTrue(finalFlash.getHitbox().getPosY() == (int) (finalFlash.getHeight()*1.5));

        assertTrue(finalFlash.iskCPressed());

    }
    @Test
    /**
     * Test pour voir si la méthode finalFlash fonctionne
     * Ici on suppose que le cut-in est fini.
     */
    public void TestsDuFinalFlash(){
        progress.fill();
        finalFlash.cPressed(new KeyEvent(null, null, null, javafx.scene.input.KeyCode.C, false, false, false, false), plateform, progress);
        int p = finalFlash.getHitbox().getPosY();
        int p2 = finalFlash.getHitbox().getPosX();
        finalFlash.setCutIn(true);
        finalFlash.resetFF();

        assertTrue(finalFlash.getHitbox().getPosY() != (p - finalFlash.getVy()));
        assertTrue(finalFlash.getHitbox().getPosX() == p2);

        finalFlash.finalFlash(progress);

        //On test si la hitbox s'est bien déplacé comme on le voulait:
        assertTrue(finalFlash.getHitbox().getPosY() == (p - finalFlash.getVy()));
        assertTrue(finalFlash.getHitbox().getPosX() == p2);

        //On teste si setIsFInish ne s'est pas vraiment activé:
        assertTrue(finalFlash.isStart());
        assertFalse(finalFlash.isFinish());
        assertTrue(finalFlash.iskCPressed());
        assertTrue(finalFlash.isCutIn());

        //On teste si le final flash est actif et qu'il n'y a pas de cut-in
        assertTrue(isFF());
        assertFalse(isCutIn());

        //On teste le cas contraire où setIsFinish doit s'activer:
        finalFlash.getHitbox().setPosY(-finalFlash.getVy());
        finalFlash.finalFlash(progress);

        assertFalse(finalFlash.isStart());
        assertTrue(finalFlash.isFinish());
        assertFalse(finalFlash.iskCPressed());
        assertFalse(finalFlash.isCutIn());

        //On teste si le cut-in a bien été remis
        assertFalse(isFF());
        assertTrue(isCutIn());

    }
    @Test
    public void testIsCollideWithBrick(){
        //On vérifie si isCollideWithBrick s'active bien quand il le faut
        //Inutile de vérifier si la collision est calculée correctement car cette vérification se fait déjà dans TestSprite
        finalFlash.getHitbox().setPosY(75);
        assertFalse(finalFlash.isCollide(brick));
        finalFlash.setFinish(false);
        finalFlash.setStart(true);
        assertTrue(finalFlash.isCollide(brick));
    }
    @Test
    //Cette méthode test si la méthode cutIn fonctionne
    public void testCutIn(){
        progress.fill();
         //On mime le fait qu'on ait activé correctement la méthode cPressed:
         finalFlash.cPressed(new KeyEvent(null, null, null, javafx.scene.input.KeyCode.C, false, false, false, false), plateform, progress);
         finalFlash.resetCutInPos();
         assertFalse(finalFlash.isCutIn());
         assertTrue(isCutIn());
         assertFalse(isFF());
         assertFalse(finalFlash.isCutIn());

         //Test:
        while(!finalFlash.isComplete() && !finalFlash.isCutIn()){
            finalFlash.finalFlash(progress);
            finalFlash.setCurrentFrame(finalFlash.getCurrentFrame() + 1);//On simule le fait que l'animation est jouée
            assertFalse(finalFlash.isCutIn());
            assertFalse(isFF());
            assertTrue(isCutIn());
        }
         finalFlash.finalFlash(progress);

         //Le cut-in doit être fini
         assertTrue(isFF()); //On teste si FF a été appelé ou non
         assertFalse(isCutIn());
         assertTrue(finalFlash.isCutIn());
    }
    /*
     * Informe si la méthode resetCutIn a été appelé ou non
     */
    public boolean isCutIn(){
        
        return finalFlash.getPosX() == 0 &&
        finalFlash.getWidth() == BreakOut.getScreenWidth() &&
        finalFlash.getHeight() == (407 * BreakOut.getScreenWidth()) / 847 &&
        finalFlash.getPosY() == BreakOut.getScreenHeight() / 2 - ((407 * BreakOut.getScreenWidth()) / 847)/2 ;

    }
    /*
     * Informe si la méthode resetFF a été appelé ou non
     */
    public boolean isFF(){
        return finalFlash.getPosX() == finalFlash.getStartPos() - 25
        && finalFlash.getPosY() == 50 && finalFlash.getWidth() == (int) ((Brick.getBrickWidth() * 1.5) * 1.5)
        && finalFlash.getHeight() == (int) (((591 * (Brick.getBrickWidth() * 1.5)) / 208) * 1.5);
    }
}
