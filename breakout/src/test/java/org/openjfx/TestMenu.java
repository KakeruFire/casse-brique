package org.openjfx;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class TestMenu {
    private Menu menu;
    private GraphicsContext gc; // Contexte graphique simulé pour les tests

    @BeforeEach
    public void setUp() {
        menu = new Menu();
        gc = new MockGraphicsContext(); // Simulateur du GraphicsContext
    }

    @AfterEach
    public void tearDown() {
        menu = null;
        gc = null;
    }

    @Test
    public void testDrawMenu() {
        // Vérifie que le menu principal est dessiné correctement
        menu.drawMenu(gc);
        assertTrue(((MockGraphicsContext)gc).isRectFilled()); // Vérifie que le fond a été dessiné
        assertTrue(((MockGraphicsContext)gc).isTextDrawn("Jouer")); // Vérifie que le texte "Jouer" a été dessiné
        assertTrue(((MockGraphicsContext)gc).isTextDrawn("Quitter")); // Vérifie que le texte "Quitter" a été dessiné
    }

    @Test
    public void testDrawWorldMenu() {
        // Vérifie que le menu des mondes est dessiné correctement
        menu.drawWorldMenu(gc);
        assertTrue(((MockGraphicsContext)gc).isRectFilled()); // Vérifie que le fond a été dessiné
        assertTrue(((MockGraphicsContext)gc).isTextDrawn("Monde 1")); // Vérifie que le texte "Monde 1" a été dessiné
        assertTrue(((MockGraphicsContext)gc).isTextDrawn("Monde 2")); // Vérifie que le texte "Monde 2" a été dessiné
        assertTrue(((MockGraphicsContext)gc).isTextDrawn("Monde 3")); // Vérifie que le texte "Monde 3" a été dessiné
        assertTrue(((MockGraphicsContext)gc).isTextDrawn("Retour")); // Vérifie que le texte "Retour" a été dessiné
    }

    @Test
    public void testDrawLvlMenu() {
        // Vérifie que le menu de sélection des niveaux est dessiné correctement
        menu.drawLvlMenu(gc);
        assertTrue(((MockGraphicsContext)gc).isRectFilled()); // Vérifie que le fond a été dessiné
        for (int i = 1; i <= 10; i++) {
            assertTrue(((MockGraphicsContext)gc).isTextDrawn(String.valueOf(i))); // Vérifie que les niveaux 1 à 10 ont été dessinés
        }
        assertTrue(((MockGraphicsContext)gc).isTextDrawn("Retour")); // Vérifie que le texte "Retour" a été dessiné
    }

    @Test
    public void testRetour() {
        // Vérifie le comportement de la méthode retour() dans différents cas
        assertEquals(0, menu.retour(50, 50, 0)); // Aucun clic
        assertEquals(1, menu.retour(15, 160, 1)); // Clic dans le bouton retour du menu principal
        assertEquals(2, menu.retour(15, 160, 3)); // Clic dans le bouton retour du menu des niveaux du monde 2
        assertEquals(3, menu.retour(15, 160, 4)); // Clic dans le bouton retour du menu des niveaux du monde 3
    }
}