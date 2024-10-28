package org.openjfx.Tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openjfx.Sprites.Balle;
import org.openjfx.Sprites.Brick;
import org.openjfx.Sprites.Plateforme;

import static org.junit.jupiter.api.Assertions.*;

public class TestBalle {
    private Balle balle;
    private Plateforme plateforme;
    private Brick brique;

    @BeforeEach
    public void setUp() {
        // Initialisation d'une Balle avec une vitesse de 5
        balle = new Balle(5);
        // Initialisation d'une Plateforme
        plateforme = new Plateforme(200, 300, ""); // Position (200, 300), taille (100, 20)
        // Initialisation d'une Brique
        brique = new Brick(150, 150, 50, ""); // Position (150, 150), taille (50, 20)
    }

    @Test
    public void testCheckCollisionWithRaquette() {
        // Position de la balle dans la zone de collision avec la raquette
        balle.setPosX(250);
        balle.setPosY(310);

        assertTrue(balle.checkCollisionWithRaquette(plateforme), "La balle devrait toucher la raquette.");
        
        // Tester quand la balle ne touche pas la raquette
        balle.setPosY(350); // Position au-dessus de la raquette
        assertFalse(balle.checkCollisionWithRaquette(plateforme), "La balle ne devrait pas toucher la raquette.");
    }

    @Test
    public void testIsCollideWithBrick() {
        // Position de la balle pour qu'elle touche la brique
        balle.setPosX(175);
        balle.setPosY(160);

        assertTrue(balle.isCollideWithBrick(brique), "La balle devrait toucher la brique.");

        // Tester quand la balle ne touche pas la brique
        balle.setPosX(100); // Position éloignée de la brique
        assertFalse(balle.isCollideWithBrick(brique), "La balle ne devrait pas toucher la brique.");
    }

    @Test
    public void testChangeTrajectoryWithBrick() {
        // Position de la balle pour qu'elle touche la brique
        balle.setPosX(175);
        balle.setPosY(160);
        balle.changeTrajectory(brique);

        // Vérification que la vitesse horizontale de la balle a été inversée
        assertEquals(-5, balle.getVx(), "La vitesse horizontale devrait être inversée.");
    }

    @Test
    public void testChangeTrajectoryWithPlateforme() {
        // Position de la balle pour qu'elle touche la raquette
        balle.setPosX(250);
        balle.setPosY(290);
        balle.changeTrajectory(plateforme);

        // Vérification que la balle a changé de direction
        assertEquals(-5, balle.getVy(), "La vitesse verticale devrait être négative.");
    }

    @Test
    public void testCheckCollisionWithWallHori() {
        // Tester collision avec le mur gauche
        balle.setPosX(-1);
        assertTrue(balle.checkCollisionWithWallHori(800), "La balle devrait toucher le mur gauche.");

        // Tester collision avec le mur droit
        balle.setPosX(800);
        assertTrue(balle.checkCollisionWithWallHori(800), "La balle devrait toucher le mur droit.");
        
        // Tester sans collision
        balle.setPosX(400); // Position au centre
        assertFalse(balle.checkCollisionWithWallHori(800), "La balle ne devrait pas toucher un mur.");
    }

    @Test
    public void testCheckCollisionWithWallVerti() {
        // Tester collision avec le plafond
        balle.setPosY(-1);
        assertTrue(balle.checkCollisionWithWallVerti(), "La balle devrait toucher le plafond.");

        // Tester sans collision
        balle.setPosY(100); // Position au-dessus du plafond
        assertFalse(balle.checkCollisionWithWallVerti(), "La balle ne devrait pas toucher le plafond.");
    }

    @Test
    public void testReboundHorizontal() {
        balle.reboundHorizontal();
        assertEquals(-5, balle.getVx(), "La vitesse horizontale devrait être inversée après rebond.");
    }

    @Test
    public void testUpdatePosition() {
        balle.updatePosition();
        assertEquals(5, balle.getPosX(), "La position horizontale de la balle devrait être mise à jour.");
        assertEquals(5, balle.getPosY(), "La position verticale de la balle devrait être mise à jour.");
    }

    @Test
    public void testResetPosition() {
        balle.resetPosition();
        assertEquals(400, balle.getPosX(), "La position horizontale devrait être réinitialisée au centre.");
        assertEquals(300, balle.getPosY(), "La position verticale devrait être réinitialisée au centre.");
    }

    @Test
    public void testLimitSpeed_BelowVmin() {
        Balle balle = new Balle(0, 0, 1, 1); // Utilisez une balle dont la vitesse est en-dessous de vmin
        balle.limitSpeed();
        assertTrue(balle.getSpeed() >= balle.vmin, "La vitesse devrait augmenter pour atteindre vmin.");
    }

    @Test
    public void testLimitSpeed_AboveVmax() {
        Balle balle = new Balle(0, 0, 10, 10); // Utilisez une balle dont la vitesse est au-dessus de vmax
        balle.limitSpeed();
        assertTrue(balle.getSpeed() <= balle.vmax, "La vitesse devrait diminuer pour rester sous vmax.");
    }

    @Test
    public void testLimitSpeed_BetweenVminAndVmax() {
        Balle balle = new Balle(0, 0, 3, 4); // Une balle avec une vitesse correcte entre vmin et vmax
        double initialSpeed = balle.getSpeed();
        balle.limitSpeed();
        assertEquals(initialSpeed, balle.getSpeed(), "La vitesse ne devrait pas changer.");
    }

}
