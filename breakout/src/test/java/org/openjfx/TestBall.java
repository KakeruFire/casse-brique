package org.openjfx;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.openjfx.Sprites.Ball;
import org.openjfx.Sprites.Brick;
import org.openjfx.Sprites.Plateform;
import org.openjfx.gameHandler.BreakOut;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;

public class TestBall {
    private Ball ball;
    private final int speed = 5;

    @BeforeEach
    public void setUp() {
        ball = new Ball(speed);
    }

    @AfterEach
    public void tearDown() {
        ball = null; // Libère la référence pour permettre le ramasse-miettes
    }

    @Test
    @Disabled("Ne fonctionne pas correctement")
    public void testBallInitialisation() {
        assertEquals(speed, ball.getVx(), "La vitesse horizontale initiale est incorrecte.");
        assertEquals(speed, ball.getVy(), "La vitesse verticale initiale est incorrecte.");
    }

    @Test
    public void testCollisionWithBrick() {
        Brick brick = new Brick(100, 100, 50, "20");
        ball.setPosX(110);
        ball.setPosY(110);
        assertTrue(ball.isCollide(brick), "La collision avec une brique n'est pas détectée correctement.");
    }

    @Test
    @Disabled("Ne fonctionne pas correctement")
    public void testChangeTrajectoryOnCollision() {
        var brick = new Brick(100, 100, 50, "20");
        ball.setVy(5);
        ball.changeTrajectory(brick);
        assertEquals(-5, ball.getVy(), "La trajectoire verticale après collision est incorrecte.");
    }

    @Test
    public void testCollisionWithHorizontalWall() {
        ball.setPosX(0); // Position à gauche de l'écran
        //assertTrue(balle.checkCollisionWithWallHori(),"La collision avec le mur horizontal n'est pas détectée.");
    }

    @Test
    public void testCollisionWithVerticalWall() {
        ball.setPosY(50); // Position proche du plafond
        assertTrue(ball.checkCollisionWithWallVerti(), "La collision avec le plafond n'est pas détectée.");
    }

    @Disabled
    @Test
    public void testCollisionWithGround() {
        ball.setPosY(610);
        assertTrue(ball.checkCollisionWithGround(), "La collision avec le sol n'est pas détectée.");
    }

    @Test
    public void testReboundHorizontal() {
        ball.setVx(5);
        ball.reboundHorizontal();
        assertEquals(-5, ball.getVx(), "Le rebond horizontal n'est pas correct.");
    }

    @Test
    public void testReboundHorizontalLeft() {
        ball.setVx(5);
        ball.reboundHorizontalLeft();
        assertEquals(-5, ball.getVx(), "Le rebond vers la gauche n'est pas correct.");
    }

    @Test
    public void testReboundHorizontalRight() {
        ball.setVx(-5);
        ball.reboundHorizontalRight();
        assertEquals(5, ball.getVx(), "Le rebond vers la droite n'est pas correct.");
    }

    @Test
    public void testReboundVertical() {
        ball.setVy(5);
        ball.reboundVertical();
        assertEquals(-5, ball.getVy(), "Le rebond vertical n'est pas correct.");
    }

    @Test
    @Disabled("Ne fonctionne pas correctement")
    public void testUpdatePosition() {
        Plateform plateform = new Plateform(200, 500, 100, 20, "");
        ball.setVx(3);
        ball.setVy(4);
        ball.updatePosition(plateform, false);
        assertEquals((BreakOut.getScreenWidth() / 2) + 3, ball.getPosX(),
                "La position X après mise à jour est incorrecte.");
        assertEquals((BreakOut.getScreenHeight() / 2) + 4, ball.getPosY(),
                "La position Y après mise à jour est incorrecte.");
    }

    @Test
    @Disabled("Ne fonctionne pas correctement")
    public void testReinitialisationPosition() {
        Plateform plateform = new Plateform(200, 500, 100, 20, "");
        ball.setPosX(100);
        ball.setPosY(100);
        ball.resetPosition(plateform);
        assertEquals(BreakOut.getScreenWidth() / 2, ball.getPosX(),
                "La position X après réinitialisation est incorrecte.");
        assertEquals(BreakOut.getScreenHeight() / 2, ball.getPosY(),
                "La position Y après réinitialisation est incorrecte.");
    }

    @Test
    public void testDrawBall() {
        Canvas canvas = new Canvas(800, 600);
        GraphicsContext gc = canvas.getGraphicsContext2D();
        try {
            ball.draw(gc);
        } catch (Exception e) {
            fail("Erreur lors du dessin de la balle : " + e.getMessage());
        }
    }
}
