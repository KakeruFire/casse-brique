package org.openjfx.IA;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import org.openjfx.IA.IAPlateforme;
import org.openjfx.Sprites.Balle;


public class TestIAPlateforme {

    private IAPlateforme iaPlateforme;
    private Balle balle;
    private int speed = 3;

    @BeforeEach
    void setUp() {
        iaPlateforme = new IAPlateforme(100, 10,"plateforme.png");
        balle = new Balle(speed); // Position initiale et rayon de la balle
    }

    @Test
    void testInitialisationIAPlateforme() {
        assertNotNull(iaPlateforme, "IAPlateforme ne devrait pas être null après l'initialisation.");
        assertEquals(1024 / 2, iaPlateforme.getPosX(), "La position X initiale de la plateforme doit être centrée.");
        assertEquals(768 / 2, iaPlateforme.getPosY(), "La position Y initiale de la plateforme doit être centrée.");
    }

    @Test
    void testMoveAIApprocheBalle() {
        balle.setPosX(150);
        balle.setPosY(400);

        double initialPosX = iaPlateforme.getPosX();
        iaPlateforme.moveAI(balle);

        assertNotEquals(initialPosX, iaPlateforme.getPosX(), "La position X de la plateforme IA devrait changer en fonction de la position de la balle.");
    }

    @Test
    void testMoveAIEviteBalle() {
        balle.setPosX(iaPlateforme.getPosX() + 10);
        balle.setPosY(iaPlateforme.getPosY() - 50); // Balle au-dessus de la plateforme

        double initialPosX = iaPlateforme.getPosX();
        iaPlateforme.moveAI(balle);

        assertNotEquals(initialPosX, iaPlateforme.getPosX(), "La plateforme IA devrait bouger pour éviter la balle.");
    }

    @Test
    void testMoveIAXDecisionPositive() {
        balle.setPosX(iaPlateforme.getPosX() + 20);
        balle.setPosY(iaPlateforme.getPosY() + 20);

        double initialPosX = iaPlateforme.getPosX();
        iaPlateforme.moveAI(balle);

        assertNotEquals(initialPosX, iaPlateforme.getPosX(), "La méthode moveIAX devrait ajuster la position X de la plateforme.");
    }

    @Test
    void testMoveIAYRecentrePlatforme() {
        balle.setPosX(200);
        balle.setPosY(iaPlateforme.getPosY() - 200); // Balle éloignée en hauteur

        double initialPosX = iaPlateforme.getPosX();
        iaPlateforme.moveAI(balle);

        assertTrue(iaPlateforme.getPosX() != initialPosX, "La méthode moveIAY devrait recentrer la plateforme si la balle n'est pas une menace immédiate.");
    }

    @Test
    void testMoveCPAvecDelai() {
        balle.setPosX(300);
        balle.setPosY(400);

        double initialPosX = iaPlateforme.getPosX();
        iaPlateforme.moveCP(balle,2); // Déplacement avec délai actif

        assertEquals(initialPosX, iaPlateforme.getPosX(), 
            "La position X ne doit pas changer si le délai n'est pas écoulé.");
    }
}
