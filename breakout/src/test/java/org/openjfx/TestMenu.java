package org.openjfx;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import org.mockito.Mockito;

public class TestMenu {
    private Menu menu;
    private GraphicsContext gc;

    @BeforeEach
    public void setUp() {
        menu = new Menu();
        gc = Mockito.mock(GraphicsContext.class);
    }

    @Test
    public void testDrawMenu() {
        menu.drawMenu(gc);
        Mockito.verify(gc).setFill(Color.web("#F3B391"));
        Mockito.verify(gc).fillRect(0, 0, BreakOut.getScreenWidth(), BreakOut.getScreenHeight());
        Mockito.verify(gc).setFill(Color.BLACK);
        Mockito.verify(gc, Mockito.times(2)).setFont(Mockito.any());
        Mockito.verify(gc).fillText("Jouer", (BreakOut.getScreenWidth() - menu.btnWidth) / 2 + menu.btnWidth / 2, 300 + menu.btnHeight / 2 + (menu.btnHeight * 0.2));
        Mockito.verify(gc).fillText("Quitter", (BreakOut.getScreenWidth() - menu.btnWidth) / 2 + menu.btnWidth / 2, 400 + menu.btnHeight / 2 + (menu.btnHeight * 0.2));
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