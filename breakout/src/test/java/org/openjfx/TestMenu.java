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
    public void testDessinMenu() {
        menu.drawMenu(gc);
        Mockito.verify(gc).setFill(Color.web("#F3B391"));
        Mockito.verify(gc).fillRect(0, 0, menu.getWidth(), menu.getHeight());
        Mockito.verify(gc).setFill(Color.BLACK);
        Mockito.verify(gc, Mockito.atLeast(2)).setFont(Mockito.any());
        Mockito.verify(gc).fillText("Jouer", (menu.getWidth() - menu.btnWidth) / 2 + menu.btnWidth / 2, 300 + menu.btnHeight / 2 + (menu.btnHeight * 0.2));
        Mockito.verify(gc).fillText("Quitter", (menu.getWidth() - menu.btnWidth) / 2 + menu.btnWidth / 2, 400 + menu.btnHeight / 2 + (menu.btnHeight * 0.2));
    }

    /*@Test
    public void testDessinMenuMondes() {
        menu.drawWorldMenu(gc);
        Mockito.verify(gc).setFill(Color.web("#F3B391"));
        Mockito.verify(gc).fillRect(0, 0, menu.getWidth(), menu.getHeight());
        Mockito.verify(gc).fillText("Monde 1", menu.btnMUn.getPosX() + menu.btnMUn.getWidth() / 2, menu.btnMUn.getPosY() + menu.btnMUn.getHeight() / 2 + (menu.btnMUn.getHeight() * 0.2));
        Mockito.verify(gc).fillText("Monde 2", menu.btnMDeux.getPosX() + menu.btnMDeux.getWidth() / 2, menu.btnMDeux.getPosY() + menu.btnMDeux.getHeight() / 2 + (menu.btnMDeux.getHeight() * 0.2));
        Mockito.verify(gc).fillText("Monde 3", menu.btnMTrois.getPosX() + menu.btnMTrois.getWidth() / 2, menu.btnMTrois.getPosY() + menu.btnMTrois.getHeight() / 2 + (menu.btnMTrois.getHeight() * 0.2));
        Mockito.verify(gc).fillText("Retour", menu.btnRetour.getPosX() + menu.btnRetour.getWidth() / 2, menu.btnRetour.getPosY() + menu.btnRetour.getHeight() / 2 + (menu.btnRetour.getHeight() * 0.2));
        // Vérifier que les dessins des boutons sont réalisés avec les bonnes couleurs
        Mockito.verify(gc, times(3)).setFill(Color.web("#402E2A")); // Pour les boutons "Monde 1", "Monde 2", et "Monde 3"
        Mockito.verify(gc).setFill(Color.web("#402E2B")); // Pour le bouton "Retour"
        Mockito.verify(gc, times(4)).setFont(Mockito.any());
    }*/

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