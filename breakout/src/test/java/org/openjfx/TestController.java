package org.openjfx;

import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openjfx.Multiplayer.Controller;
import org.openjfx.Multiplayer.MultiJoueur;

import static org.junit.jupiter.api.Assertions.*;

public class TestController {

    private Controller player1;
    private Controller player2;

    @BeforeEach
    public void setUp() {
        // Création d'instances
        player1 = new Controller(100, 100, 20, 80, "Player 1");
        player2 = new Controller(300, 100, 20, 80, "Player 2");
    }

    @Test
    public void testHandleKeyPressPlayer1() {
        // Simuler l'appui sur Z
        KeyEvent keyEventUp = new KeyEvent(KeyEvent.KEY_PRESSED, "", "", KeyCode.Z, false, false, false, false);
        player1.handleKeyPress(keyEventUp, true);
        assertTrue(player1.getUp(), "Player 1 devrait se déplacer vers le haut après avoir appuyé sur 'Z'");

        // Simulation du mouvement
        KeyEvent keyEventDown = new KeyEvent(KeyEvent.KEY_PRESSED, "", "", KeyCode.S, false, false, false, false);
        player1.handleKeyPress(keyEventDown, true);
        assertTrue(player1.getDown(), "Player 1 devrait se déplacer vers le bas après avoir appuyé sur 'S'");
    }

    @Test
    public void testHandleKeyReleasePlayer1() {
        // Simuler la relâche de Z
        KeyEvent keyEventUpRelease = new KeyEvent(KeyEvent.KEY_RELEASED, "", "", KeyCode.Z, false, false, false, false);
        player1.handleKeyRelease(keyEventUpRelease, true);
        assertFalse(player1.getUp(), "Player 1 ne devrait plus se déplacer vers le haut après avoir relâché 'Z'");

        // Simulation du mouvement
        KeyEvent keyEventDownRelease = new KeyEvent(KeyEvent.KEY_RELEASED, "", "", KeyCode.S, false, false, false,
                false);
        player1.handleKeyRelease(keyEventDownRelease, true);
        assertFalse(player1.getDown(), "Player 1 ne devrait plus se déplacer vers le bas après avoir relâché 'S'");
    }

    @Test
    public void testUpdatePosControllerUp() {
        // Simuler l'appui sur Z
        player1.handleKeyPress(new KeyEvent(KeyEvent.KEY_PRESSED, "", "", KeyCode.Z, false, false, false, false), true);

        // Mettre à jour la position et vérifier si la position a changé
        player1.updatePosController();
        assertEquals(98, player1.getPosY(),
                "La position Y de Player 1 devrait diminuer après un mouvement vers le haut");
    }

    @Test
    public void testUpdatePosControllerDown() {
        // Simuler l'appui sur S
        player1.handleKeyPress(new KeyEvent(KeyEvent.KEY_PRESSED, "", "", KeyCode.S, false, false, false, false), true);

        // Mettre à jour la position et vérifier si la position a changé
        player1.updatePosController();
        assertEquals(102, player1.getPosY(),
                "La position Y de Player 1 devrait augmenter après un mouvement vers le bas");
    }

    @Test
    public void testPositionBoundaryUp() {
        // Placer player1 près de la limite supérieure
        player1.setPosY(-player1.getHeight() / 4);

        // Simulation du mouvement
        player1.handleKeyPress(new KeyEvent(KeyEvent.KEY_PRESSED, "", "", KeyCode.Z, false, false, false, false), true);
        player1.updatePosController();

        assertEquals(-player1.getHeight() / 4, player1.getPosY(),
                "La position Y de Player 1 devrait être limitée à 0 en haut de l'écran");
    }

    @Test
    public void testPositionBoundaryDown() {
        // Placer player1 près de la limite inférieure
        player1.setPosY(MultiJoueur.getScreenHeight());

        // Simulation du mouvement
        player1.handleKeyPress(new KeyEvent(KeyEvent.KEY_PRESSED, "", "", KeyCode.S, false, false, false, false), true);
        player1.updatePosController();

        assertEquals(MultiJoueur.getScreenHeight(), player1.getPosY(),
                "La position Y de Player 1 devrait être limitée à la hauteur de l'écran en bas");
    }

    @Test
    public void testHandleKeyPressPlayer2() {
        // Simuler l'appui sur 'UP' pour player2
        KeyEvent keyEventUp = new KeyEvent(KeyEvent.KEY_PRESSED, "", "", KeyCode.UP, false, false, false, false);
        player2.handleKeyPress(keyEventUp, false);
        assertTrue(player2.getUp(), "Player 2 devrait se déplacer vers le haut après avoir appuyé sur 'UP'");

        // Simulation du mouvement
        KeyEvent keyEventDown = new KeyEvent(KeyEvent.KEY_PRESSED, "", "", KeyCode.DOWN, false, false, false, false);
        player2.handleKeyPress(keyEventDown, false);
        assertTrue(player2.getDown(), "Player 2 devrait se déplacer vers le bas après avoir appuyé sur 'DOWN'");
    }

    @Test
    public void testHandleKeyReleasePlayer2() {
        // Simuler la relâche de 'UP' pour player2
        KeyEvent keyEventUpRelease = new KeyEvent(KeyEvent.KEY_RELEASED, "", "", KeyCode.UP, false, false, false,
                false);
        player2.handleKeyRelease(keyEventUpRelease, false);
        assertFalse(player2.getUp(), "Player 2 ne devrait plus se déplacer vers le haut après avoir relâché 'UP'");

        // Simulation du mouvement
        KeyEvent keyEventDownRelease = new KeyEvent(KeyEvent.KEY_RELEASED, "", "", KeyCode.DOWN, false, false, false,
                false);
        player2.handleKeyRelease(keyEventDownRelease, false);
        assertFalse(player2.getDown(), "Player 2 ne devrait plus se déplacer vers le bas après avoir relâché 'DOWN'");
    }
}
