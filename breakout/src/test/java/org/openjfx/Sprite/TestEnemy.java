package org.openjfx.Sprite;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openjfx.Phase2.Enemy;
import org.openjfx.gameHandler.BreakOut;

public class TestEnemy {

    private Enemy enemy;

    @BeforeEach
    public void setUp(){
        // Initialisation de valeurs utiles pour l'affichage
        BreakOut.setIsPaused(false);

        // Initialisation d'un ennemi
        enemy = new Enemy(100, 100, 50, 50, "enemy.png", 2);

        // Enlever tous les ennemis en trop
        Enemy.getAllEnemies().clear();
    }

    @Test
    public void testMoveDown(){
        enemy.moveDown();
        assertEquals(102, enemy.getPosY());
    }

    @Test
    public void testIsOutOfScreen(){
        // * Test en dehors de l'écran de jeu
        // A gauche 
        enemy.setPosX(-10);
        assertTrue(enemy.isOutOfScreen());

        // A droite
        enemy.setPosX(1100);
        assertTrue(enemy.isOutOfScreen());

        // En Bas
        enemy.setPosY(800);
        assertTrue(enemy.isOutOfScreen());
    }
}
