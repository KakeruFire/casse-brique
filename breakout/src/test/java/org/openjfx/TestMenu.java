package org.openjfx;

import static org.junit.jupiter.api.Assertions.*;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

public class TestMenu {
    private Menu menu;

    @BeforeEach
    public void setUp() {
        menu = new Menu();
    }

    @Test
    public void testMenuInitial() {
        assertEquals(0, menu.getInWhichMenu(), "Le menu initial devrait être 0 (menu principal)");
    }

    @Test
    public void testClickPlayButton() {
        // Simuler un clic sur le bouton "Play"
        double mouseX = (menu.getBtnPlay().getPosX() + 1);
        double mouseY = (menu.getBtnPlay().getPosY() + 1);
        menu.handleButtonClick(mouseX, mouseY);
        assertEquals(1, menu.getInWhichMenu(), "Le menu devrait être 1 après un clic sur le bouton Play");
    }

    @Test
    public void testClickQuitButton() {
        // Ici, nous vérifions que le clic sur "Quit" appelle System.exit()
        // En utilisant une technique de mocking pour intercepter System.exit

        // Utiliser Mockito pour surveiller System.exit
        SystemExitMock.exitExpectation = 0;
        double mouseX = (menu.getBtnQuit().getPosX() + 1);
        double mouseY = (menu.getBtnQuit().getPosY() + 1);
        menu.handleButtonClick(mouseX, mouseY);

        // Vérifiez si System.exit() a été appelé avec un code de statut 0
        assertTrue(SystemExitMock.exitCalled, "System.exit aurait dû être appelé sur un clic du bouton Quit");
    }

    @Test
    public void testClickWorldOneButton() {
        double mouseX = (menu.getBtnMUn().getPosX() + 1);
        double mouseY = (menu.getBtnMUn().getPosY() + 1);
        menu.handleButtonClick(mouseX, mouseY);
        assertEquals(2, menu.getInWhichMenu(), "Le menu devrait être 2 après un clic sur le bouton Monde 1");
    }

    @Test
    public void testClickRetourButton() {
        menu.setInWhichMenu(3); // Simuler que le joueur est dans un autre menu
        double mouseX = (menu.getBtnRetour().getPosX() + 1);
        double mouseY = (menu.getBtnRetour().getPosY() + 1);
        menu.handleButtonClick(mouseX, mouseY);
        assertEquals(0, menu.getInWhichMenu(), "Le menu devrait être 0 après un clic sur le bouton Retour");
    }

    @Test
    public void testDrawMenu() {
        Canvas canvas = new Canvas(800, 600);
        GraphicsContext gc = canvas.getGraphicsContext2D();

        // Simuler l'appel à la méthode drawMenu
        menu.drawMenu(gc);

        // Vérifier que le contexte graphique est appelé pour dessiner le fond et les boutons
        // Utiliser Mockito pour surveiller les appels sur le GraphicsContext
        GraphicsContext mockGc = Mockito.mock(GraphicsContext.class);
        menu.drawMenu(mockGc);

        // Vérification : le fond doit être rempli avec la couleur spécifique
        Mockito.verify(mockGc).setFill(Color.web("#F3B391"));
        Mockito.verify(mockGc).fillRect(0, 0, 800, 600);
    }
}