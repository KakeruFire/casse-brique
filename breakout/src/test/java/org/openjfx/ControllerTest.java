package org.openjfx.Multiplayer;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;

import org.openjfx.Multiplayer.Controller;
import org.openjfx.Sprites.Balle;
import org.openjfx.Sprites.Hitbox;

public class ControllerTest {

    private Controller controller;

    @BeforeEach
    void setUp() {
        controller = new Controller(100, 100, 50, 10, "Player1");
    }

    @Test
    void testHandleKeyPress_Player1() {
        KeyEvent pressUp = new KeyEvent(KeyEvent.KEY_PRESSED, "", "", KeyCode.Z, false, false, false, false);
        KeyEvent pressDown = new KeyEvent(KeyEvent.KEY_PRESSED, "", "", KeyCode.S, false, false, false, false);

        controller.handleKeyPress(pressUp, true);
        assertTrue(controller.getup());

        controller.handleKeyPress(pressDown, true);
        assertTrue(controller.getdown());
    }

    @Test
    void testHandleKeyPress_Player2() {
        KeyEvent pressUp = new KeyEvent(KeyEvent.KEY_PRESSED, "", "", KeyCode.UP, false, false, false, false);
        KeyEvent pressDown = new KeyEvent(KeyEvent.KEY_PRESSED, "", "", KeyCode.DOWN, false, false, false, false);

        controller.handleKeyPress(pressUp, false);
        assertTrue(controller.getup());

        controller.handleKeyPress(pressDown, false);
        assertTrue(controller.getdown());
    }

    @Test
    void testHandleKeyRelease_Player1() {
        KeyEvent releaseUp = new KeyEvent(KeyEvent.KEY_RELEASED, "", "", KeyCode.Z, false, false, false, false);
        KeyEvent releaseDown = new KeyEvent(KeyEvent.KEY_RELEASED, "", "", KeyCode.S, false, false, false, false);

        controller.handleKeyPress(new KeyEvent(KeyEvent.KEY_PRESSED, "", "", KeyCode.Z, false, false, false, false),
                true);
        controller.handleKeyRelease(releaseUp, true);
        assertFalse(controller.getup());

        controller.handleKeyPress(new KeyEvent(KeyEvent.KEY_PRESSED, "", "", KeyCode.S, false, false, false, false),
                true);
        controller.handleKeyRelease(releaseDown, true);
        assertFalse(controller.getdown());
    }

    @Test
    void testHandleKeyRelease_Player2() {
        KeyEvent releaseUp = new KeyEvent(KeyEvent.KEY_RELEASED, "", "", KeyCode.UP, false, false, false, false);
        KeyEvent releaseDown = new KeyEvent(KeyEvent.KEY_RELEASED, "", "", KeyCode.DOWN, false, false, false, false);

        controller.handleKeyPress(new KeyEvent(KeyEvent.KEY_PRESSED, "", "", KeyCode.UP, false, false, false, false),
                false);
        controller.handleKeyRelease(releaseUp, false);
        assertFalse(controller.getup());

        controller.handleKeyPress(new KeyEvent(KeyEvent.KEY_PRESSED, "", "", KeyCode.DOWN, false, false, false, false),
                false);
        controller.handleKeyRelease(releaseDown, false);
        assertFalse(controller.getdown());
    }

    @Test
    void testUpdatePosController() {
        controller.handleKeyPress(new KeyEvent(KeyEvent.KEY_PRESSED, "", "", KeyCode.Z, false, false, false, false),
                true);
        double initialY = controller.getPosY();
        controller.updatePosController();
        assertEquals(initialY - Controller.getSpeed(), controller.getPosY());

        controller.handleKeyRelease(new KeyEvent(KeyEvent.KEY_RELEASED, "", "", KeyCode.Z, false, false, false, false),
                true);
        controller.handleKeyPress(new KeyEvent(KeyEvent.KEY_PRESSED, "", "", KeyCode.S, false, false, false, false),
                true);
        controller.updatePosController();
        assertEquals(initialY, controller.getPosY());
    }

    @Test
    void testCollision() {
        Balle balle = Mockito.mock(Balle.class);
        Hitbox balleHitbox = new Hitbox(105, 105, 10, 10);
        Mockito.when(balle.getHitbox()).thenReturn(balleHitbox);
        Mockito.when(balle.isCollide(Mockito.any())).thenReturn(true);

        controller.collision(balle);

        Mockito.verify(balle, Mockito.atLeastOnce()).reverseVx();
        Mockito.verify(balle, Mockito.atLeastOnce()).setVy(Mockito.anyInt());
    }
}
