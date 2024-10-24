package org.openjfx.Sprites;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestBalle {
    private Balle balle;
    private Plateforme plateforme;
    private Brick brique;

    @BeforeEach
    public void setUp() {
        balle = new Balle(5); // Initialisation de la balle avec une vitesse de 5
        plateforme = new Plateforme(100, 300, 80, 10); // Initialisation de la plateforme
        brique = new Brick(200, 200, 50, 20); // Initialisation d'une brique
    }

    @Test
    public void testInitialisationBalle() {
        assertEquals(5, balle.getVx(), "La vitesse horizontale devrait être initialisée à 5");
        assertEquals(5, balle.getVy(), "La vitesse verticale devrait être initialisée à 5");
        assertEquals(balle.getRad(), 10, "Le rayon de la balle devrait être 10");
    }

    @Test
    public void testCollisionAvecPlateforme() {
        balle.setPosX(120); // Position de la balle au-dessus de la plateforme
        balle.setPosY(290); // Juste au-dessus de la plateforme

        // Vérifier la collision et la réaction
        assertTrue(balle.checkCollisionWiththeground(plateforme), "La balle devrait toucher la plateforme");
        balle.reboundVertical(); // Simuler un rebond
        assertEquals(-5, balle.getVy(), "La vitesse verticale devrait être inversée après le rebond");
    }

    @Test
    public void testCollisionAvecBrique() {
        balle.setPosX(210); // Position de la balle pour toucher la brique
        balle.setPosY(210); // Position de la balle juste sur la brique

        assertTrue(balle.isCollideWithBrick(brique), "La balle devrait toucher la brique");
        balle.changeTrajectory(brique); // Changer la trajectoire
        assertEquals(-5, balle.getVx(), "La vitesse horizontale devrait être inversée après collision avec la brique");
    }

    @Test
    public void testRebondirAvecMurs() {
        balle.setPosX(390); // Position près du mur droit
        balle.setVy(0); // Pas de mouvement vertical

        // Vérifier la collision avec le mur
        assertTrue(balle.checkCollisionWithWallHori(400), "La balle devrait toucher le mur droit");
        balle.reboundHorizontal(); // Simuler un rebond
        assertEquals(-5, balle.getVx(), "La vitesse horizontale devrait être inversée après le rebond avec le mur");
    }

    @Test
    public void testResetPosition() {
        balle.setPosX(300);
        balle.setPosY(300);
        balle.resetPosition(); // Réinitialiser la position

        assertEquals(200, balle.getPosX(), "La position X devrait être réinitialisée au centre");
        assertEquals(200, balle.getPosY(), "La position Y devrait être réinitialisée au centre");
    }
}
