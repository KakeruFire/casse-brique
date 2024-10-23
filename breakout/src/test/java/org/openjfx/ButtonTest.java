package org.openjfx;

import static org.junit.jupiter.api.Assertions.*;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import org.junit.jupiter.api.Test;

public class ButtonTest {

    @Test
    public void testIsButtonClicked() {
        // Création d'un bouton à une position précise
        Button button = new Button(100, 100, 200, 50);

        // Tests pour vérifier si le bouton est cliqué à l'intérieur de ses limites
        assertTrue(button.isButtonClicked(150, 125), "Le clic doit être détecté à l'intérieur du bouton.");
        assertTrue(button.isButtonClicked(100, 100), "Le clic doit être détecté sur le bord supérieur gauche du bouton.");
        assertTrue(button.isButtonClicked(300, 150), "Le clic doit être détecté sur le bord inférieur droit du bouton.");

        // Tests pour vérifier les clics en dehors des limites du bouton
        assertFalse(button.isButtonClicked(99, 100), "Le clic ne doit pas être détecté en dehors du bouton (gauche).");
        assertFalse(button.isButtonClicked(100, 99), "Le clic ne doit pas être détecté en dehors du bouton (haut).");
        assertFalse(button.isButtonClicked(301, 150), "Le clic ne doit pas être détecté en dehors du bouton (droite).");
        assertFalse(button.isButtonClicked(300, 151), "Le clic ne doit pas être détecté en dehors du bouton (bas).");
    }

    @Test
    public void testDrawButton() {
        // Création d'un bouton
        Button button = new Button(100, 100, 200, 50);
        
        // Création d'un Canvas pour simuler le contexte graphique
        Canvas canvas = new Canvas(400, 400);
        GraphicsContext gc = canvas.getGraphicsContext2D();

        // Appel de la méthode draw et vérification qu'il n'y a pas d'exceptions
        assertDoesNotThrow(() -> button.draw(gc, "Play"), "Le dessin du bouton ne doit pas générer d'exception.");
    }
}
