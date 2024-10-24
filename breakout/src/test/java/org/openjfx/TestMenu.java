package org.openjfx;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;

public class TestMenu {
    private Menu menu;
    private GraphicsContext gc;

    @BeforeEach
    public void setUp() {
        menu = new Menu();
        Canvas canvas = new Canvas(800, 600); // Taille fictive pour le test
        gc = canvas.getGraphicsContext2D();
    }

    @Test
    public void testDrawMenu() {
        assertDoesNotThrow(() -> menu.drawMenu(gc), "Le menu principal devrait se dessiner sans lancer d'exceptions.");
    }

    @Test
    public void testDrawWorldMenu() {
        assertDoesNotThrow(() -> menu.drawWorldMenu(gc), "Le menu des mondes devrait se dessiner sans lancer d'exceptions.");
    }

    @Test
    public void testDrawLvlMenu() {
        assertDoesNotThrow(() -> menu.drawLvlMenu(gc), "Le menu de sélection des niveaux devrait se dessiner sans lancer d'exceptions.");
    }

    @Test
    public void testRetourButtonClick() {
        // Simuler un clic sur le bouton "Retour"
        int result = menu.retour(15, 160); // Coordonnées fictives proches du bouton "Retour"
        assertEquals(1, result, "Le bouton 'Retour' devrait être détecté comme cliqué.");

        // Simuler un clic en dehors du bouton "Retour"
        result = menu.retour(500, 500); // Coordonnées fictives loin du bouton "Retour"
        assertEquals(0, result, "Le bouton 'Retour' ne devrait pas être détecté comme cliqué.");
    }
}
