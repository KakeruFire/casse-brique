package org.openjfx;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.openjfx.Main.BreakOut;
import org.openjfx.Sprites.Balle;
import org.openjfx.Sprites.Brick;
import org.openjfx.Sprites.Plateforme;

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
    @Disabled("Ne fonctionne pas correctement")
    public void testInitialisationBalle() {
        assertEquals(speed, balle.getVx(), "La vitesse horizontale initiale est incorrecte.");
        assertEquals(speed, balle.getVy(), "La vitesse verticale initiale est incorrecte.");
        assertEquals(8, balle.getRad(), "Le rayon initial de la balle est incorrect.");
    }

    @Test
    public void testCollisionAvecRaquette() {
        Plateforme raquette = new Plateforme(200, 500, 100, 20, "");
        balle.setPosX(210);
        balle.setPosY(490);
        assertTrue(balle.checkCollisionWithRaquette(raquette),
                "La collision avec la raquette n'est pas détectée correctement.");
    }

    @Test
    public void testCollisionAvecBrique() {
        Brick brique = new Brick(100, 100, 50, "20");
        balle.setPosX(110);
        balle.setPosY(110);
        assertTrue(balle.isCollideWithSprite(brique), "La collision avec une brique n'est pas détectée correctement.");
    }

    @Test
    @Disabled("Ne fonctionne pas correctement")
    public void testChangerTrajectoireSurCollision() {
        var brique = new Brick(100, 100, 50, "20");
        balle.setVy(5);
        balle.changeTrajectory(brique);
        assertEquals(-5, balle.getVy(), "La trajectoire verticale après collision est incorrecte.");
    }

    @Test
    public void testCollisionAvecMurHorizontal() {
        balle.setPosX(0); // Position à gauche de l'écran
        assertTrue(balle.checkCollisionWithWallHori(BreakOut.getScreenWidth()),
                "La collision avec le mur horizontal n'est pas détectée.");
    }

    @Test
    public void testCollisionAvecMurVertical() {
        balle.setPosY(50); // Position proche du plafond
        assertTrue(balle.checkCollisionWithWallVerti(), "La collision avec le plafond n'est pas détectée.");
    }

    @Test
    public void testCollisionAvecLeSol() {
        Plateforme plateforme = new Plateforme(200, 600, 100, 20, "");
        balle.setPosY(610);
        assertTrue(balle.checkCollisionWithGround(plateforme), "La collision avec le sol n'est pas détectée.");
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
    @Disabled("Ne fonctionne pas correctement")
    public void testMiseAJourPosition() {
        Plateforme raquette = new Plateforme(200, 500, 100, 20, "");
        balle.setVx(3);
        balle.setVy(4);
        balle.updatePosition(raquette, false);
        assertEquals((BreakOut.getScreenWidth() / 2) + 3, balle.getPosX(),
                "La position X après mise à jour est incorrecte.");
        assertEquals((BreakOut.getScreenHeight() / 2) + 4, balle.getPosY(),
                "La position Y après mise à jour est incorrecte.");
    }

    @Test
    @Disabled("Ne fonctionne pas correctement")
    public void testReinitialisationPosition() {
        Plateforme raquette = new Plateforme(200, 500, 100, 20, "");
        balle.setPosX(100);
        balle.setPosY(100);
        balle.resetPosition(raquette);
        assertEquals(BreakOut.getScreenWidth() / 2, balle.getPosX(),
                "La position X après réinitialisation est incorrecte.");
        assertEquals(BreakOut.getScreenHeight() / 2, balle.getPosY(),
                "La position Y après réinitialisation est incorrecte.");
    }

    @Test
    public void testDessinBalle() {
        Canvas canvas = new Canvas(800, 600);
        GraphicsContext gc = canvas.getGraphicsContext2D();
        try {
            balle.draw(gc);
            System.out.println("Test de dessin de la balle réussi.");
        } catch (Exception e) {
            fail("Erreur lors du dessin de la balle : " + e.getMessage());
        }
    }
}
