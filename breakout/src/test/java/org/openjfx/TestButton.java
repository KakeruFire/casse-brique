package org.openjfx;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import org.mockito.Mockito;

public class TestButton {
    private Button button;
    private GraphicsContext gc;

    @BeforeEach
    public void setUp() {
        // Créer un bouton pour les tests
        button = new Button(100, 100, 200, 50);
        
        // Simuler le contexte graphique
        gc = Mockito.mock(GraphicsContext.class);
    }

    @Test
    public void testButtonDraw() {
        // Vérifier que la méthode draw est appelée avec les bons paramètres
        button.draw(gc, "Test", "#402E2A");
        Mockito.verify(gc).setFill(Mockito.argThat(color -> color.equals(Color.web("#402E2A")))); // ! la ligne où ya le prob askip
        Mockito.verify(gc).fillRect(100, 100, 200, 50);
        Mockito.verify(gc).setFont(Mockito.any());
        Mockito.verify(gc).setFill(Mockito.argThat(color -> color.equals(Color.BLACK)));
        Mockito.verify(gc).fillText(Mockito.eq("Test"), Mockito.eq(200), Mockito.eq(125)); // 125 = 100 + 50/2 + (50 * 0.2)
    }

    @Test
    public void testButtonClicked() {
        // Vérifier que le bouton est cliqué à l'intérieur de ses limites
        assertTrue(button.isButtonClicked(150, 120));
        assertFalse(button.isButtonClicked(50, 50)); // En dehors du bouton
    }
}