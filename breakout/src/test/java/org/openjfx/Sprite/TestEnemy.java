package org.openjfx.Sprite;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openjfx.bossfight.Enemy;
import org.openjfx.gameHandler.BreakOut;

/**
 * Classe TestEnemy qui sert principalement à savoir si un ennemi est bien descendu après l'appel de la méthode {@code moveDown()} 
 * et s'il n'est pas en dehors de la fenêtre de jeu.
 */
public class TestEnemy {

    private Enemy enemy;

    /**
     * Le SetUp avant chaque test.
     */
    @BeforeEach
    public void setUp(){
        // Initialisation de valeurs utiles pour l'affichage
        BreakOut.setIsPaused(false);

        // Initialisation d'un ennemi
        enemy = new Enemy(100, 100, 50, 50, "enemy.png", 2);

        // Enlever tous les ennemis en trop
        Enemy.getAllEnemies().clear();
    }

    /**
     * Teste si l'ennemi descend bien comme il faut.
     */
    @Test
    public void testMoveDown(){
        enemy.moveDown();
        assertEquals(102, enemy.getPosY());
    }

    /**
     * Teste si l'ennemi est en dehors de l'écran.
     */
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
