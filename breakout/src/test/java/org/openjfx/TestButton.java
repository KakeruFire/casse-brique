package org.openjfx;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class TestButton {
    private Button button;
    private GraphicsContext gc; // Contexte graphique simulé pour les tests

    // Cette méthode est utilisée pour initialiser JavaFX
    @BeforeAll
    public static void initJavaFX() {
        new JFXPanel(); // Nécessaire pour démarrer le système JavaFX
    }

    @BeforeEach
    public void setUp() {
        button = new Button(100, 150, 200, 50); // Position et dimensions du bouton
        gc = new TestGraphicsContext(); // Utilisation d'une classe de test personnalisée
    }

    @AfterEach
    public void tearDown() {
        button = null;
        gc = null;
    }

    @Test
    public void testDrawButtonWithoutImage() {
        // Vérifie que le bouton est dessiné correctement sans image
        button.draw(gc, "Jouer", "#402E2A");
        assertTrue(gc.isRectFilled()); // Vérifie que le rectangle a été dessiné
        assertTrue(gc.isTextDrawn("Jouer")); // Vérifie que le texte "Jouer" a été dessiné
    }

    @Test
    public void testIsButtonClicked() {
        // Vérifie si le bouton est cliqué à l'intérieur des limites
        assertTrue(button.isButtonClicked(150, 175)); // Doit être cliqué
        assertFalse(button.isButtonClicked(50, 175));  // En dehors à gauche
        assertFalse(button.isButtonClicked(150, 100));  // En dehors en haut
        assertFalse(button.isButtonClicked(300, 175));  // En dehors à droite
        assertFalse(button.isButtonClicked(150, 250));  // En dehors en bas
    }
}
