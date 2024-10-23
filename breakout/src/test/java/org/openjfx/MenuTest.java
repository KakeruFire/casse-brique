package org.openjfx;

import static org.junit.jupiter.api.Assertions.*;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import org.junit.jupiter.api.Test;

public class MenuTest {

    @Test
    public void testDrawMenu() {
        // Création du Menu
        Menu menu = new Menu();
        
        // Création d'un Canvas pour simuler le contexte graphique
        Canvas canvas = new Canvas(800, 600);
        GraphicsContext gc = canvas.getGraphicsContext2D();
        
        // Test de la méthode drawMenu
        assertDoesNotThrow(() -> menu.drawMenu(gc), "La méthode drawMenu ne doit pas générer d'exception.");
    }

    @Test
    public void testDrawWorldMenu() {
        // Création du Menu
        Menu menu = new Menu();
        
        // Création d'un Canvas pour simuler le contexte graphique
        Canvas canvas = new Canvas(800, 600);
        GraphicsContext gc = canvas.getGraphicsContext2D();
        
        // Test de la méthode drawWorldMenu
        assertDoesNotThrow(() -> menu.drawWorldMenu(gc), "La méthode drawWorldMenu ne doit pas générer d'exception.");
    }
}
