package org.openjfx;

import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TestController{

    private Controller player1;
    private Controller player2;

    @BeforeEach
    public void setUp() {
        // Création d'instances de Controller avec des positions et tailles initiales
        player1 = new Controller(100, 100, 20, 80, "Player 1");
        player2 = new Controller(300, 100, 20, 80, "Player 2");
    }

    @Test
    public void testHandleKeyPressPlayer1() {
        // Simuler l'appui sur 'Z' pour player1 (mouvement vers le haut)
        KeyEvent keyEventUp = new KeyEvent(KeyEvent.KEY_PRESSED, "", "", KeyCode.Z, false, false, false, false);
        player1.handleKeyPress(keyEventUp, true);
        assertTrue(player1.getUp(), "Player 1 devrait se déplacer vers le haut après avoir appuyé sur 'Z'");

        // Simuler l'appui sur 'S' pour player1 (mouvement vers le bas)
        KeyEvent keyEventDown = new KeyEvent(KeyEvent.KEY_PRESSED, "", "", KeyCode.S, false, false, false, false);
        player1.handleKeyPress(keyEventDown, true);
        assertTrue(player1.getDown(), "Player 1 devrait se déplacer vers le bas après avoir appuyé sur 'S'");
    }

    @Test
    public void testHandleKeyReleasePlayer1() {
        // Simuler la relâche de 'Z' pour player1 (arrêter de se déplacer vers le haut)
        KeyEvent keyEventUpRelease = new KeyEvent(KeyEvent.KEY_RELEASED, "", "", KeyCode.Z, false, false, false, false);
        player1.handleKeyRelease(keyEventUpRelease, true);
        assertFalse(player1.getUp(), "Player 1 ne devrait plus se déplacer vers le haut après avoir relâché 'Z'");

        // Simuler la relâche de 'S' pour player1 (arrêter de se déplacer vers le bas)
        KeyEvent keyEventDownRelease = new KeyEvent(KeyEvent.KEY_RELEASED, "", "", KeyCode.S, false, false, false, false);
        player1.handleKeyRelease(keyEventDownRelease, true);
        assertFalse(player1.getDown(), "Player 1 ne devrait plus se déplacer vers le bas après avoir relâché 'S'");
    }

    @Test
    public void testUpdatePosControllerUp() {
        // Simuler l'appui sur 'Z' (mouvement vers le haut)
        player1.handleKeyPress(new KeyEvent(KeyEvent.KEY_PRESSED, "", "", KeyCode.Z, false, false, false, false), true);

        // Mettre à jour la position et vérifier si la position a changé
        player1.updatePosController();
        assertEquals(98, player1.getPosY(), "La position Y de Player 1 devrait diminuer après un mouvement vers le haut");
    }

    @Test
    public void testUpdatePosControllerDown() {
        // Simuler l'appui sur 'S' (mouvement vers le bas)
        player1.handleKeyPress(new KeyEvent(KeyEvent.KEY_PRESSED, "", "", KeyCode.S, false, false, false, false), true);

        // Mettre à jour la position et vérifier si la position a changé
        player1.updatePosController();
        assertEquals(102, player1.getPosY(), "La position Y de Player 1 devrait augmenter après un mouvement vers le bas");
    }

    @Test
    public void testPositionBoundaryUp() {
        // Placer player1 près de la limite supérieure
        player1.setPosY(-player1.getHeight()/4);

        // Simuler l'appui sur 'Z' pour se déplacer vers le haut, mais la position ne doit pas dépasser 0
        player1.handleKeyPress(new KeyEvent(KeyEvent.KEY_PRESSED, "", "", KeyCode.Z, false, false, false, false), true);
        player1.updatePosController();

        assertEquals(-player1.getHeight() / 4, player1.getPosY(), "La position Y de Player 1 devrait être limitée à 0 en haut de l'écran");
    }

    @Test
    public void testPositionBoundaryDown() {
        // Placer player1 près de la limite inférieure (en supposant que la hauteur de l'écran est de 600)
        player1.setPosY(MultiJoueur.getScreenHeight());

        // Simuler l'appui sur 'S' pour se déplacer vers le bas, mais la position ne doit pas dépasser la hauteur de l'écran
        player1.handleKeyPress(new KeyEvent(KeyEvent.KEY_PRESSED, "", "", KeyCode.S, false, false, false, false), true);
        player1.updatePosController();

        assertEquals(MultiJoueur.getScreenHeight(), player1.getPosY(), "La position Y de Player 1 devrait être limitée à la hauteur de l'écran en bas");
    }

    @Test
    public void testHandleKeyPressPlayer2() {
        // Simuler l'appui sur 'UP' pour player2 (mouvement vers le haut)
        KeyEvent keyEventUp = new KeyEvent(KeyEvent.KEY_PRESSED, "", "", KeyCode.UP, false, false, false, false);
        player2.handleKeyPress(keyEventUp, false);
        assertTrue(player2.getUp(), "Player 2 devrait se déplacer vers le haut après avoir appuyé sur 'UP'");

        // Simuler l'appui sur 'DOWN' pour player2 (mouvement vers le bas)
        KeyEvent keyEventDown = new KeyEvent(KeyEvent.KEY_PRESSED, "", "", KeyCode.DOWN, false, false, false, false);
        player2.handleKeyPress(keyEventDown, false);
        assertTrue(player2.getDown(), "Player 2 devrait se déplacer vers le bas après avoir appuyé sur 'DOWN'");
    }

    @Test
    public void testHandleKeyReleasePlayer2() {
        // Simuler la relâche de 'UP' pour player2 (arrêter de se déplacer vers le haut)
        KeyEvent keyEventUpRelease = new KeyEvent(KeyEvent.KEY_RELEASED, "", "", KeyCode.UP, false, false, false, false);
        player2.handleKeyRelease(keyEventUpRelease, false);
        assertFalse(player2.getUp(), "Player 2 ne devrait plus se déplacer vers le haut après avoir relâché 'UP'");

        // Simuler la relâche de 'DOWN' pour player2 (arrêter de se déplacer vers le bas)
        KeyEvent keyEventDownRelease = new KeyEvent(KeyEvent.KEY_RELEASED, "", "", KeyCode.DOWN, false, false, false, false);
        player2.handleKeyRelease(keyEventDownRelease, false);
        assertFalse(player2.getDown(), "Player 2 ne devrait plus se déplacer vers le bas après avoir relâché 'DOWN'");
    }
}
