package org.openjfx;


import org.junit.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.Assert.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.openjfx.Sprites.FinalFlash;
import org.openjfx.Sprites.Plateforme;

import javafx.scene.input.KeyEvent;

public class TestFinalFlash {
    private Plateforme plateform = new Plateforme(10, 700, "");
    private FinalFlash finalFlash = new FinalFlash(plateform);
    @BeforeEach
    public void reset(){
        plateform = new Plateforme(10, 700, "");
        finalFlash = new FinalFlash(plateform);
    }
    @Test
    public void testCPressed(){
        //Test pour voir si la méthode CPressed fonctionne
        finalFlash.getHitbox().setPosY(200);
        finalFlash.getHitbox().setPosX(1000);

        assertFalse(finalFlash.isStart());
        assertTrue(finalFlash.isFinish());
        assertFalse(finalFlash.iskCPressed());
        //TODO tester que si la touche n'a pas été préssé les trucs sont faux
        finalFlash.cPressed(new KeyEvent(null, null, null, javafx.scene.input.KeyCode.C, false, false, false, false), plateform);
        assertTrue(finalFlash.isStart());
        assertTrue(!finalFlash.isFinish());

        //On vérifie si la positon de la hitbox du Final Flash s'est bien repositionné correctement
        assertTrue(finalFlash.getHitbox().getPosX() == ((plateform.getPosX() + plateform.getWidth()/2) - finalFlash.getHitbox().getWidth()));
        assertTrue(finalFlash.getHitbox().getPosY() == (plateform.getPosY() - finalFlash.getHitbox().getHeight()));

        assertTrue(finalFlash.iskCPressed());

    }
    @Test
    public void TestFinalFlash(){
        finalFlash.setStart(true);
        finalFlash.finalFlash(plateform);
        //TODO tester setIsFInish aussi

    }
}
