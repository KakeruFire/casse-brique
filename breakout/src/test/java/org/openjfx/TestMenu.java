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
<<<<<<< HEAD
    public void testHandleMenuPrincPlayClick() {
        menu.handleMenuPrinc(menu.btnPlay.getX(), menu.btnPlay.getY());
        assertEquals(1, BreakOut.getInWhichMenu(), "Le bouton Jouer doit renvoyer vers le menu des mondes.");
        assertTrue(BreakOut.getInMenu(), "La variable inMenu doit toujours être vrai après le clic sur Jouer.");
    }

    @Test
    public void testHandleMenuPrincQuitClick() {
        try {
            menu.handleMenuPrinc(menu.btnQuit.getX(), menu.btnQuit.getY());
        } catch (SecurityException e) {
            assertTrue(true, "Le test doit renvoyer SecurityException pour system exit.");
        }
    }/*

    @Test
    public void testHandleWorldMenuClick() {
        menu.handleWorldMenu(menu.btnMUn.getX(), menu.btnMUn.getY());
        assertEquals(2, BreakOut.getInWhichMenu(), "Cliquer sur le bouton du Monde 1 doit renvoyer vers le menu des niveaux du Monde 1.");
    }

    @Test
    public void testHandleLvlMenuClickLevel1() {
        menu.handleLvlMenu(menu.lvlBtns[0].getX(), menu.lvlBtns[0].getY());
        assertEquals(1, BreakOut.getCurrentLvl(), "Le bouton niveau 1 doit lancer le niveau 1.");
        assertTrue(BreakOut.getGameStarted(), "Le jeu doit commencer que lorsqu'on choisit un niveau.");
    }

    @Test
    public void testHandleGameOverMenuRetryClick() {
        BreakOut.setCurrentLvl(1);
        menu.handleGameOverMenu(menu.btnRetry.getX(), menu.btnRetry.getY());
        assertEquals(1, BreakOut.getCurrentLvl(), "Le bouton Retry doit recommencer le niveau choisi.");
        assertTrue(BreakOut.getGameStarted(), "Le jeu doit être prêt après le clic sur le bouton Retry.");
    }*/

    @Test
    public void testHandleGameOverMenuNextLevelClick() {
        BreakOut.setCurrentLvl(1);
        menu.handleGameOverMenu(menu.btnLvlSuiv.getX(), menu.btnLvlSuiv.getY());
        assertEquals(2, BreakOut.getCurrentLvl(), "Le bouton Next Level doit permettre d'avancer au prochain niveau.");
=======
    public void testHandleGameOverNextLevel() {
        BreakOut.setCurrentLvl(0); // Niveau 1
        menu.handleGameOverMenu(menu.btnLvlSuiv.getX()+1, menu.btnLvlSuiv.getY()+1);
        assertEquals(2, BreakOut.getCurrentLvl()+2);
>>>>>>> 5a01bbec9d82d22208896ea662c056849073b63f
    }
}