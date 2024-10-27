package org.openjfx;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class TestMenu {
    private Menu menu;
    private GraphicsContext gc;

    @BeforeEach
    public void setUp() {
        menu = new Menu();
        gc = new TestGraphicsContext();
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
        assertTrue(gc.isBackgroundFilled()); // Vérifie que l'arrière-plan a été rempli
        assertTrue(gc.isRectFilled()); // Vérifie que le rectangle a été dessiné
        assertTrue(gc.isButtonDrawn("Jouer")); // Vérifie que le bouton "Jouer" est dessiné
        assertTrue(gc.isButtonDrawn("Quitter")); // Vérifie que le bouton "Quitter" est dessiné
    }

    @Test
    public void testDrawWorldMenu() {
        // Vérifie que le menu des mondes est dessiné correctement
        menu.drawWorldMenu(gc);
        assertTrue(gc.isBackgroundFilled()); // Vérifie que l'arrière-plan a été rempli
        assertTrue(gc.isRectFilled()); // Vérifie que le rectangle a été dessiné
        assertTrue(gc.isButtonDrawn("Monde 1")); // Vérifie que le bouton "Monde 1" est dessiné
        assertTrue(gc.isButtonDrawn("Monde 2")); // Vérifie que le bouton "Monde 2" est dessiné
        assertTrue(gc.isButtonDrawn("Monde 3")); // Vérifie que le bouton "Monde 3" est dessiné
        assertTrue(gc.isButtonDrawn("Retour")); // Vérifie que le bouton "Retour" est dessiné
    }

    @Test
    public void testRetourDansMenu() {
        // Vérifie le comportement du bouton retour
        int result = menu.retour(menu.btnRetour.getPosX() + 1, menu.btnRetour.getPosY() + 1, 1);
        assertEquals(1, result); // Doit retourner 1 car le bouton retour est cliqué

        result = menu.retour(menu.btnRetour.getPosX() - 1, menu.btnRetour.getPosY() - 1, 1);
        assertEquals(0, result); // Doit retourner 0 car le bouton retour n'est pas cliqué
    }
    
    @Test
    public void testRetourDansNiveauxMenu() {
        // Test si le bouton retour renvoie la bonne valeur selon le menu
        int result = menu.retour(menu.btnRetour.getPosX() + 1, menu.btnRetour.getPosY() + 1, 3);
        assertEquals(2, result); // Devrait retourner 2 pour le menu des niveaux du monde 2

        result = menu.retour(menu.btnRetour.getPosX() + 1, menu.btnRetour.getPosY() + 1, 4);
        assertEquals(3, result); // Devrait retourner 3 pour le menu des niveaux du monde 3
    }
}
