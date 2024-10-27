package org.openjfx;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import org.mockito.Mockito;

public class TestMenu {
    private Menu menu;
    private GraphicsContext gc; // Contexte graphique simulé pour les tests

    @BeforeEach
    public void setUp() {
        menu = new Menu();
        gc = Mockito.mock(GraphicsContext.class); // Utilisation de Mockito pour créer un mock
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
        Mockito.verify(gc).setFill(Color.web("#F3B391"));
        Mockito.verify(gc).fillRect(0, 0, BreakOut.getScreenWidth(), BreakOut.getScreenHeight());
        Mockito.verify(gc).setFill(Color.web("#402E2A"));
        Mockito.verify(gc, Mockito.times(2)).draw(Mockito.any(), Mockito.anyString(), Mockito.anyString());
    }

    @Test
    public void testDrawWorldMenu() {
        // Vérifie que le menu des mondes est dessiné correctement
        menu.drawWorldMenu(gc);
        Mockito.verify(gc).setFill(Color.web("#F3B391"));
        Mockito.verify(gc).fillRect(0, 0, BreakOut.getScreenWidth(), BreakOut.getScreenHeight());
        Mockito.verify(gc).setFill(Color.web("#402E2A"));
        Mockito.verify(gc, Mockito.times(4)).draw(Mockito.any(), Mockito.anyString(), Mockito.anyString());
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