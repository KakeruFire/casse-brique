package org.openjfx.Sprites;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openjfx.BreakOut;

public class TestBalle {

    private Balle balle;
    private Plateforme plateforme;

    @BeforeEach
    void setUp() {
        // Initialisation de la balle et de la plateforme
        Balle balle = new Balle(5); // vitesse initiale de 5
        Plateforme plateforme = new Plateforme(100, 400, ""); // position et taille de la plateforme
    }

    @Test
    void testGetVxVy() {
        assertEquals(5, balle.getVx());
        assertEquals(5, balle.getVy());
    }

    @Test
    void testSetVxVy() {
        balle.setVx(10);
        balle.setVy(15);
        assertEquals(10, balle.getVx());
        assertEquals(15, balle.getVy());
    }

    @Test
    void testCheckCollisionWithRaquette() {
        // Positionne la balle au-dessus de la raquette
        balle.setPosX(plateforme.getPosX() + plateforme.getWidth() / 2);
        balle.setPosY(plateforme.getPosY() - balle.getRad() - 1);
        assertTrue(balle.checkCollisionWithRaquette(plateforme));
    }

    @Test
    void testReboundHorizontal() {
        balle.setVx(5);
        balle.reboundHorizontal();
        assertEquals(-5, balle.getVx());
    }

    @Test
    void testReboundVertical() {
        balle.setVy(5);
        balle.reboundVertical();
        assertEquals(-5, balle.getVy());
    }

    @Test
    void testLimitSpeed() {
        balle.setVx(10);
        balle.setVy(10);
        balle.setVmax(7);
        balle.limitSpeed();

        int ballSpeed = (int) Math.sqrt(balle.getVy() * balle.getVy() + balle.getVx() * balle.getVx());
        assertTrue(ballSpeed <= 7);
    }

    @Test
    void testAdjustVy() {
        balle.setVy(0);
        balle.adjustVy();
        assertEquals(balle.getVmin(), balle.getVy());
    }

    @Test
    void testIsStuck() {
        Balle.setIsStuck(true);
        assertTrue(Balle.isStuck());

        Balle.setIsStuck(false);
        assertFalse(Balle.isStuck());
    }

    @Test
    void testRelease() {
        Balle.setIsStuck(true);
        Balle.release();
        assertFalse(Balle.isStuck());
    }
}
