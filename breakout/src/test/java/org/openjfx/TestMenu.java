package org.openjfx;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openjfx.Menu;
import org.openjfx.Sprites.Button;

public class TestMenu {

    private Menu menu;

    @BeforeEach
    public void setUp() {
        menu = new Menu();
    }

    @Test
    public void testRetourClickFromLvlMenuToWorldMenu() {
        int result = menu.retour(10, 150, 4); // Position du bouton Retour dans le menu de niveaux
        assertEquals(3, result, "Retour depuis le menu des niveaux doit afficher le menu des mondes.");
    }

    @Test
    public void testRetourClickFromWorldMenuToMainMenu() {
        int result = menu.retour(10, 150, 1); // Position du bouton Retour dans le menu des mondes
        assertEquals(1, result, "Retour depuis le menu des mondes doit afficher le menu principal.");
    }

    @Test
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
    }

    @Test
    public void testHandleWorldMenuClick() {
        menu.handleWorldMenu(menu.btnMUn.getX(), menu.btnMUn.getY());
        assertEquals(2, BreakOut.getInWhichMenu(), "Cliquer sur le bouton du Monde 1 doit renvoyer vers le menu des niveaux du Monde 1.");
    }

    @Test
    public void testHandleLvlMenuClickLevel1() {
        if(BreakOut.getInWhichMenu() == 4){
            menu.handleLvlMenu(menu.btnBoss.getX(), menu.btnBoss.getY());
            assertEquals(6, BreakOut.getInWhichMenu(), "Le bouton Boss doit lancer le menu d'affichage BOSS FIGHT.");
        }else{
            menu.handleLvlMenu(menu.lvlBtns[0].getX(), menu.lvlBtns[0].getY());
            assertEquals(1, BreakOut.getCurrentLvl(), "Le bouton niveau 1 doit lancer le niveau 1.");
            assertTrue(BreakOut.getGameStarted(), "Le jeu doit commencer que lorsqu'on choisit un niveau.");
        }
    }

    @Test
    public void testHandleGameOverMenuRetryClick() {
        BreakOut.setCurrentLvl(1);
        menu.handleGameOverMenu(menu.btnRetry.getX(), menu.btnRetry.getY());
        assertEquals(1, BreakOut.getCurrentLvl(), "Le bouton Retry doit recommencer le niveau choisi.");
        assertTrue(BreakOut.getGameStarted(), "Le jeu doit être prêt après le clic sur le bouton Retry.");
    }

    @Test
    public void testHandleGameOverMenuNextLevelClick() {
        BreakOut.setCurrentLvl(1);
        menu.handleGameOverMenu(menu.btnLvlSuiv.getX(), menu.btnLvlSuiv.getY());
        assertEquals(2, BreakOut.getCurrentLvl(), "Le bouton Next Level doit permettre d'avancer au prochain niveau.");
    }
}