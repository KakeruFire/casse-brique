package org.openjfx;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openjfx.Main.BreakOut;

public class TestMenu {

    private Menu menu;
    
    @BeforeEach
    public void setUp() {
        menu = new Menu();
    }

    public void testRetourMenu() {
        BreakOut.setInWhichMenu(3);
        int menuActuel = BreakOut.getInWhichMenu();
        System.out.println(menuActuel);
        menu.retour(10, 150); // Position du bouton Retour dans le menu de niveaux (monde 2)
        menuActuel = BreakOut.getInWhichMenu();
        System.out.println(menuActuel);
        assertEquals(2, menuActuel, "Retour depuis le menu des niveaux doit afficher le menu des mondes.");
    }

    @Test
    public void testHandleGameOverNextLevel() {
        BreakOut.setCurrentLvl(0); // Niveau 1
        menu.handleGameOverMenu(menu.btnLvlSuiv.getX()+1, menu.btnLvlSuiv.getY()+1);
        assertEquals(2, BreakOut.getCurrentLvl()+2);
    }
}