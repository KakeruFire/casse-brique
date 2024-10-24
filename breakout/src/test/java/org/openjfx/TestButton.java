package org.openjfx;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;

public class TestButton {
    private Button button;
    private GraphicsContext gc;

    @BeforeEach
    public void setUp() {
        // Initialiser un bouton avec des coordonnées et des dimensions fictives pour les tests.
        button = new Button(100, 200, 150, 50);
        Canvas canvas = new Canvas(800, 600); // Taille fictive pour le test
        gc = canvas.getGraphicsContext2D();
    }

    @Test
    public void testDrawButton() {
        assertDoesNotThrow(() -> button.draw(gc, "Test", "#402E2A"), "Le bouton devrait se dessiner sans lancer d'exceptions.");
    }

    @Test
    public void testIsButtonClicked() {
        // Simuler un clic à l'intérieur du bouton.
        boolean result = button.isButtonClicked(120, 220); // Coordonnées fictives à l'intérieur du bouton
        assertTrue(result, "Le bouton devrait être détecté comme cliqué.");

        // Simuler un clic en dehors du bouton.
        result = button.isButtonClicked(50, 50); // Coordonnées fictives en dehors du bouton
        assertFalse(result, "Le bouton ne devrait pas être détecté comme cliqué.");
    }
}
