// package org.openjfx.Sprite;
// TODO: refaire cette classe pour que les tests passent sur gitlab
// import static org.junit.jupiter.api.Assertions.*;

// import org.junit.jupiter.api.BeforeEach;
// import org.junit.jupiter.api.Test;
// import org.openjfx.Sprites.Button;

// public class TestButton {
//     private Button button;

//     @BeforeEach
//     public void setUp() {
//         // Créer un bouton pour les tests
//         button = new Button(100, 100, 200, 50);
//     }

//     @Test
//     public void testButtonClicked() {
//         // Vérifier que le bouton est cliqué à l'intérieur de ses limites
//         assertTrue(button.isButtonClicked(150, 120));
//         assertFalse(button.isButtonClicked(50, 50)); // En dehors du bouton
//     }
// }