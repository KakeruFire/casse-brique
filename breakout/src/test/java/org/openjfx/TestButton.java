package org.openjfx;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;

// Classe de test pour la classe Button
public class TestButton {

    private Button button;
    private double posX = 100;
    private double posY = 100;
    private int width = 200;
    private int height = 50;

    @BeforeEach
    public void setUp() {
        // Initialiser un bouton avant chaque test
        button = new Button((int) posX, (int) posY, width, height);
    }

    @Test
    public void testBoutonInitialisation() {
        assertEquals(posX, button.getPosX());
        assertEquals(posY, button.getPosY());
        assertEquals(width, button.getWidth());
        assertEquals(height, button.getHeight());
    }

    @Test
    public void testBoutonClique() {
        // Simuler un clic à l'intérieur du bouton
        assertTrue(button.isButtonClicked(posX + 10, posY + 10));
        // Simuler un clic en dehors du bouton
        assertFalse(button.isButtonClicked(posX - 10, posY - 10));
        assertFalse(button.isButtonClicked(posX + width + 10, posY + height + 10));
    }

    @Test
    public void testDessinerBouton() {
        Canvas canvas = new Canvas(400, 400);
        GraphicsContext gc = canvas.getGraphicsContext2D();
        
        // Appel à la méthode draw pour dessiner le bouton
        button.draw(gc, "Test");
        
        // Vérification que la méthode draw n'a pas produit d'erreur
        assertNotNull(gc.getCanvas());
        
        // Il n'est pas facile de vérifier graphiquement le contenu du canvas dans un test unitaire,
        // mais on peut s'assurer que le GraphicsContext n'est pas null.
        assertNotNull(gc.getFill());
        assertNotNull(gc.getFont());
        assertEquals(Color.web("#402E2A"), gc.getFill());
        assertTrue(gc.getFont() instanceof Font);
    }
}