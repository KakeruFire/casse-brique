package org.openjfx;

import java.awt.Canvas;

import static org.junit.Assert.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.Test;
import org.junit.jupiter.api.BeforeEach;
import org.openjfx.Main.BFPhase1;
import org.openjfx.Sprites.Brick;

public class TestBFPhase1 {
    //On ne peut pas tester les méthodes bossFight et handleCollision car il faut jouer pour voir si ça marche
    //Et on ne peut pas tester bossFight car on ne peut pas ici lui donner de GraphicsContext en paramètre
    @BeforeEach
    public void reset(){
        BFPhase1.reset();
    }
    @Test
    public void testBrickInit(){//TODO faire fonctionner le test
        int count = 0;
        int r = 0;
        for(Brick[] b : BFPhase1.getBricks()){
            for(Brick br : b){
                if(br != null){
                    count++;
                }r++;
            }
        }assertTrue(count == 20);//On vérifie si 20 briques ont été généré
    }
    @Test
    public void testSubPhaseStop(){
        //On simule l'appel à la méthode changeSubPhase
        BFPhase1.setLoopStart(10);
        BFPhase1.setCurrentLoop(10);
        BFPhase1.getBoss().setInvincible(false);
        BFPhase1.subPhaseStop();
        assertTrue(BFPhase1.getCurrentLoop() == 11);
        assertTrue(BFPhase1.getBoss().isInvincible() == false);
        //On test si le boss est redevenu invincible après 14.99 secondes
        for (int i = 0; i < 1498; i++) {
            BFPhase1.subPhaseStop();
            assertTrue(BFPhase1.getBoss().isInvincible() == false);
        }
        BFPhase1.subPhaseStop();
        assertTrue(BFPhase1.getBoss().isInvincible());
    }
    @Test
    public void testSubPhaseStop2(){
        //On teste le cas ou on a fait toute les sous-phases du combat
         //TODO faire la même si subphase = 4
    }
    @Test
    public void testStageUp(){
        //TODO
    }


}
