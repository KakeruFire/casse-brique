package org.openjfx;

import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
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
        // Simuler l'appui sur Q pour se déplacer à gauche
        KeyEvent keyEventLeft = new KeyEvent(KeyEvent.KEY_PRESSED, "", "", KeyCode.Q, false, false, false, false);
        player1.handleKeyPress(keyEventLeft, true);
        assertTrue(player1.getLeft(), "Player 1 devrait se déplacer à gauche après avoir appuyé sur 'Q'");

        // Simulation du mouvement à droite
        KeyEvent keyEventRight = new KeyEvent(KeyEvent.KEY_PRESSED, "", "", KeyCode.D, false, false, false, false);
        player1.handleKeyPress(keyEventRight, true);
        assertTrue(player1.getRight(), "Player 1 devrait se déplacer à droite après avoir appuyé sur 'D'");
    }

    @Test
    public void testHandleKeyReleasePlayer1() {
        // Simuler la relâche de Q
        KeyEvent keyEventLeftRelease = new KeyEvent(KeyEvent.KEY_RELEASED, "", "", KeyCode.Q, false, false, false, false);
        player1.handleKeyRelease(keyEventLeftRelease, true);
        assertFalse(player1.getLeft(), "Player 1 ne devrait plus se déplacer à gauche après avoir relâché 'Q'");

        // Simulation de la relâche de D
        KeyEvent keyEventRightRelease = new KeyEvent(KeyEvent.KEY_RELEASED, "", "", KeyCode.D, false, false, false, false);
        player1.handleKeyRelease(keyEventRightRelease, true);
        assertFalse(player1.getRight(), "Player 1 ne devrait plus se déplacer à droite après avoir relâché 'D'");
    }

    @Test
    public void testUpdatePosControllerLeft() {
        // Simuler l'appui sur Q
        player1.handleKeyPress(new KeyEvent(KeyEvent.KEY_PRESSED, "", "", KeyCode.Q, false, false, false, false), true);

        // Mettre à jour la position et vérifier si la position a changé
        player1.updatePosController();
        assertEquals(98, player1.getPosX(), "La position X de Player 1 devrait diminuer après un mouvement à gauche");
    }

    @Test
    public void testUpdatePosControllerRight() {
        // Simuler l'appui sur D
        player1.handleKeyPress(new KeyEvent(KeyEvent.KEY_PRESSED, "", "", KeyCode.D, false, false, false, false), true);

        // Mettre à jour la position et vérifier si la position a changé
        player1.updatePosController();
        assertEquals(102, player1.getPosX(), "La position X de Player 1 devrait augmenter après un mouvement à droite");
    }

    @Test
    public void testPositionBoundaryLeft() {
        // Placer player1 près de la limite gauche
        player1.setPosX(-player1.getWidth()/4);

        //Simulation du mouvement à gauche
        player1.handleKeyPress(new KeyEvent(KeyEvent.KEY_PRESSED, "", "", KeyCode.Q, false, false, false, false), true);
        player1.updatePosController();

        assertEquals(-player1.getWidth()/4, player1.getPosX(), "La position X de Player 1 devrait être limitée à 0 à gauche de l'écran");
    }

    @Test
    public void testPositionBoundaryRight() {
        // Placer player1 près de la limite droite
        player1.setPosX(MultiJoueur.getScreenWidth());

        // Simulation du mouvement à droite
        player1.handleKeyPress(new KeyEvent(KeyEvent.KEY_PRESSED, "", "", KeyCode.D, false, false, false, false), true);
        player1.updatePosController();

        assertEquals(MultiJoueur.getScreenWidth(), player1.getPosX(), "La position X de Player 1 devrait être limitée à la largeur de l'écran à droite");
    }

    @Test
    public void testHandleKeyPressPlayer2() {
        // Simuler l'appui sur LEFT pour player2
        KeyEvent keyEventLeft = new KeyEvent(KeyEvent.KEY_PRESSED, "", "", KeyCode.LEFT, false, false, false, false);
        player2.handleKeyPress(keyEventLeft, false);
        assertTrue(player2.getLeft(), "Player 2 devrait se déplacer à gauche après avoir appuyé sur 'LEFT'");

        // Simulation du mouvement à droite
        KeyEvent keyEventRight = new KeyEvent(KeyEvent.KEY_PRESSED, "", "", KeyCode.RIGHT, false, false, false, false);
        player2.handleKeyPress(keyEventRight, false);
        assertTrue(player2.getRight(), "Player 2 devrait se déplacer à droite après avoir appuyé sur 'RIGHT'");
    }

    @Test
    public void testHandleKeyReleasePlayer2() {
        // Simuler la relâche de LEFT pour player2
        KeyEvent keyEventLeftRelease = new KeyEvent(KeyEvent.KEY_RELEASED, "", "", KeyCode.LEFT, false, false, false, false);
        player2.handleKeyRelease(keyEventLeftRelease, false);
        assertFalse(player2.getLeft(), "Player 2 ne devrait plus se déplacer à gauche après avoir relâché 'LEFT'");

        // Simulation de la relâche de RIGHT
        KeyEvent keyEventRightRelease = new KeyEvent(KeyEvent.KEY_RELEASED, "", "", KeyCode.RIGHT, false, false, false, false);
        player2.handleKeyRelease(keyEventRightRelease, false);
        assertFalse(player2.getRight(), "Player 2 ne devrait plus se déplacer à droite après avoir relâché 'RIGHT'");
    }
}
