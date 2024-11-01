<<<<<<< HEAD
package org.openjfx.Sprites;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;

public class TestBalle {
    private Balle balle;
    private final int speed = 5;

    @BeforeEach
    public void setUp() {
        balle = new Balle(speed);
    }

    @AfterEach
    public void tearDown() {
        balle = null; // Libère la référence pour permettre le ramasse-miettes
    }

    @Test
    public void testInitialisationBalle() {
        assertEquals(speed, balle.getVx(), "La vitesse horizontale initiale est incorrecte.");
        assertEquals(speed, balle.getVy(), "La vitesse verticale initiale est incorrecte.");
        assertEquals(8, balle.getRad(), "Le rayon initial de la balle est incorrect.");
    }

    @Test
    public void testCollisionAvecRaquette() {
        Plateforme raquette = new Plateforme(200, 500, 100, 20);
        balle.setPosX(210);
        balle.setPosY(490);
        assertTrue(balle.checkCollisionWithRaquette(raquette), "La collision avec la raquette n'est pas détectée correctement.");
    }

    @Test
    public void testCollisionAvecBrique() {
        Brick brique = new Brick(100, 100, 50, 20);
        balle.setPosX(110);
        balle.setPosY(110);
        assertTrue(balle.isCollideWithBrick(brique), "La collision avec une brique n'est pas détectée correctement.");
    }

    @Test
    public void testChangerTrajectoireSurCollision() {
        Brick brique = new Brick(100, 100, 50, 20);
        balle.setVy(5);
        balle.changeTrajectory(brique);
        assertEquals(-5, balle.getVy(), "La trajectoire verticale après collision est incorrecte.");
    }

    @Test
    public void testCollisionAvecMurHorizontal() {
        balle.setPosX(0); // Position à gauche de l'écran
        assertTrue(balle.checkCollisionWithWallHori(BreakOut.getScreenWidth()), "La collision avec le mur horizontal n'est pas détectée.");
    }

    @Test
    public void testCollisionAvecMurVertical() {
        balle.setPosY(50); // Position proche du plafond
        assertTrue(balle.checkCollisionWithWallVerti(), "La collision avec le plafond n'est pas détectée.");
    }

    @Test
    public void testCollisionAvecLeSol() {
        Plateforme plateforme = new Plateforme(200, 600, 100, 20);
        balle.setPosY(610);
        assertTrue(balle.checkCollisionWiththeground(plateforme), "La collision avec le sol n'est pas détectée.");
    }

    @Test
    public void testRebondHorizontal() {
        balle.setVx(5);
        balle.reboundHorizontal();
        assertEquals(-5, balle.getVx(), "Le rebond horizontal n'est pas correct.");
    }

    @Test
    public void testRebondHorizontalGauche() {
        balle.setVx(5);
        balle.reboundHorizontalGauche();
        assertEquals(-5, balle.getVx(), "Le rebond vers la gauche n'est pas correct.");
    }

    @Test
    public void testRebondHorizontalDroite() {
        balle.setVx(-5);
        balle.reboundHorizontalDroite();
        assertEquals(5, balle.getVx(), "Le rebond vers la droite n'est pas correct.");
    }

    @Test
    public void testRebondVertical() {
        balle.setVy(5);
        balle.reboundVertical();
        assertEquals(-5, balle.getVy(), "Le rebond vertical n'est pas correct.");
    }

    @Test
    public void testMiseAJourPosition() {
        balle.setVx(3);
        balle.setVy(4);
        balle.updatePosition();
        assertEquals((BreakOut.getScreenWidth() / 2) + 3, balle.getPosX(), "La position X après mise à jour est incorrecte.");
        assertEquals((BreakOut.getScreenHeight() / 2) + 4, balle.getPosY(), "La position Y après mise à jour est incorrecte.");
    }

    @Test
    public void testReinitialisationPosition() {
        balle.setPosX(100);
        balle.setPosY(100);
        balle.resetPosition();
        assertEquals(BreakOut.getScreenWidth() / 2, balle.getPosX(), "La position X après réinitialisation est incorrecte.");
        assertEquals(BreakOut.getScreenHeight() / 2, balle.getPosY(), "La position Y après réinitialisation est incorrecte.");
    }

    @Test
    public void testDessinBalle() {
        Canvas canvas = new Canvas(800, 600);
        GraphicsContext gc = canvas.getGraphicsContext2D();
        try {
            balle.drawball(gc);
            System.out.println("Test de dessin de la balle réussi.");
        } catch (Exception e) {
            fail("Erreur lors du dessin de la balle : " + e.getMessage());
        }
    }
}
=======
// package org.openjfx.Tests;

// import org.junit.jupiter.api.BeforeEach;
// import org.junit.jupiter.api.Test;
// import org.openjfx.Sprites.Balle;
// import org.openjfx.Sprites.Brick;
// import org.openjfx.Sprites.Plateforme;

// import static org.junit.jupiter.api.Assertions.*;

// public class TestBalle {
// private Balle balle;
// private Plateforme plateforme;
// private Brick brique;

// @BeforeEach
// public void setUp() {
// // Initialisation d'une Balle avec une vitesse de 5
// balle = new Balle(5);
// // Initialisation d'une Plateforme
// plateforme = new Plateforme(200, 300, ""); // Position (200, 300), taille
// (100, 20)
// // Initialisation d'une Brique
// brique = new Brick(150, 150, 50, ""); // Position (150, 150), taille (50, 20)
// }

// @Test
// public void testCheckCollisionWithRaquette() {
// // Position de la balle dans la zone de collision avec la raquette
// balle.setPosX(250);
// balle.setPosY(310);

// assertTrue(balle.checkCollisionWithRaquette(plateforme), "La balle devrait
// toucher la raquette.");

// // Tester quand la balle ne touche pas la raquette
// balle.setPosY(350); // Position au-dessus de la raquette
// assertFalse(balle.checkCollisionWithRaquette(plateforme), "La balle ne
// devrait pas toucher la raquette.");
// }

// @Test
// public void testIsCollideWithBrick() {
// // Position de la balle pour qu'elle touche la brique
// balle.setPosX(175);
// balle.setPosY(160);

// assertTrue(balle.isCollideWithBrick(brique), "La balle devrait toucher la
// brique.");

// // Tester quand la balle ne touche pas la brique
// balle.setPosX(100); // Position éloignée de la brique
// assertFalse(balle.isCollideWithBrick(brique), "La balle ne devrait pas
// toucher la brique.");
// }

// @Test
// public void testChangeTrajectoryWithBrick() {
// // Position de la balle pour qu'elle touche la brique
// balle.setPosX(175);
// balle.setPosY(160);
// balle.changeTrajectory(brique);

// // Vérification que la vitesse horizontale de la balle a été inversée
// assertEquals(-5, balle.getVx(), "La vitesse horizontale devrait être
// inversée.");
// }

// @Test
// public void testChangeTrajectoryWithPlateforme() {
// // Position de la balle pour qu'elle touche la raquette
// balle.setPosX(250);
// balle.setPosY(290);
// balle.changeTrajectory(plateforme);

// // Vérification que la balle a changé de direction
// assertEquals(-5, balle.getVy(), "La vitesse verticale devrait être
// négative.");
// }

// @Test
// public void testCheckCollisionWithWallHori() {
// // Tester collision avec le mur gauche
// balle.setPosX(-1);
// assertTrue(balle.checkCollisionWithWallHori(800), "La balle devrait toucher
// le mur gauche.");

// // Tester collision avec le mur droit
// balle.setPosX(800);
// assertTrue(balle.checkCollisionWithWallHori(800), "La balle devrait toucher
// le mur droit.");

// // Tester sans collision
// balle.setPosX(400); // Position au centre
// assertFalse(balle.checkCollisionWithWallHori(800), "La balle ne devrait pas
// toucher un mur.");
// }

// @Test
// public void testCheckCollisionWithWallVerti() {
// // Tester collision avec le plafond
// balle.setPosY(-1);
// assertTrue(balle.checkCollisionWithWallVerti(), "La balle devrait toucher le
// plafond.");

// // Tester sans collision
// balle.setPosY(100); // Position au-dessus du plafond
// assertFalse(balle.checkCollisionWithWallVerti(), "La balle ne devrait pas
// toucher le plafond.");
// }

// @Test
// public void testReboundHorizontal() {
// balle.reboundHorizontal();
// assertEquals(-5, balle.getVx(), "La vitesse horizontale devrait être inversée
// après rebond.");
// }

// @Test
// public void testUpdatePosition() {
// balle.updatePosition();
// assertEquals(5, balle.getPosX(), "La position horizontale de la balle devrait
// être mise à jour.");
// assertEquals(5, balle.getPosY(), "La position verticale de la balle devrait
// être mise à jour.");
// }

// @Test
// public void testResetPosition() {
// balle.resetPosition();
// assertEquals(400, balle.getPosX(), "La position horizontale devrait être
// réinitialisée au centre.");
// assertEquals(300, balle.getPosY(), "La position verticale devrait être
// réinitialisée au centre.");
// }

// @Test
// public void testLimitSpeed_BelowVmin() {
// Balle balle = new Balle(0, 0, 1, 1); // Utilisez une balle dont la vitesse
// est en-dessous de vmin
// balle.limitSpeed();
// assertTrue(balle.getSpeed() >= balle.vmin, "La vitesse devrait augmenter pour
// atteindre vmin.");
// }

// @Test
// public void testLimitSpeed_AboveVmax() {
// Balle balle = new Balle(0, 0, 10, 10); // Utilisez une balle dont la vitesse
// est au-dessus de vmax
// balle.limitSpeed();
// assertTrue(balle.getSpeed() <= balle.vmax, "La vitesse devrait diminuer pour
// rester sous vmax.");
// }

// @Test
// public void testLimitSpeed_BetweenVminAndVmax() {
// Balle balle = new Balle(0, 0, 3, 4); // Une balle avec une vitesse correcte
// entre vmin et vmax
// double initialSpeed = balle.getSpeed();
// balle.limitSpeed();
// assertEquals(initialSpeed, balle.getSpeed(), "La vitesse ne devrait pas
// changer.");
// }

// }
>>>>>>> a281c1a1d294cdc6933061adc0070b2d4b9cd62d
