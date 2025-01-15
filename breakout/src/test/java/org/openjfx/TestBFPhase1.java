package org.openjfx;

import static org.junit.Assert.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.Test;
import org.junit.jupiter.api.BeforeEach;
import org.openjfx.gameHandler.BFPhase1;

public class TestBFPhase1 {
    // On ne peut pas tester les méthodes bossFight et handleCollision car il faut
    // jouer pour voir si ça marche
    // Et on ne peut pas tester bossFight car on ne peut pas ici lui donner de
    // GraphicsContext en paramètre
    @BeforeEach
    public void reset() {
        BFPhase1.reset();
        BFPhase1.bricksInit();
    }

    @Test
    public void testBrickInit() {
        BFPhase1.bricksInit();
        int normalBrick = 0; // pour compter les briques de 1 de résistances
        int unbreakable = 0; // Pour compter les briques incassable

        // On teste si les 2 premiers étages ne contiennent que 10 briques incassables
        // et rien d'autre
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < BFPhase1.getBrickscols(); j++) {
                if (BFPhase1.getBricks()[i][j] != null) {
                    // Si elle est incassable
                    assertTrue(BFPhase1.getBricks()[i][j].getResistance() == -1);
                    assertTrue(BFPhase1.getBricks()[i][j].isInvincible());
                    unbreakable++;
                }
            }
        }
        assertTrue(unbreakable == 10);
        // On teste si le dernier étages ne contient que 10 briques normales
        for (int i = 2; i < 3; i++) {
            for (int j = 0; j < BFPhase1.getBrickscols(); j++) {
                if (BFPhase1.getBricks()[i][j] != null) {
                    // Si elle a une de resistance et qu'elle n'est pas invincible
                    assertTrue(BFPhase1.getBricks()[i][j].getResistance() == 1);
                    assertFalse(BFPhase1.getBricks()[i][j].isInvincible());
                    normalBrick++;
                }
            }
        }
        assertTrue(normalBrick == 10);
    }

    @Test
    public void testSubPhaseStop() {
        // On simule l'appel à la méthode changeSubPhase
        BFPhase1.setLoopStart(10);
        BFPhase1.setCurrentLoop(10);
        BFPhase1.getBoss().setInvincible(false);
        // On test si le boss est redevenu invincible après 14.99 secondes
        for (int i = 0; i < BFPhase1.getDuration() - 1; i++) {
            BFPhase1.subPhaseStop();
            assertTrue(BFPhase1.getBoss().isInvincible() == false);
        }
        BFPhase1.subPhaseStop();
        assertTrue(BFPhase1.getBoss().isInvincible());
    }

    @Test
    public void testSubPhaseStop2() {
        // On teste le cas ou on a fait toute les sous-phases du combat
        BFPhase1.setSubPhase(4);
        BFPhase1.setLoopStart(1);
        BFPhase1.setCurrentLoop(1);
        BFPhase1.getBoss().setInvincible(false);

        for (int i = 0; i < 1500; i++) {
            BFPhase1.subPhaseStop();
            assertTrue(BFPhase1.getBoss().isInvincible() == false);
        }
    }

    @Test
    public void testStageUp() {
        BFPhase1.bricksInit();
        BFPhase1.setSubPhase(2);
        BFPhase1.stageUp();
        // On teste si le premier étage contient toujours des briques invincibles et si
        // le deuxième n'en contient plus
        int invincible = 0;
        int normalBrick = 0;
        for (int i = 0; i < BFPhase1.getBrickscols(); i++) {
            if (BFPhase1.getBricks()[0][i] != null) {
                assertTrue(BFPhase1.getBricks()[0][i].getResistance() == -1);
                assertTrue(BFPhase1.getBricks()[0][i].isInvincible());
                invincible++;
            }
        }
        assertTrue(invincible == 4);
        for (int i = 0; i < BFPhase1.getBrickscols(); i++) {
            if (BFPhase1.getBricks()[1][i] != null) {
                assertTrue(BFPhase1.getBricks()[1][i].getResistance() == 1);
                assertFalse(BFPhase1.getBricks()[1][i].isInvincible());
                normalBrick++;
            }
        }
        assertTrue(normalBrick == 6);
        BFPhase1.setSubPhase(3);
        BFPhase1.stageUp();
        normalBrick = 0;
        // On teste si le premier étage contient 4 briques de 1 de resistance et
        // cassable
        for (int i = 0; i < BFPhase1.getBrickscols(); i++) {
            if (BFPhase1.getBricks()[0][i] != null) {
                assertTrue(BFPhase1.getBricks()[0][i].getResistance() == 1);
                assertFalse(BFPhase1.getBricks()[0][i].isInvincible());
                normalBrick++;
            }
        }
        assertTrue(normalBrick == 4);

    }

    @Test
    public void testReset() {
        BFPhase1.bricksInit();
        // On teste si la méthode reset fais ce que l'on veut
        BFPhase1.getBoss().setHp(5);
        BFPhase1.getBoss().setInvincible(false);
        BFPhase1.setSubPhase(2);

        // On rend certaines briques nulles alors qu'elles ne sont pas censé l'être:
        BFPhase1.getBricks()[0][3] = null;
        BFPhase1.getBricks()[1][3] = null;

        BFPhase1.reset();
        assertTrue(BFPhase1.getBoss().isInvincible());
        assertTrue(BFPhase1.getBoss().getHp() == BFPhase1.getBoss().getHpMax());
        assertTrue(BFPhase1.getSubPhase() == 1);

        // On teste si BrickInit a bien été appelé:
        int normalBrick = 0; // pour compter les briques de 1 de résistances
        int unbreakable = 0; // Pour compter les briques incassable

        // On teste si les 2 premiers étages ne contiennent que 10 briques incassables
        // et rien d'autre
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < BFPhase1.getBrickscols(); j++) {
                if (BFPhase1.getBricks()[i][j] != null) {
                    // Si elle est incassable
                    assertTrue(BFPhase1.getBricks()[i][j].getResistance() == -1);
                    assertTrue(BFPhase1.getBricks()[i][j].isInvincible());
                    unbreakable++;
                }
            }
        }
        assertTrue(unbreakable == 10);
        // On teste si le dernier étages ne contient que 10 briques normales
        for (int i = 2; i < 3; i++) {
            for (int j = 0; j < BFPhase1.getBrickscols(); j++) {
                if (BFPhase1.getBricks()[i][j] != null) {
                    // Si elle a une de resistance et qu'elle n'est pas invincible
                    assertTrue(BFPhase1.getBricks()[i][j].getResistance() == 1);
                    assertFalse(BFPhase1.getBricks()[i][j].isInvincible());
                    normalBrick++;
                }
            }
        }
        assertTrue(normalBrick == 10);

    }

}
