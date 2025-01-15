package org.openjfx.IA;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import org.openjfx.Sprites.Ball;


public class TestIAPlateform {

    private IAPlateform iaPlateform;
    private Ball ball;
    private int speed = 3;

    @BeforeEach
    void setUp() {
        iaPlateform = new IAPlateform(100, 10,"plateforme.png");
        ball = new Ball(speed); // Position initiale et rayon de la balle
    }

    @Test
    void testInitialisationIAPlateforme() {
        assertNotNull(iaPlateform, "IAPlateforme ne devrait pas être null après l'initialisation.");
        assertEquals(1024 / 2, iaPlateform.getPosX(), "La position X initiale de la plateforme doit être centrée.");
        assertEquals(768 / 2, iaPlateform.getPosY(), "La position Y initiale de la plateforme doit être centrée.");
    }

    @Test
    void testMoveAIEncounterBall() {
        ball.setPosX(150);
        ball.setPosY(400);

        double initialPosX = iaPlateform.getPosX();
        iaPlateform.moveIA(ball);

        assertNotEquals(initialPosX, iaPlateform.getPosX(), "La position X de la plateforme IA devrait changer en fonction de la position de la balle.");
    }

    @Test
    void testMoveAIDodgeBall() {
        ball.setPosX(iaPlateform.getPosX() + 10);
        ball.setPosY(iaPlateform.getPosY() - 50); // Balle au-dessus de la plateforme

        double initialPosX = iaPlateform.getPosX();
        iaPlateform.moveIA(ball);

        assertNotEquals(initialPosX, iaPlateform.getPosX(), "La plateforme IA devrait bouger pour éviter la balle.");
    }

    @Test
    void testMoveIAXPositiveDecision() {
        ball.setPosX(iaPlateform.getPosX() + 20);
        ball.setPosY(iaPlateform.getPosY() + 20);

        double initialPosX = iaPlateform.getPosX();
        iaPlateform.moveIA(ball);

        assertNotEquals(initialPosX, iaPlateform.getPosX(), "La méthode moveIAX devrait ajuster la position X de la plateforme.");
    }

    @Test
    void testMoveIAYRefocusPlateform() {
        ball.setPosX(200);
        ball.setPosY(iaPlateform.getPosY() - 200); // Balle éloignée en hauteur

        double initialPosX = iaPlateform.getPosX();
        iaPlateform.moveIA(ball);

        assertTrue(iaPlateform.getPosX() != initialPosX, "La méthode moveIAY devrait recentrer la plateforme si la balle n'est pas une menace immédiate.");
    }

    @Test
    void testMoveCPWithDelay() {
        ball.setPosX(300);
        ball.setPosY(400);

        double initialPosX = iaPlateform.getPosX();
        iaPlateform.moveCP(ball,2); // Déplacement avec délai actif

        assertEquals(initialPosX, iaPlateform.getPosX(), 
            "La position X ne doit pas changer si le délai n'est pas écoulé.");
    }
}
