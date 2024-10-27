package org.openjfx;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestMenu {
    private Menu menu;

    @BeforeEach
    public void setUp() {
        menu = new Menu();
    }

    @Test
    public void testRetourMenu() {
        // Teste le cas où le bouton "Retour" est cliqué
        assertEquals(1, menu.retour(10, 150, 1)); // doit retourner 1 pour revenir au menu précédent
        assertEquals(0, menu.retour(10, 100, 1)); // pas de clic sur le bouton "Retour", donc 0
    }

    @Test
    public void testRetourMenuMondes() {
        assertEquals(2, menu.retour(10, 150, 3)); // Menu des niveaux du monde 2
        assertEquals(3, menu.retour(10, 150, 4)); // Menu des niveaux du monde 3
    }
}