package org.openjfx;

import static org.junit.jupiter.api.Assertions.*;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openjfx.BreakOut;
import org.openjfx.Menu;
import org.openjfx.Sprites.Button;

public class TestMenu {

    private Menu menu;
    private GraphicsContext gc;
    private double width;
    private double height;

    @BeforeEach
    public void setUp() {
        menu = new Menu();
        Canvas canvas = new Canvas(1024, 768); // Exemple de taille d'écran
        gc = canvas.getGraphicsContext2D();

        width = BreakOut.getScreenWidth();
        height = BreakOut.getScreenHeight();
    }

    @Test
    public void testRetourFromLvlMenuToWorldMenu() {
        int result = menu.retour(10, 150, 3); // Position du bouton Retour dans le menu de niveaux (monde 2)
        assertEquals(2, result, "Retour depuis le menu des niveaux doit afficher le menu des mondes.");
    }

    @Test
    public void testRetourFromWorldMenuToMainMenu() {
        int result = menu.retour(10, 150, 1); // Position du bouton Retour dans le menu des mondes
        assertEquals(1, result, "Retour depuis le menu des mondes doit afficher le menu principal.");
    }

    @Test
    public void testHandleGameOverNextLevel() {
        BreakOut.setCurrentLvl(0); // Niveau 1
        menu.handleGameOverMenu(menu.btnLvlSuiv.getX()+1, menu.btnLvlSuiv.getY()+1);
        assertEquals(2, BreakOut.getCurrentLvl()+2);
    }
}